# Protected deployment

The production workflow is `.github/workflows/deploy.yml`. It is manual by design and targets only `/opt/screen`.

## Required GitHub environment

Create or select the environment named `nurscreen-production` in the `hsdarestani/screen` repository and add these **environment secrets**:

| Secret | Purpose |
|---|---|
| `SSH_HOST` | Hostname or address of the existing Publisher VPS |
| `SSH_USER` | Existing deployment user with access to `/opt/screen` |
| `SSH_PRIVATE_KEY` | Dedicated private key for the deployment user |
| `SSH_KNOWN_HOSTS` | Pinned `known_hosts` entry for the VPS |

Do not put values in the repository, issue comments or chat. The workflow validates all four values before writing SSH files or attempting a connection.

## Run and verify

1. Open the Actions page for **NūrScreen production deployment**.
2. Select **Run workflow**, leave `revision` as `main`, and submit.
3. The workflow uploads the repository to `/opt/screen`, runs `deploy/install.sh`, and checks `https://quran.smarbiz.sbs/healthz`.
4. Confirm the response reports `service: nurscreen-web` and `verses: 6236`.

The workflow never modifies Publisher, TaskService, SadiQ or the active Caddy file. It binds NūrScreen on `127.0.0.1:18080` and uses the existing prepared Caddy route.
