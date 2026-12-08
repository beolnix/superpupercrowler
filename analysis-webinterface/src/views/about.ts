import { fill } from '../template';
import { page } from './layout';
import aboutTemplate from './templates/about.html?raw';
import scs from './templates/about-scs.html?raw';

export const renderAbout = (root: HTMLElement): void => {
  root.innerHTML = page(fill(aboutTemplate, { scsHtml: scs }));
};
