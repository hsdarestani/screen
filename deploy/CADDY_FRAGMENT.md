# Existing Caddy route

Keep the live Caddy configuration and Publisher routes unchanged. The intended isolated upstream is:

```caddyfile
quran.smarbiz.sbs {
  encode zstd gzip
  reverse_proxy 127.0.0.1:18080
}
```

Do not replace the entire edge file or redeploy Publisher.
