#!/usr/bin/env python3
import http.server
import socketserver
import os
from urllib.parse import urlparse

PORT = 5173

class SPAHandler(http.server.SimpleHTTPRequestHandler):
    def do_GET(self):
        # Parse the URL path
        parsed_path = urlparse(self.path)
        requested_file = parsed_path.path.lstrip('/')
        
        # Try to serve the requested file
        file_path = os.path.join(os.getcwd(), requested_file)
        
        if os.path.isfile(file_path):
            # If it's a file, serve it normally
            return super().do_GET()
        
        # For any other request (including routes), serve index.html
        self.send_response(200)
        self.send_header('Content-type', 'text/html')
        self.end_headers()
        
        with open('index.html', 'rb') as f:
            self.wfile.write(f.read())
    
    def end_headers(self):
        # Disable caching for development
        self.send_header('Cache-Control', 'no-store, no-cache, must-revalidate, max-age=0')
        return super().end_headers()

if __name__ == '__main__':
    Handler = SPAHandler
    with socketserver.TCPServer(("", PORT), Handler) as httpd:
        print(f"Serving on http://localhost:{PORT}/")
        print("Press Ctrl+C to stop")
        httpd.serve_forever()
