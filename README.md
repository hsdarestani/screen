# Screen (working title)

Independent Quran verse lock-screen application for iOS and Android.

## Infrastructure target

- Public hostname: `quran.smarbiz.sbs` (DNS reserved for the existing Publisher VPS).
- Host provisioning target: `/opt/screen`, isolated from Publisher and other hosted applications.
- Shared Caddy edge; future application must use a dedicated service/container, private internal port, dedicated secrets and resource limits.
- No application, database, mobile build, accounts, store listing or payment integration has been created yet.
- The infrastructure workflow and its live acceptance evidence are maintained in the Publisher repository. Verify them before deploying.

## Developer handoff

Build an original product with equivalent core functionality to the user-provided reference: Quran verses displayed through platform-supported lock-screen features. Use original branding, UI and assets. Respect iOS/Android platform limitations and content licensing; do not claim unsupported behavior. German-first and Arabic Quran text. Keep a reproducible work log and acceptance evidence in this repository. Do not start implementation on the shared server until capacity and service isolation are verified.

This repository is public: never commit credentials, private configuration, signing material or user data.

## Verified checkpoint (2026-12-28)

- DNS A record created for `quran.smarbiz.sbs` (DNS-only, same VPS as Publisher).
- Host directory `/opt/screen` reserved; no application, DB or container started.
- Caddy HTTPS route added without restarting Publisher or existing services. `GET https://quran.smarbiz.sbs/healthz` returns HTTP 200 and `screen-infrastructure-ready`; root returns HTTP 503 deliberately until application deployment.
- GitHub Actions live acceptance: https://github.com/hsdarestani/publisher/actions/runs/52370654075 — passed, including public HTTPS and Publisher health.
- Persistent repository route: https://github.com/hsdarestani/publisher/commit/c32e692a87221bfdf4c07a4b3a0e210680179f10.
- Preflight reported about 5.2 GB available RAM and 160 GB free disk; recheck before resource allocation. A pre-existing live/on-disk Caddy discrepancy was detected; preserve the active configuration and do not replace the entire edge file or redeploy Publisher to publish Screen. The successful workflow added only the new hostname and retained all existing active routes.
- The deployment workflow remains in Publisher's existing protected production environment; use approved SSH/deployment mechanisms and do not copy credentials into this public repository.
