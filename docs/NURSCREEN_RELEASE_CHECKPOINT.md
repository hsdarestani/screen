# Release 99 · 1.0.3 (4) · Publisher app 7

2026-12-29. Continuation of IMPLEMENTATION_CHECKPOINT.md at daea5d833d8235f5a9f4641fa026a3e8f5949040. No new release or submission in this session.

- Android 1909/1919 omitted Quran data. 1921 was queued after 7fd0809cf4c83b9eb2cb78aea1aa0602270d90b6. Publisher requires sign-in. Preserve that AAB pending signature, version and byte-level comparison of all 13 base/assets/quran-part-00 through 12 JSON files.
- Publisher Actions 52573035506 job 162669853610 (Pixel 8 API 35, 7fd0809) failed before Gradle with "bash: ./gradlew: No such file or directory", exit 127. The runner assumes root or android/, project lives in apps/android. d70af3b1fd191abb6e8b48b304a80685ccd4121d adds root entry and checksum-pinned Gradle 8.10.2 wrapper. Separate exit 1 requires its log.
- Publisher deployment 52575876144 succeeded on 41beb86c4f8e92766fc1f9a02ae777e77566dd40. Live homepage rendered bilingual 37:176 and privacy, support, licenses opened. No deployment or infrastructure changes.
- Last documented iOS job 1920 failed compiling NurScreenWidget.swift:8 and had no archive/ExportOptions. Check latest job before retry. Recovered 680a1e255d2f58ff262a0b4ff14c616598e9df76 and b27baa6945f046605a61178608175758ba251b34 from recovery-ios-fix. Checks 52573629177 passed but did not compile Swift.
- Prior de-DE listing icons recorded. Compliance run 1, screenshots and both submission statuses require Publisher verification.
