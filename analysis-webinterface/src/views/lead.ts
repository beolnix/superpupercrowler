import { createLead } from '../api/client';
import { uuid } from '../util';
import { page } from './layout';
import leadTemplate from './templates/lead.html?raw';

export function renderLead(root: HTMLElement): void {
  root.innerHTML = page(leadTemplate);

  const form = root.querySelector<HTMLFormElement>('#lead-form')!;
  const input = root.querySelector<HTMLInputElement>('#site')!;
  const error = root.querySelector<HTMLElement>('#lead-error')!;

  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    error.textContent = '';
    try {
      const lead = await createLead(uuid(), input.value.trim());
      location.hash = `#/report/${lead.uuid}`;
    } catch (e) {
      error.textContent = `Failed to submit the url: ${(e as Error).message}`;
    }
  });
}
