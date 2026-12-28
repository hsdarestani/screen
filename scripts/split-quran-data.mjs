import fs from 'node:fs/promises';
import path from 'node:path';
const root=path.resolve(new URL('..',import.meta.url).pathname);
const source=JSON.parse(await fs.readFile(path.join(root,'packages/quran-data/verses.json'),'utf8'));
const out=path.join(root,'packages/quran-data/parts'); await fs.rm(out,{recursive:true,force:true}); await fs.mkdir(out,{recursive:true});
const size=500; for(let i=0;i<source.verses.length;i+=size){const n=String(i/size).padStart(2,'0');await fs.writeFile(path.join(out,`quran-part-${n}.json`),JSON.stringify({verses:source.verses.slice(i,i+size)}));}
await fs.writeFile(path.join(out,'quran-meta.json'),JSON.stringify({schemaVersion:source.schemaVersion,generatedAt:source.generatedAt,sources:source.sources,surahs:source.surahs.map(({ayahs,...s})=>s),totalVerses:source.verses.length},null,2));
console.log(`Wrote ${Math.ceil(source.verses.length/size)} parts`);
