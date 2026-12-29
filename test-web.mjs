import test,{after} from 'node:test';import assert from 'node:assert/strict';import {spawn} from 'node:child_process';let c;const port=18123,b=`http://127.0.0.1:${port}`;async function start(){c=spawn(process.execPath,['apps/web/src/server.mjs'],{env:{...process.env,PORT:String(port)},stdio:'ignore'});for(let i=0;i<50;i++){try{if((await fetch(`${b}/healthz`)).ok)return}catch{}await new Promise(r=>setTimeout(r,100))}throw Error('server did not start')};after(()=>c?.kill());test('health and verse API',async()=>{await start();let h=await(await fetch(`${b}/healthz`)).json();assert.equal(h.ok,true);assert.equal(h.content.verses,6236);let v=await(await fetch(`${b}/api/verses?date=2026-12-29&count=3`)).json();assert.equal(v.verses.length,3);assert.ok(v.verses[0].german.length>10)});test('German support pages',async()=>{for(const r of ['/','/support','/privacy','/licenses']){let x=await fetch(`${b}${r}`);assert.equal(x.status,200);assert.match(await x.text(),/NūrScreen/)}});
test('Play privacy policy URL serves the canonical German policy', async () => {
  const canonical = await (await fetch(b + '/privacy')).text();
  for (const route of ['/privacy-policy', '/privacy-policy/']) {
    const response = await fetch(b + route);
    assert.equal(response.status, 200);
    assert.equal(await response.text(), canonical);
  }
});
