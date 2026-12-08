export interface LeadResponse {
  uuid: string;
  url: string;
  createdAt?: string;
}

export interface HeadingInfo {
  level: number;
  amount: number;
}

interface ReportBase {
  isSuccessful: boolean;
  errorMessage?: string;
  url?: string;
}

export interface BasicReport extends ReportBase {
  title?: string;
  htmlDocumentVersion?: string;
  amountOfInternalLinks?: number;
  amountOfExternalLinks?: number;
  headingsInfo?: HeadingInfo[];
}

export interface LoginFormReport extends ReportBase {
  hasLoginForm?: boolean;
}

const ROOT = '/api/v1';

async function request<T>(path: string, init?: RequestInit): Promise<T> {
  const response = await fetch(`${ROOT}${path}`, {
    ...init,
    headers: { 'Content-Type': 'application/json', Accept: 'application/json', ...init?.headers }
  });
  if (!response.ok) {
    throw new Error(`${response.status} ${response.statusText}`);
  }
  return (await response.json()) as T;
}

export const createLead = (uuid: string, url: string) =>
  request<LeadResponse>('/analysis-lead', { method: 'POST', body: JSON.stringify({ uuid, url }) });

export const getBasicReport = (leadId: string) =>
  request<BasicReport>(`/basic-analysis-report/${encodeURIComponent(leadId)}`);

export const getLoginFormReport = (leadId: string) =>
  request<LoginFormReport>(`/login-form-analysis-report/${encodeURIComponent(leadId)}`);
