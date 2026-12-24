"""MkDocs hook: links from docs/ to files elsewhere in the repository (examples, projects, READMEs) open on GitHub.

The Markdown keeps its relative links, which work on GitHub and in an editor; only the built site is changed.
"""
import logging
import posixpath
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
LINK = re.compile(r"(\]\()(\.\./[^)\s#]*)(#[^)\s]*)?(?=\))")
log = logging.getLogger("mkdocs.hooks.repo_links")


def on_page_markdown(markdown, page, config, files):
    folder = posixpath.join("docs", posixpath.dirname(page.file.src_uri))

    def on_github(match):
        path = posixpath.normpath(posixpath.join(folder, match[2]))
        if path.startswith(("docs/", "../")) or path == "docs":
            return match[0]
        target = ROOT / path
        if not target.exists():
            log.warning("%s links to %s, which does not exist", page.file.src_uri, path)
            return match[0]
        kind = "tree" if target.is_dir() else "blob"
        return f"{match[1]}{config['repo_url'].rstrip('/')}/{kind}/master/{path}{match[3] or ''}"

    return LINK.sub(on_github, markdown)
