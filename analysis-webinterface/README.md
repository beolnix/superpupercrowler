# analysis-webinterface

Web interface for the RESTful services `analysis-lead` and `analysis-report`.

Stack: TypeScript, [Vite](https://vite.dev), Bootstrap 5, Vitest. No UI framework.

## Requirements

* Node.js 22 or newer (npm)

## Commands

```bash
npm install
npm run dev        # http://localhost:3000, /api is proxied to http://localhost:8080
npm test           # unit tests
npm run build      # type-check and build into dist/
```

## Publishing

Copy the content of `dist/` into `../analysis-monolith/analysis-web-static/src/main/resources/public/` and rebuild the Java modules (see the root README).

## Structure

* `src/main.ts` - hash router (`#/lead`, `#/report/<id>`, `#/about`)
* `src/api/client.ts` - typed client for the REST API
* `src/views/*.ts` - view logic (events, data loading)
* `src/views/templates/*.html` - HTML templates, imported with Vite's `?raw` suffix and filled via `src/template.ts` (`{{name}}` is HTML-escaped, `{{nameHtml}}` is inserted as is)
* `public/` - static files copied as is (favicon, diagram)
