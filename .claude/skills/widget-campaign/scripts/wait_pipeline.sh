#!/usr/bin/env bash
# Waits for the pipeline of an MR's current head: wait_pipeline.sh <iid> [minutes, default 120]
# Exit 0 success, 1 any other end state, 2 timeout. Run it in the background.
set -u
iid=$1
deadline=$((SECONDS + ${2:-120} * 60))
last=
while :; do
  # A failed request (network, GitLab 5xx) is just another round.
  read -r sha pipeline pipeline_sha status < <(glab api "projects/:id/merge_requests/$iid" 2>/dev/null | python3 -c '
import json, sys
try:
    mr = json.load(sys.stdin)
    p = mr.get("head_pipeline") or {}
    print(mr["sha"], p.get("id"), p.get("sha"), p.get("status"))
except (ValueError, KeyError):
    pass')
  if [ -n "${status:-}" ] && [ "$sha" = "$pipeline_sha" ]; then
    [ "$status" = "$last" ] || echo "!$iid pipeline $pipeline (${sha:0:8}): $status"
    last=$status
    case $status in
      success) exit 0 ;;
      failed | canceled | skipped | manual) exit 1 ;;
    esac
  fi
  if [ "$SECONDS" -ge "$deadline" ]; then
    echo "!$iid: still ${status:-unknown} after ${2:-120} minutes"
    exit 2
  fi
  sleep "${EWT_POLL_SECONDS:-60}"
done
