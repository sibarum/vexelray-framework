#!/usr/bin/env bash
# Since M6 the baseline it is compared with (golden.sh) is only at the tag archive/pre-runtime.
# M3's comparison (docs/plans/runtime-migration.md): every consumer compiled with vexelray-runtime's processor and the
# GUI profile, its wiring captured to set beside M0's baseline. Nothing outside <out> changes: not the checkouts, and not
# ~/.m2, which the scratch builds read through and never write.
#
#   tools/migrate-to-runtime/compare.sh <out>                  # every consumer capture.sh knows
#   tools/migrate-to-runtime/compare.sh <out> mainframe Pix    # only these
#
# 1. Copies this checkout to <out>/github/vexelray-framework, runs Migrate --through M4 on it (the framework's starters
#    carry the annotations too), and hollows -processor as M4 will: no code, a dependency on vexelray-runtime-processor
#    and vexelray-framework-profile, so every application's <annotationProcessorPaths> is unchanged. Installs it into
#    <out>/m2, a local repository whose tail is ~/.m2/repository (Maven 3.9's maven.repo.local.tail).
# 2. Copies each consumer to <out>/github/<repo>, without its .git, target or worktrees, and runs Migrate --through M4.
# 3. Runs capture.sh over the copies against that repository, into <out>/capture, with a MANIFEST.tsv; SOURCES.tsv says
#    which commit of each checkout was copied.
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
framework="$(cd "$here/../.." && pwd)"
github="$(cd "$framework/.." && pwd)"
[ $# -ge 1 ] || { sed -n '2,16p' "$0"; exit 2; }
out="$(mkdir -p "$1" && cd "$1" && pwd)"
shift
repos=("$@")
if [ ${#repos[@]} -eq 0 ]; then
    repos=(mainframe calculator-vexel-demo text-editor-vexel-demo vexelray-scheduler vexplore vexelray-cruncher
           vexelray-inspector Pix vexelray-sim-physics vexelray-codec vexelray-codec/demos/video-player
           vexelray-maistro vexelray-game-engine pontif-framework:pontif-host phasearray vex-4mat)
fi
copies="$out/github"
m2="$out/m2"
mkdir -p "$copies" "$m2"
export MAVEN_ARGS="-o -Dmaven.repo.local=$m2 -Dmaven.repo.local.tail=$HOME/.m2/repository"
migrate=(java "$here/Migrate.java" --through M4)

# A checkout's files as they are, uncommitted changes included: what was built is what is in the tree.
copy() {
    local from="$1" to="$2"
    rm -rf "$to"
    mkdir -p "$to"
    (cd "$from" && tar -cf - --exclude=.git --exclude=.claude --exclude='target' --exclude='target-*' \
        --exclude=node_modules --exclude=./migration .) | (cd "$to" && tar -xf -)
}

printf 'repo\tcommit\tdirty\n' > "$out/SOURCES.tsv"
source_row() {
    local dir="$1" name="$2"
    printf '%s\t%s\t%s\n' "$name" "$(git -C "$dir" rev-parse --short HEAD)" \
        "$([ -z "$(git -C "$dir" status --porcelain -- .)" ] && echo no || echo yes)" >> "$out/SOURCES.tsv"
}

echo "== vexelray-framework, migrated, -processor hollowed"
source_row "$framework" vexelray-framework
fw="$copies/vexelray-framework"
copy "$framework" "$fw"
# Not -api, whose generic annotations M4 deletes rather than rewrites, nor -processor, hollowed below.
modules=()
for m in "$fw"/vexelray-framework-*/; do
    case "$m" in */vexelray-framework-api/|*/vexelray-framework-processor/) ;; *) modules+=("$m") ;; esac
done
"${migrate[@]}" "${modules[@]}" | tail -1
proc="$fw/vexelray-framework-processor"
rm -rf "$proc/src"
cat > "$proc/pom.xml" <<'EOF'
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>dev.vexelray.framework</groupId>
        <artifactId>vexelray-framework</artifactId>
        <version>0.2.1-SNAPSHOT</version>
    </parent>
    <artifactId>vexelray-framework-processor</artifactId>
    <description>M4's shape, made by compare.sh for M3: the runtime's processor and the GUI profile.</description>
    <dependencies>
        <dependency>
            <groupId>dev.vexelray.runtime</groupId>
            <artifactId>vexelray-runtime-processor</artifactId>
        </dependency>
        <dependency>
            <groupId>dev.vexelray.framework</groupId>
            <artifactId>vexelray-framework-profile</artifactId>
            <version>${project.version}</version>
        </dependency>
    </dependencies>
</project>
EOF
(cd "$fw" && mvn -B -q install -Dmaven.test.skip=true) || { echo "!! the framework's copy does not build"; exit 1; }

specs=()
for spec in "${repos[@]}"; do
    repo="${spec%%:*}"
    top="${repo%%/*}"
    if [ ! -d "$copies/$top" ] || [ "$top" = "$repo" ]; then
        echo "== $top, migrated"
        source_row "$github/$top" "$top"
        copy "$github/$top" "$copies/$top"
        "${migrate[@]}" "$copies/$top" | tail -1
    fi
    specs+=("$spec")
done

CAPTURE_GITHUB="$copies" bash "$here/capture.sh" --no-install --out "$out/capture" "${specs[@]}"
