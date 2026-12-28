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
