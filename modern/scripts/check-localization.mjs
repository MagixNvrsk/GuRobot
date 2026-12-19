import fs from 'node:fs';
import path from 'node:path';

const projectRoot = process.cwd();
const catalogPath = path.join(projectRoot, 'src', 'i18n.ts');
const catalog = fs.readFileSync(catalogPath, 'utf8');

const ruMatch = catalog.match(/  ru: \{([\s\S]*?)\n  \},\n  en: \{/);
const enMatch = catalog.match(/  en: \{([\s\S]*?)\n  \},\n\} as const/);

if (!ruMatch || !enMatch) {
  throw new Error('Unable to parse RU/EN translation catalog sections.');
}

const topLevelKeys = (section) =>
  [...section.matchAll(/^    ([A-Za-z][A-Za-z0-9]*):/gm)].map((match) => match[1]);

const ruKeys = topLevelKeys(ruMatch[1]);
const enKeys = topLevelKeys(enMatch[1]);
const missingInEnglish = ruKeys.filter((key) => !enKeys.includes(key));
const missingInRussian = enKeys.filter((key) => !ruKeys.includes(key));

if (missingInEnglish.length || missingInRussian.length) {
  throw new Error(
    [
      missingInEnglish.length ? `Missing in EN: ${missingInEnglish.join(', ')}` : '',
      missingInRussian.length ? `Missing in RU: ${missingInRussian.join(', ')}` : '',
    ].filter(Boolean).join('\n'),
  );
}

const roots = [
  path.join(projectRoot, 'App.tsx'),
  path.join(projectRoot, 'src'),
  path.join(projectRoot, 'android', 'app', 'src', 'main', 'res'),
];
const allowedExtensions = new Set(['.ts', '.tsx', '.kt', '.xml', '.json', '.strings']);
const chineseCharacters = /[\u3400-\u9FFF]/u;
const violations = [];

function inspect(target) {
  if (!fs.existsSync(target)) return;
  const stat = fs.statSync(target);
  if (stat.isDirectory()) {
    for (const entry of fs.readdirSync(target)) inspect(path.join(target, entry));
    return;
  }
  if (!allowedExtensions.has(path.extname(target))) return;
  const content = fs.readFileSync(target, 'utf8');
  if (chineseCharacters.test(content)) violations.push(path.relative(projectRoot, target));
}

for (const root of roots) inspect(root);

if (violations.length) {
  throw new Error(`Chinese characters found in shipped UI source/resources:\n${violations.join('\n')}`);
}

console.log(`Localization checks passed: ${ruKeys.length} matching RU/EN top-level keys; no Chinese characters in scanned UI sources/resources.`);
