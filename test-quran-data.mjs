import test from 'node:test';import assert from 'node:assert/strict';import {loadQuranData} from './packages/quran-data/load.mjs';
const p=await loadQuranData('packages/quran-data');
test('complete corpus',()=>{assert.equal(p.surahs.length,114);assert.equal(p.verses.length,6236);assert.equal(new Set(p.verses.map(v=>`${v.surah}:${v.ayah}`)).size,6236)});
test('known verse and licensing',()=>{const v=p.verses.find(v=>v.surah===24&&v.ayah===35);assert.ok(v);assert.match(v.arabic,/ٱللَّه/);assert.match(v.german,/^Allah ist das Licht/);assert.match(p.sources.arabic.url,/tanzil/);assert.match(p.sources.german.url,/quranenc/)});
