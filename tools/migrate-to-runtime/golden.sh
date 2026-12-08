#!/usr/bin/env bash
# Since M6, migration/baseline/ and the old processor are only at the tag archive/pre-runtime: check it out to rerun this.
# M3's golden diff (docs/plans/runtime-migration.md §5): each wiring compare.sh captured, set beside M0's baseline, with
# every named text difference normalized away. Prints nothing for a wiring that matches.
#   content: the wiring as a sorted multiset of lines, so a statement that moved is not a difference here
#   order:   per phase method, the fields assigned, in order (§4.1: M3 lists every consumer whose order moved)
#
#   tools/migrate-to-runtime/golden.sh <out>      # the <out> compare.sh was given
here="$(cd "$(dirname "$0")" && pwd)"
[ $# -ge 1 ] || { sed -n '2,8p' "$0"; exit 2; }
base="$(cd "$here/../.." && pwd)/migration/baseline"
new="$(cd "$1" && pwd)/capture"
C='Logic|Crew|Inboxes|Jobs|Sources|Destinations|Senders|Absences|Faults|UncleanExits|InputRecording|Replay|BuildInfo'
K='Lanes|Watchdog|Timer|Disposer|Stalled|MainThreadBeat|WakeSource|Launch|Ask|Answer'
H='StackCheck|Logs|Relaunch|BugReport'
A='Configuration|Provides|Default|ConditionalOnType|All|Setting|Withers|Stability|Component|Subscribe|Hears|Publishes|Job|Source|Destination|Closer|MainThread|View|OnMode'
# The baseline's phase parameter was shell; it is host now. Not on the new side, where a field may be named shell.
param() {
  if [ "$1" = base ]; then
    sed -E 's/\(dev\.vexelray\.framework\.shell\.Shell shell\)/(dev.vexelray.framework.shell.Shell host)/
            s/(^|[^.])\bshell\.([a-zA-Z]+\()/\1host.\2/g
            s/\(shell([,)])/(host\1/g'
  else cat; fi
}
# Both sides: package moves (M2's and M4's), and what each generator says of itself.
norm() {
  sed -E "s/dev\.vexelray\.framework\.shell\.($C)\b/dev.vexelray.runtime.core.\1/g
          s/dev\.vexelray\.framework\.core\.($K)\b/dev.vexelray.runtime.core.\1/g
          s/dev\.vexelray\.framework\.shell\.($H)\b/dev.vexelray.runtime.host.\1/g
          s/dev\.vexelray\.framework\.api\.($A)\b/dev.vexelray.runtime.api.\1/g" | param "$1" | sed -E "
          s/Views\.mailbox\(host\.gui\(\), /Views.mailbox(host, /
          s/(Absences\.(provided|handedBack)\()(.*)\);/\1\3);/
          s/\"([A-Z][A-Za-z0-9]*\.[a-z][A-Za-z0-9]*)\(\)\"/\"\1\"/g"
}
# Lines that are text alone: the build bill's commits, the header, the generator's own members and guards.
mask() {
  tr -d '\r' < "$1" | norm "$2" | sed -E '
    /^ *"[^"]*:[^"]*@([0-9a-f]{40}|unknown)/d
    /^ *"([0-9a-f]{40}(\+dirty[^"]*)?|unknown)",$/d
    /Map\.entry\("[^"]*", "https?:/d
    /^ \* /d; /^\/\*\*$/d; /^ \*\/$/d
    /@javax\.annotation\.processing\.Generated/d
    /^(public )?final class .*Wiring extends/d
    /^@dev\.vexelray\.runtime\.api\.Surface\(/,/\}\)$/d
    /^ *if \([a-zA-Z0-9]+ != null\) \{$/d
    /RuntimeInfo/d
    /appId\(\)|return "[a-z][a-z.-]*\.[a-z0-9-]+";/d
    /answerHearers\(\)|return java\.util\.List\.of\(\);/d
    /^ *}$/d; /^ *@Override$/d; /^ *$/d
    s/^ +//
    s/AppInfo INFO = /AppInfo APP = /; s/AppInfo info\(\)/AppInfo app()/
    ' | absences | sed -E 's/[,;)]+$//' | side "$2"
}
# The baseline's info() is the AppInfo, app() now (D2); the new info() is the RuntimeInfo, masked above. A baseline
# field named shell2 was so named because the phase parameter was shell; it is host now, and the field is shell.
side() {
  if [ "$1" = base ]; then sed -E 's/^return INFO$/return APP/; s/\bshell2\b/shell/g'; else sed -E '/^return INFO$/d'; fi
}
# An absence names what could not be built after it in build order, which §4.1 lets move: sorted.
absences() {
  awk '{ if (match($0, /^dev\.vexelray\.runtime\.core\.Absences\.provided\("[^"]*", "[^"]*"(, "[^"]*")*\);$/)) {
           n = split(substr($0, 1, length($0) - 2), a, ", "); head = a[1] ", " a[2]; m = 0
           for (i = 3; i <= n; i++) rest[++m] = a[i]
           for (i = 1; i <= m; i++) for (j = i + 1; j <= m; j++) if (rest[j] < rest[i]) { t = rest[i]; rest[i] = rest[j]; rest[j] = t }
           out = head; for (i = 1; i <= m; i++) out = out ", " rest[i]; print out ");"
         } else print }'
}
order() {
  tr -d '\r' < "$1" | awk '
    /public void [a-z]+\(dev\.vexelray\.framework\.shell\.Shell / { m = $3; sub(/\(.*/, "", m); next }
    m && /^    }$/ { m = ""; next }
    m && /^        [a-zA-Z0-9]+ = / { f = $1; printf "%s %s\n", m, f }'
}
TMP=$(mktemp -d)
cd "$base" && find . -name '*.java' | sort > "$TMP/b.lst"
cd "$new" && find . -name '*.java' | sort > "$TMP/n.lst"
cd "$base" && find . -name '*.json' | sort > "$TMP/bj.lst"
cd "$new" && find . -name '*.json' | sort > "$TMP/nj.lst"
diff "$TMP/b.lst" "$TMP/n.lst" | grep '^[<>]' | sed 's/^/FILESET /'
diff "$TMP/bj.lst" "$TMP/nj.lst" | grep '^[<>]' | sed 's/^/FILESET /'
while read -r f; do
  [ -f "$new/$f" ] || continue
  cmp -s <(tr -d '\r' < "$base/$f") <(tr -d '\r' < "$new/$f") || echo "JSON $f differs"
done < "$TMP/bj.lst"
while read -r f; do
  [ -f "$new/$f" ] || continue
  d="$(diff <(mask "$base/$f" base | sort) <(mask "$new/$f" new | sort) | grep '^[<>]')"
  [ -n "$d" ] && printf '%s\n' "$d" | sed "s|^|CONTENT $f: |"
  o="$(diff <(order "$base/$f") <(order "$new/$f") | grep '^[<>]')"
  [ -n "$o" ] && echo "ORDER $f: $(order "$base/$f" | tr '\n' ' ')" && echo "ORDER $f: $(order "$new/$f" | tr '\n' ' ')"
done < "$TMP/b.lst"
