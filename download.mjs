import https from 'https';
import fs from 'fs';
import { execSync } from 'child_process';
import path from 'path';

const url = 'https://codeload.github.com/circlebazarchannel-commits/lamia/zip/refs/heads/main';
const zipPath = 'repo.zip';

console.log('Downloading...');
https.get(url, (res) => {
  const fileStream = fs.createWriteStream(zipPath);
  res.pipe(fileStream);
  fileStream.on('finish', () => {
    fileStream.close();
    console.log('Downloaded. Extracting...');
    try {
      execSync('npx -y shx mkdir -p out_dir', { stdio: 'inherit' });
      execSync('jar xf ../repo.zip', { stdio: 'inherit', cwd: 'out_dir' });
      console.log('Extracted. Copying...');
      execSync('npx -y shx cp -rf out_dir/lamia-main/* ./', { stdio: 'inherit' });
      console.log('Done copying!');
    } catch (e) {
      console.error(e);
    }
  });
}).on('error', (e) => {
  console.error(e);
});
