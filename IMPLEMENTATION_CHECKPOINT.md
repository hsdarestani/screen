# NūrScreen implementation checkpoint

Updated: 2026-12-29

## GitHub progress commits

- `fdbc6519be199a82964398b259e44488cab0f4c8` — initial persistent checkpoint.
- `fff73959e9e57344543e5c47ddeff01f4346745d` — first product tree.
- `6a38f56719d5899efceaa1116291d23fe84468ed` — corrected tree attempt.
- `c40a74135d5c36e035f9492b3f808b7344d8a019` — final UTF-8 product sources and split Quran parts.
- `bd03d338a23b29828462375fbfec9b1546e6f358` — corrected Glance Compose colors.
- `633ec73b8a14f73ee79bc165ed7f8665d557b944` — validates deployment secrets before SSH.
- `2656886c927c099ebec173f84a142b210413f119` — deployment instructions.
- `c1fdcafd85feb9b113b204bcc9a9ab3823e71862` — latest CI verification and current verified source revision.
- **Pending checkpoint commit** — records deployment attempt `52397278032` and current live status.

## Completed

- Reference video analysis and official platform decision recorded in `docs/PRODUCT_ANALYSIS.md` and `docs/OFFICIAL_API_NOTES.md`.
- Complete 6,236-ayah offline corpus fetched and split into reproducible parts. Arabic is Tanzil Uthmani. German is Bubenheim/Elyas via AlQuran Cloud. Source terms are in `packages/quran-data/LICENSES.md`.
- German-first public web product, support pages, privacy page, licensing page and read-only verse API created in `apps/web`.
- Android native project created with wallpaper rendering, `WallpaperManager.FLAG_LOCK`, WorkManager, boot rescheduling and Jetpack Glance keyguard/home widget.
- iOS SwiftUI app and WidgetKit extension created with `accessoryRectangular` Lock Screen widget, Home Screen sizes, offline timeline and supported wallpaper export.
- Isolated Docker deployment, conservative resource limits, manual protected deployment workflow and Caddy fragment created.
- Automated data, API and native source checks created.

## Verification

- `npm test` passes 4 tests.
- `npm run check:native` passes 7 source checks.
- CI run `52394196547` completed successfully for revision `c1fdcafd85feb9b113b204bcc9a9ab3823e71862`.
- Deployment run `52397278032` was manually dispatched for revision `c1fdcafd85feb9b113b204bcc9a9ab3823e71862` on 2026-12-29. It failed at **Validate deployment secrets** because all four protected environment secrets were empty: `SSH_PRIVATE_KEY`, `SSH_KNOWN_HOSTS`, `SSH_HOST`, `SSH_USER`. SSH was never attempted, source was not uploaded, Docker was not run, and active services were not changed.
- Live `https://quran.smarbiz.sbs/healthz` still returns `screen-infrastructure-ready`.
- Live `https://quran.smarbiz.sbs/support` still returns `Screen infrastructure reserved; application not deployed.`
- Browser access to `https://publisher.smarbiz.sbs` reached the Publisher sign-in page. Publisher app/release records and store-console records remain unverified in this session.
- Docker, Android Gradle and Xcode are unavailable in this Linux execution environment, so Android/iOS device checks remain pending.

## Outstanding

1. Configure the protected GitHub environment `nurscreen-production` with the authorized Publisher VPS SSH helper values, then rerun `.github/workflows/deploy.yml` for `c1fdcafd85feb9b113b204bcc9a9ab3823e71862`.
2. Verify public `/healthz`, `/support`, `/privacy`, `/licenses`, `/api/verses` and `/api/surahs` after deployment.
3. Run Android Gradle build and real-device or supported-emulator acceptance.
4. Generate the iOS Xcode project on macOS, build/sign it and perform real-device acceptance on iOS 17+.
5. In Publisher, verify existing Android/iOS app records, configure signing and build agents, create signed artifacts, upload authentic screenshots and German store metadata, then submit to Google Play and App Store Connect. Do not create duplicates.
6. Record exact Publisher app/release/job IDs, build numbers, CI/deployment runs and actual store submission states here.

## Exact continuation

Start at the repository root, run `npm test && npm run check:native`, then configure the protected deployment secrets through the existing authorized Publisher production environment and rerun the deployment. Do not repeat infrastructure provisioning. Preserve Publisher, TaskService, SadiQ and active Caddy routes. Never expose SSH credentials in chat or commits.
