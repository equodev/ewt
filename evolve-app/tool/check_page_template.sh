#!/usr/bin/env bash
# Fails when web/index.html lacks a {{EQUO_*}} placeholder that Evolve's own page template carries.
#
# Evolve's web server fills those placeholders when it serves the page, and that is how a runtime
# flag reaches the Dart side. This app serves its own page in place of Evolve's, so a placeholder
# missing here is a flag that silently stays off in every product that carries the combined bundle.
#
# Usage: check_page_template.sh <Evolve's web/index.html>
set -euo pipefail

evolve_page="${1:?usage: check_page_template.sh <Evolve web/index.html>}"
own_page="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)/web/index.html"
test -f "$evolve_page" || { echo "No Evolve page template at $evolve_page" >&2; exit 1; }
test -f "$own_page" || { echo "No page template at $own_page" >&2; exit 1; }

# Placeholders that Evolve's flutter_bootstrap.js acts on. This app boots with Flutter's default
# loader, so setting them in the page would have no effect.
not_applicable="EQUO_COMM_PORT_PENDING EQUO_RENDERER"

placeholders() {
  grep -oE '\{\{EQUO_[A-Z0-9_]+\}\}' "$1" | tr -d '{}' | sort -u
}

evolve_names="$(placeholders "$evolve_page")"
own_names="$(placeholders "$own_page")"
test -n "$evolve_names" || { echo "$evolve_page has no {{EQUO_*}} placeholder: not Evolve's page template?" >&2; exit 1; }

status=0
for name in $evolve_names; do
  case " $not_applicable " in *" $name "*) continue ;; esac
  if ! grep -qx "$name" <<<"$own_names"; then
    echo "web/index.html has no {{$name}}, which Evolve's page template carries." >&2
    status=1
  fi
done
if [ "$status" -ne 0 ]; then
  echo "Copy the missing lines from $evolve_page into $own_page." >&2
fi
exit "$status"
