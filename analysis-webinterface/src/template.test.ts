import { describe, expect, it } from 'vitest';
import { fill } from './template';

describe('fill', () => {
  it('escapes values and keeps *Html placeholders raw', () => {
    expect(fill('<b>{{a}}</b>{{bHtml}}{{missing}}', { a: '<i>', bHtml: '<u>x</u>' })).toBe('<b>&lt;i&gt;</b><u>x</u>');
  });
});
