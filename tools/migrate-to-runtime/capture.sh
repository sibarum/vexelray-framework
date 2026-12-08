#!/usr/bin/env bash
# Since M6, migration/baseline/ and the old processor are only at the tag archive/pre-runtime: check it out to rerun this.
# Captures what vexelray-framework's processor writes for every consumer: the runtime migration's baseline
# (docs/plans/runtime-migration.md, M0) and, run again at M3, the comparison.
#
#   tools/migrate-to-runtime/capture.sh                    # every consumer, into migration/baseline/
#   tools/migrate-to-runtime/capture.sh --out <dir>        # somewhere else, e.g. a scratch folder at M3
#   tools/migrate-to-runtime/capture.sh --no-install       # use the framework already in ~/.m2
#   tools/migrate-to-runtime/capture.sh mainframe Pix      # only these
#
# A consumer is a folder under GitHub/ holding a pom.xml (`vexelray-codec/demos/video-player`, a project outside its
# repository's reactor, is one), optionally followed by `:<modules>` to build only those and what they need, as
# `mvn -pl <modules> -am` does (`pontif-framework:pontif-host`, whose other modules are not the framework's).
#
# For each consumer it removes the modules' compiled classes and annotation output (never the rest of target/, so a
# built native binary survives), runs `mvn test-compile`, and copies what this processor wrote:
#
#   - each *Wiring.java, which holds the bus graph as its BUS_GRAPH constant, with its build bill's time written
#     "<built>", so two captures of the same commits are the same files;
#   - each *Withers.java;
#   - META-INF/native-image/dev.vexelray.framework.generated/**, the resources a wiring registers.
#
# under <out>/<repo, with / as __>/<module path>/{main,test}/, taking only files this build wrote. MANIFEST.tsv says
# which framework and consumer commit each came from, and whether the consumer's tree was clean. Other
# processors' output (elektroq, intrabuf) is not captured: the
# migration does not change them.
set -euo pipefail

here="$(cd "$(dirname "$0")" && pwd)"
framework="$(cd "$here/../.." && pwd)"
# Where the consumers are: GitHub/ beside this checkout, or CAPTURE_GITHUB, where compare.sh keeps its migrated copies.
github="${CAPTURE_GITHUB:-$(cd "$framework/.." && pwd)}"
out="$framework/migration/baseline"
install=1
repos=()

while [ $# -gt 0 ]; do
    case "$1" in
        --out) out="$2"; shift 2 ;;
        --no-install) install=0; shift ;;
        -h|--help) sed -n '2,20p' "$0"; exit 0 ;;
        *) repos+=("$1"); shift ;;
    esac
done

