import { describe, expect, it } from 'vitest';
import { escapeHtml, uuid } from './util';

describe('util', () => {
  it('escapes html', () => {
    expect(escapeHtml('<script>"a"&\'b\'</script>')).toBe('&lt;script&gt;&quot;a&quot;&amp;&#39;b&#39;&lt;/script&gt;');
    expect(escapeHtml(undefined)).toBe('');
  });

  it('generates v4 uuids', () => {
    const id = uuid();
    expect(id).toMatch(/^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$/);
    expect(uuid()).not.toBe(id);
  });
});
