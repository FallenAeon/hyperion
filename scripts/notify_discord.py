#!/usr/bin/env python3
"""Send a patch/update embed notification to Discord using DISCORD_WEBHOOK_URL from .env."""

import argparse
import json
import os
import sys
import urllib.request
from pathlib import Path


def load_webhook_url(repo_root: Path) -> str:
    env_url = os.environ.get("DISCORD_WEBHOOK_URL", "").strip()
    if env_url:
        return env_url
    env_file = repo_root / ".env"
    if env_file.exists():
        for line in env_file.read_text(encoding="utf-8").splitlines():
            line = line.strip()
            if not line or line.startswith("#") or "=" not in line:
                continue
            k, v = line.split("=", 1)
            if k.strip() == "DISCORD_WEBHOOK_URL":
                return v.strip().strip("\"'")
    return ""


def main() -> int:
    parser = argparse.ArgumentParser(description="Send a Hyperion patch notification to Discord.")
    parser.add_argument("--title", required=True, help="Embed title")
    parser.add_argument("--body", default="", help="Embed description")
    parser.add_argument("--body-file", default="", help="Read description from file")
    parser.add_argument("--url", default="", help="Optional link URL for the title")
    parser.add_argument("--color", default="0x7C3AED", help="Hex color (default: 0x7C3AED)")
    parser.add_argument("--dry-run", action="store_true", help="Print JSON payload without sending")
    args = parser.parse_args()

    body = args.body
    if args.body_file:
        body = Path(args.body_file).read_text(encoding="utf-8").strip()
    if len(body) > 3900:
        body = body[:3897] + "..."

    embed = {
        "title": args.title,
        "description": body,
        "color": int(args.color, 16),
        "footer": {
            "text": "AutoModpack sincronizará los cambios automáticamente al entrar al servidor."
        },
    }
    if args.url:
        embed["url"] = args.url

    payload = {"username": "Hyperion", "embeds": [embed]}

    if args.dry_run:
        print(json.dumps(payload, indent=2, ensure_ascii=False))
        return 0

    webhook = load_webhook_url(Path(__file__).resolve().parent.parent)
    if not webhook:
        print("Error: DISCORD_WEBHOOK_URL not found in environment or .env", file=sys.stderr)
        return 1

    req = urllib.request.Request(
        webhook,
        data=json.dumps(payload).encode("utf-8"),
        method="POST",
        headers={
            "Content-Type": "application/json",
            "User-Agent": "Hyperion-Notifier/1.0",
        },
    )
    with urllib.request.urlopen(req, timeout=15) as resp:
        print(f"Sent to Discord: HTTP {resp.status}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