# The consumers held to the bar (the plan's MQ4, ruled 2026-12-06).
if [ ${#repos[@]} -eq 0 ]; then
    repos=(mainframe calculator-vexel-demo text-editor-vexel-demo vexelray-scheduler vexplore vexelray-cruncher
           vexelray-inspector Pix vexelray-sim-physics vexelray-codec vexelray-codec/demos/video-player
           vexelray-maistro vexelray-game-engine pontif-framework:pontif-host phasearray vex-4mat)
fi

framework_commit="$(git -C "$framework" rev-parse --short HEAD)"
if [ -n "$(git -C "$framework" status --porcelain -- ':!migration' ':!tools/migrate-to-runtime')" ]; then
    framework_commit="$framework_commit+dirty"
fi

if [ $install -eq 1 ]; then
    echo "installing vexelray-framework at $framework_commit"
    (cd "$framework" && mvn -q -B install -DskipTests)
fi

mkdir -p "$out"
manifest="$out/MANIFEST.tsv"
printf 'repo\tcommit\tclean\tframework\tcaptured\tfiles\n' > "$manifest.new"
failed=()

for spec in "${repos[@]}"; do
    repo="${spec%%:*}"
    modules=()
    [ "$repo" = "$spec" ] || modules=(-pl "${spec#*:}" -am)
    name="${repo//\//__}"   # the folder it is captured into: vexelray-codec__demos__video-player
    dir="$github/$repo"
    if [ ! -f "$dir/pom.xml" ]; then
        echo "!! $spec: no pom.xml at $dir"; failed+=("$spec"); continue
    fi
    commit="$(git -C "$dir" rev-parse --short HEAD 2>/dev/null || echo copy)"
    clean=yes
    [ "$commit" = copy ] || [ -z "$(git -C "$dir" status --porcelain -- .)" ] || clean=no
    echo "== $spec @ $commit (clean: $clean)"

    # Every module's output the processor's run must recreate. .claude/ holds worktrees, not modules.
    targets() {
        find "$dir" -type d -name target -not -path '*/.claude/*' -not -path '*/target/*' \
            -not -path '*/node_modules/*' | sort
    }
    while IFS= read -r t; do
        rm -rf "$t/classes" "$t/test-classes" "$t/generated-sources/annotations" \
               "$t/generated-test-sources/test-annotations"
    done < <(targets)

    # What this build writes is newer than the stamp; a nested project's older output (a demo outside the reactor)
    # is not this build's, and is not taken.
    stamp="$(mktemp)"
    log="$out/$name.log"
    if ! (cd "$dir" && mvn -B test-compile "${modules[@]}" > "$log" 2>&1); then
        echo "!! $spec: test-compile failed, see $log"; failed+=("$spec"); rm -f "$stamp"; continue
    fi
    rm -f "$log"

    rm -rf "${out:?}/$name"
    count=0
    while IFS= read -r t; do
        module="${t#"$dir"/}"; module="${module%target}"; module="${module%/}"; [ -n "$module" ] || module=.
        for pair in "main:generated-sources/annotations:classes" \
                    "test:generated-test-sources/test-annotations:test-classes"; do
            kind="${pair%%:*}"; rest="${pair#*:}"; src="$t/${rest%%:*}"; cls="$t/${rest#*:}"
            dest="$out/$name/$module/$kind"
            if [ -d "$src" ]; then
                while IFS= read -r f; do
                    rel="${f#"$src"/}"; mkdir -p "$dest/$(dirname "$rel")"; cp "$f" "$dest/$rel"; count=$((count + 1))
                    # The build bill's time differs on every build; nothing else in a wiring does.
                    sed -i -E 's/"[0-9]{4}-[0-9]{2}-[0-9]{2}T[0-9]{2}:[0-9]{2}:[0-9]{2}Z"/"<built>"/' "$dest/$rel"
                done < <(find "$src" -type f -newer "$stamp" \( -name '*Wiring.java' -o -name '*Withers.java' \))
            fi
            res="$cls/META-INF/native-image/dev.vexelray.framework.generated"
            if [ -d "$res" ]; then
                while IFS= read -r f; do
                    rel="${f#"$cls"/}"; mkdir -p "$dest/$(dirname "$rel")"; cp "$f" "$dest/$rel"; count=$((count + 1))
                done < <(find "$res" -type f -newer "$stamp")
            fi
        done
    done < <(targets)
    rm -f "$stamp"

    printf '%s\t%s\t%s\t%s\t%s\t%s\n' "$spec" "$commit" "$clean" "$framework_commit" \
        "$(date -u +%Y-%m-%dT%H:%MZ)" "$count" >> "$manifest.new"
    echo "   $count files"
done

# Keep the rows of consumers this run did not capture (a partial run, or a failed one, whose old capture stays).
if [ -f "$manifest" ]; then
    tail -n +2 "$manifest" | while IFS=$'\t' read -r r rest; do
        grep -qF "$r	" "$manifest.new" || printf '%s\t%s\n' "$r" "$rest"
    done >> "$manifest.new"
fi
{ head -1 "$manifest.new"; tail -n +2 "$manifest.new" | sort; } > "$manifest"
rm -f "$manifest.new"

if [ ${#failed[@]} -gt 0 ]; then
    echo "failed: ${failed[*]}"
    exit 1
fi
echo "captured into $out"
