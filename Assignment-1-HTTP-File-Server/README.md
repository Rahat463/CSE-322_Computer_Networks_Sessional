# Assignment 1 — Multithreaded HTTP File Server

A web server and an upload client built **from scratch using only Java socket
programming** — no high-level HTTP libraries and no JavaScript, as required by
the [specification](spec/Assignment_1.pdf).

## Task 1 — HTTP File Server

A multithreaded server that handles HTTP/1.0 `GET` requests:

- Listens on port **5048** (last four digits of student ID `2005048`).
- Handles each request in a **separate thread** (`Worker`), so downloads do not
  block other requests.
- **Directory listing:** browsing a directory renders an HTML page listing its
  contents as links. Sub-directories are shown in **bold-italic** to distinguish
  them from files.
- **Inline viewing:** text and image files (`.txt`, `.jpg`, `.png`, ...) are
  rendered inline in the browser; all other types trigger a **download**, sent
  in fixed-size **chunks**.
- **Correct MIME types** and **status codes** (`200 OK`, `404 Not Found`).
- A **404** page is shown in the browser and logged to the server console.
- Every request/response is written to a **log file**.

## Task 2 — Upload Client

A console client (`Client`) that uploads files to the server's `uploaded/`
directory:

- Connects to the server, takes a file name from the console.
- Only **text and image files** (`.txt`, `.jpg`, `.png`, `.mp4`, ...) are
  allowed; invalid names/formats raise an error on both client and server.
- Each upload runs in its **own thread**, so multiple files upload in parallel.
- Files are transferred in fixed-size **chunks**.

Request formats used (per the spec):

```
GET /<path> HTTP/1.0       # browser → server
UPLOAD <filename>          # client  → server
```

## Source

| File | Role |
|------|------|
| [`src/HTTPServerSkeleton.java`](src/HTTPServerSkeleton.java) | Server entry point — accepts connections, spawns a `Worker` per client. |
| [`src/Worker.java`](src/Worker.java) | Per-connection thread: parses requests, serves files/listings, handles uploads, writes logs. |
| [`src/Client.java`](src/Client.java) | Multithreaded upload client. |

## Build & Run

```bash
cd src
javac *.java

# Start the server (listens on port 5048)
java HTTPServerSkeleton

# In another terminal, run the upload client
java Client
```

Then open `http://localhost:5048/` in a browser to browse the served directory.
