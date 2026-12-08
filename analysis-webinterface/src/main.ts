import 'bootstrap/js/dist/tab';
import './styles.scss';
import { renderAbout } from './views/about';
import { renderLead } from './views/lead';
import { renderReport } from './views/report';

const root = document.getElementById('app')!;

function route(): void {
  const [, name, param] = location.hash.split('/');
  switch (name) {
    case 'about':
      return renderAbout(root);
    case 'report':
      return param ? renderReport(root, decodeURIComponent(param)) : renderLead(root);
    default:
      return renderLead(root);
  }
}

addEventListener('hashchange', route);
route();
