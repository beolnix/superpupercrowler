import { fill } from '../template';
import layout from './templates/layout.html?raw';

export const page = (contentHtml: string): string => fill(layout, { contentHtml });
