import { type BasicReport, getBasicReport, getLoginFormReport, type LoginFormReport } from '../api/client';
import { fill } from '../template';
import { page } from './layout';
import basicTemplate from './templates/report-basic.html?raw';
import errorTemplate from './templates/report-error.html?raw';
import headingTemplate from './templates/report-heading.html?raw';
import loginTemplate from './templates/report-login.html?raw';
import reportTemplate from './templates/report.html?raw';
import unavailableTemplate from './templates/report-unavailable.html?raw';

const RETRY_DELAY_MS = 1000;
const MAX_ATTEMPTS = 120;

function basicHtml(r: BasicReport): string {
  if (!r.isSuccessful) return fill(errorTemplate, { ...r });
  const headingsHtml = (r.headingsInfo ?? []).map((h) => fill(headingTemplate, { ...h })).join('');
  return fill(basicTemplate, { ...r, headingsHtml });
}

function loginHtml(r: LoginFormReport): string {
  return fill(r.isSuccessful ? loginTemplate : errorTemplate, { ...r });
}

// reports are generated asynchronously, so poll until the report shows up
function poll<T>(load: () => Promise<T>, target: HTMLElement, render: (r: T) => string, isActive: () => boolean): void {
  const attempt = async (n: number): Promise<void> => {
    if (!isActive()) return;
    try {
      target.innerHTML = render(await load());
    } catch {
      if (n >= MAX_ATTEMPTS) {
        target.innerHTML = unavailableTemplate;
        return;
      }
      setTimeout(() => void attempt(n + 1), RETRY_DELAY_MS);
    }
  };
  void attempt(1);
}

export function renderReport(root: HTMLElement, leadId: string): void {
  root.innerHTML = page(reportTemplate);
  const isActive = () => root.contains(document.getElementById('basic-report'));
  poll(() => getBasicReport(leadId), root.querySelector<HTMLElement>('#basic-report')!, basicHtml, isActive);
  poll(() => getLoginFormReport(leadId), root.querySelector<HTMLElement>('#login-report')!, loginHtml, isActive);
}
