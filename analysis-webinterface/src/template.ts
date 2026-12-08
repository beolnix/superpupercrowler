import { escapeHtml } from './util';

// Replaces {{name}} with the HTML-escaped value; placeholders ending with "Html" are inserted as is.
export function fill(template: string, values: Record<string, unknown> = {}): string {
  return template.replace(/\{\{(\w+)\}\}/g, (_, key: string) =>
    key.endsWith('Html') ? String(values[key] ?? '') : escapeHtml(values[key]));
}
