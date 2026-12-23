# Security policy

This is a learning project with no production deployment, but security issues still matter, because people copy its patterns.

## Supported versions

Only the `main` branch is maintained.

## Reporting a vulnerability

Please do not open a public issue for a security problem. Use GitHub's private reporting instead: on the repository page open **Security**, then **Report a vulnerability**. Include what you found, where, and how to reproduce it.

Examples of what to report:

- A secret, token or personal data committed anywhere, including history.
- A dependency with a known vulnerability that Dependabot has not flagged.
- An example that teaches an unsafe pattern (for example XML parsing without XXE protection, or credentials in feature files).

## What the project already does

- Dependabot checks Maven and GitHub Actions dependencies weekly.
- Workflows run with read-only repository permissions.
- The XML Doc String converter refuses `DOCTYPE` declarations (XXE protection).
- The practice web server listens on the loopback address only.
- The only credential in the repository is the public OrangeHRM demo pair.
