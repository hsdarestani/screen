import fs from 'node:fs/promises';
import path from 'node:path';
export async function loadQuranData(base=path.dirname(new URL(import.meta.url).pathname)) {
  const partsDir=path.join(base,'parts');
  const meta=JSON.parse(await fs.readFile(path.join(partsDir,'quran-meta.json'),'utf8'));
  const names=(await fs.readdir(partsDir)).filter(n=>n.startsWith('quran-part-')&&n.endsWith('.json')).sort();
  const verses=[]; for(const name of names) verses.push(...JSON.parse(await fs.readFile(path.join(partsDir,name),'utf8')).verses);
  return {...meta,verses};
}
