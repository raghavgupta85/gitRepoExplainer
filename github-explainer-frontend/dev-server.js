import http from 'http';
import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';
import * as esbuild from 'esbuild';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const PORT = 5173;
const srcDir = path.join(__dirname, 'src');

// Cache for transpiled files
const transpileCache = new Map();

async function transpileTypeScript(filePath) {
  if (transpileCache.has(filePath)) {
    return transpileCache.get(filePath);
  }

  try {
    const source = fs.readFileSync(filePath, 'utf8');
    const result = await esbuild.transform(source, {
      loader: filePath.endsWith('.tsx') ? 'tsx' : 'ts',
      jsx: 'automatic',
      target: 'es2020',
    });
    
    transpileCache.set(filePath, result.code);
    return result.code;
  } catch (err) {
    console.error(`Transpile error in ${filePath}:`, err.message);
    return `console.error("Error transpiling ${filePath}: ${err.message}");`;
  }
}

const server = http.createServer(async (req, res) => {
  const url = new URL(req.url, `http://localhost:${PORT}`);
  let filePath = path.join(__dirname, url.pathname);

  // CORS headers
  res.setHeader('Access-Control-Allow-Origin', '*');
  res.setHeader('Access-Control-Allow-Methods', 'GET, POST, PUT, DELETE');
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type');
  res.setHeader('Cache-Control', 'no-cache, no-store, must-revalidate');

  try {
    // Handle root and directories - serve index.html
    if (url.pathname === '/' || (fs.existsSync(filePath) && fs.statSync(filePath).isDirectory())) {
      filePath = path.join(__dirname, 'index.html');
    }

    // Check if file exists
    if (fs.existsSync(filePath) && fs.statSync(filePath).isFile()) {
      // Handle TypeScript files
      if (filePath.endsWith('.tsx') || filePath.endsWith('.ts')) {
        const transpiledCode = await transpileTypeScript(filePath);
        res.writeHead(200, { 'Content-Type': 'text/javascript; charset=utf-8' });
        res.end(transpiledCode);
        return;
      }

      // Handle static files
      const content = fs.readFileSync(filePath, 'utf8');
      
      if (filePath.endsWith('.html')) {
        res.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
      } else if (filePath.endsWith('.js')) {
        res.writeHead(200, { 'Content-Type': 'text/javascript; charset=utf-8' });
      } else if (filePath.endsWith('.css')) {
        res.writeHead(200, { 'Content-Type': 'text/css; charset=utf-8' });
      } else if (filePath.endsWith('.json')) {
        res.writeHead(200, { 'Content-Type': 'application/json; charset=utf-8' });
      } else if (filePath.endsWith('.svg')) {
        res.writeHead(200, { 'Content-Type': 'image/svg+xml; charset=utf-8' });
      } else {
        res.writeHead(200, { 'Content-Type': 'text/plain; charset=utf-8' });
      }
      
      res.end(content);
    } else {
      // SPA fallback - serve index.html for unknown routes
      const indexPath = path.join(__dirname, 'index.html');
      if (fs.existsSync(indexPath)) {
        const content = fs.readFileSync(indexPath, 'utf8');
        res.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
        res.end(content);
      } else {
        res.writeHead(404);
        res.end('Not Found');
      }
    }
  } catch (err) {
    console.error('Server error:', err);
    res.writeHead(500);
    res.end(`Server Error: ${err.message}`);
  }
});

server.listen(PORT, '0.0.0.0', () => {
  console.log(`\n✓ Dev server with TypeScript support running at http://localhost:${PORT}/\n`);
});
