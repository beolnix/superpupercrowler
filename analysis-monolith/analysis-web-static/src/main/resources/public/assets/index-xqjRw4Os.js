var e=(e,t)=>()=>(t||(e((t={exports:{}}).exports,t,t.exports),e=null),t.exports);(function(){let e=document.createElement(`link`).relList;if(e&&e.supports&&e.supports(`modulepreload`))return;for(let e of document.querySelectorAll(`link[rel="modulepreload"]`))n(e);new MutationObserver(e=>{for(let t of e)if(t.type===`childList`)for(let e of t.addedNodes)e.tagName===`LINK`&&e.rel===`modulepreload`&&n(e)}).observe(document,{childList:!0,subtree:!0});function t(e){let t={};return e.integrity&&(t.integrity=e.integrity),e.referrerPolicy&&(t.referrerPolicy=e.referrerPolicy),t.credentials=e.crossOrigin===`use-credentials`?`include`:e.crossOrigin===`anonymous`?`omit`:`same-origin`,t}function n(e){if(e.ep)return;e.ep=!0;let n=t(e);fetch(e.href,n)}})();var t=e(((e,t,n)=>{var r;(function(n,i){typeof e==`object`&&t!==void 0?t.exports=i():typeof r==`function`&&r.amd?r(i):(n=typeof globalThis<`u`?globalThis:n||self,n.Data=i())})(n,(function(){let e=new Map;return{set(t,n,r){e.has(t)||e.set(t,new Map);let i=e.get(t);!i.has(n)&&i.size!==0?console.error(`Bootstrap doesn't allow more than one instance per element. Bound instance: ${Array.from(i.keys())[0]}.`):i.set(n,r)},get(t,n){return e.has(t)&&e.get(t).get(n)||null},remove(t,n){if(!e.has(t))return;let r=e.get(t);r.delete(n),r.size===0&&e.delete(t)}}}))})),n=e(((e,t,n)=>{var r;(function(n,i){typeof e==`object`&&t!==void 0?i(e):typeof r==`function`&&r.amd?r([`exports`],i):(n=typeof globalThis<`u`?globalThis:n||self,i(n.Index={}))})(n,(function(e){let t=`transitionend`,n=e=>(e&&window.CSS&&window.CSS.escape&&(e=e.replace(/#([^\s"#']+)/g,(e,t)=>`#${CSS.escape(t)}`)),e),r=e=>e==null?`${e}`:Object.prototype.toString.call(e).match(/\s([a-z]+)/i)[1].toLowerCase(),i=e=>{do e+=Math.floor(Math.random()*1e6);while(document.getElementById(e));return e},a=e=>{if(!e)return 0;let{transitionDuration:t,transitionDelay:n}=window.getComputedStyle(e);return!Number.parseFloat(t)&&!Number.parseFloat(n)?0:(t=t.split(`,`)[0],n=n.split(`,`)[0],(Number.parseFloat(t)+Number.parseFloat(n))*1e3)},o=e=>{e.dispatchEvent(new Event(t))},s=e=>!e||typeof e!=`object`?!1:(e.jquery!==void 0&&(e=e[0]),e.nodeType!==void 0),c=e=>s(e)?e.jquery?e[0]:e:typeof e==`string`&&e.length>0?document.querySelector(n(e)):null,l=e=>{if(!s(e)||e.getClientRects().length===0)return!1;let t=getComputedStyle(e).getPropertyValue(`visibility`)===`visible`,n=e.closest(`details:not([open])`);if(!n)return t;if(n!==e){let t=e.closest(`summary`);if(t&&t.parentNode!==n||t===null)return!1}return t},u=e=>!e||e.nodeType!==Node.ELEMENT_NODE||e.classList.contains(`disabled`)?!0:e.disabled===void 0?e.hasAttribute(`disabled`)&&e.getAttribute(`disabled`)!==`false`:e.disabled,d=e=>{if(!document.documentElement.attachShadow)return null;if(typeof e.getRootNode==`function`){let t=e.getRootNode();return t instanceof ShadowRoot?t:null}return e instanceof ShadowRoot?e:e.parentNode?d(e.parentNode):null},f=()=>{},p=e=>{e.offsetHeight},m=()=>window.jQuery&&!document.body.hasAttribute(`data-bs-no-jquery`)?window.jQuery:null,h=[],g=e=>{document.readyState===`loading`?(h.length||document.addEventListener(`DOMContentLoaded`,()=>{for(let e of h)e()}),h.push(e)):e()},_=()=>document.documentElement.dir===`rtl`,v=e=>{g(()=>{let t=m();if(t){let n=e.NAME,r=t.fn[n];t.fn[n]=e.jQueryInterface,t.fn[n].Constructor=e,t.fn[n].noConflict=()=>(t.fn[n]=r,e.jQueryInterface)}})},y=(e,t=[],n=e)=>typeof e==`function`?e.call(...t):n;e.defineJQueryPlugin=v,e.execute=y,e.executeAfterTransition=(e,n,r=!0)=>{if(!r){y(e);return}let i=a(n)+5,s=!1,c=({target:r})=>{r===n&&(s=!0,n.removeEventListener(t,c),y(e))};n.addEventListener(t,c),setTimeout(()=>{s||o(n)},i)},e.findShadowRoot=d,e.getElement=c,e.getNextActiveElement=(e,t,n,r)=>{let i=e.length,a=e.indexOf(t);return a===-1?!n&&r?e[i-1]:e[0]:(a+=n?1:-1,r&&(a=(a+i)%i),e[Math.max(0,Math.min(a,i-1))])},e.getTransitionDurationFromElement=a,e.getUID=i,e.getjQuery=m,e.isDisabled=u,e.isElement=s,e.isRTL=_,e.isVisible=l,e.noop=f,e.onDOMContentLoaded=g,e.parseSelector=n,e.reflow=p,e.toType=r,e.triggerTransitionEnd=o,Object.defineProperty(e,Symbol.toStringTag,{value:`Module`})}))})),r=e(((e,t,r)=>{var i;(function(r,a){typeof e==`object`&&t!==void 0?t.exports=a(n()):typeof i==`function`&&i.amd?i([`../util/index`],a):(r=typeof globalThis<`u`?globalThis:r||self,r.EventHandler=a(r.Index))})(r,(function(e){let t=/[^.]*(?=\..*)\.|.*/,n=/\..*/,r=/::\d+$/,i={},a=1,o={mouseenter:`mouseover`,mouseleave:`mouseout`},s=new Set(`click.dblclick.mouseup.mousedown.contextmenu.mousewheel.DOMMouseScroll.mouseover.mouseout.mousemove.selectstart.selectend.keydown.keypress.keyup.orientationchange.touchstart.touchmove.touchend.touchcancel.pointerdown.pointermove.pointerup.pointerleave.pointercancel.gesturestart.gesturechange.gestureend.focus.blur.change.reset.select.submit.focusin.focusout.load.unload.beforeunload.resize.move.DOMContentLoaded.readystatechange.error.abort.scroll`.split(`.`));function c(e,t){return t&&`${t}::${a++}`||e.uidEvent||a++}function l(e){let t=c(e);return e.uidEvent=t,i[t]=i[t]||{},i[t]}function u(e,t){return function n(r){return y(r,{delegateTarget:e}),n.oneOff&&v.off(e,r.type,t),t.apply(e,[r])}}function d(e,t,n){return function r(i){let a=e.querySelectorAll(t);for(let{target:o}=i;o&&o!==this;o=o.parentNode)for(let s of a)if(s===o)return y(i,{delegateTarget:o}),r.oneOff&&v.off(e,i.type,t,n),n.apply(o,[i])}}function f(e,t,n=null){return Object.values(e).find(e=>e.callable===t&&e.delegationSelector===n)}function p(e,t,n){let r=typeof t==`string`,i=r?n:t||n,a=_(e);return s.has(a)||(a=e),[r,i,a]}function m(e,n,r,i,a){if(typeof n!=`string`||!e)return;let[s,m,h]=p(n,r,i);n in o&&(m=(e=>function(t){if(!t.relatedTarget||t.relatedTarget!==t.delegateTarget&&!t.delegateTarget.contains(t.relatedTarget))return e.call(this,t)})(m));let g=l(e),_=g[h]||(g[h]={}),v=f(_,m,s?r:null);if(v){v.oneOff=v.oneOff&&a;return}let y=c(m,n.replace(t,``)),b=s?d(e,r,m):u(e,m);b.delegationSelector=s?r:null,b.callable=m,b.oneOff=a,b.uidEvent=y,_[y]=b,e.addEventListener(h,b,s)}function h(e,t,n,r,i){let a=f(t[n],r,i);a&&(e.removeEventListener(n,a,!!i),delete t[n][a.uidEvent])}function g(e,t,n,r){let i=t[n]||{};for(let[a,o]of Object.entries(i))a.includes(r)&&h(e,t,n,o.callable,o.delegationSelector)}function _(e){return e=e.replace(n,``),o[e]||e}let v={on(e,t,n,r){m(e,t,n,r,!1)},one(e,t,n,r){m(e,t,n,r,!0)},off(e,t,n,i){if(typeof t!=`string`||!e)return;let[a,o,s]=p(t,n,i),c=s!==t,u=l(e),d=u[s]||{},f=t.startsWith(`.`);if(o!==void 0){if(!Object.keys(d).length)return;h(e,u,s,o,a?n:null)}else{if(f)for(let n of Object.keys(u))g(e,u,n,t.slice(1));for(let[n,i]of Object.entries(d)){let a=n.replace(r,``);(!c||t.includes(a))&&h(e,u,s,i.callable,i.delegationSelector)}}},trigger(t,n,r){if(typeof n!=`string`||!t)return null;let i=e.getjQuery(),a=n!==_(n),o=null,s=!0,c=!0,l=!1;a&&i&&(o=i.Event(n,r),i(t).trigger(o),s=!o.isPropagationStopped(),c=!o.isImmediatePropagationStopped(),l=o.isDefaultPrevented());let u=y(new Event(n,{bubbles:s,cancelable:!0}),r);return l&&u.preventDefault(),c&&t.dispatchEvent(u),u.defaultPrevented&&o&&o.preventDefault(),u}};function y(e,t={}){for(let[n,r]of Object.entries(t))try{e[n]=r}catch{Object.defineProperty(e,n,{configurable:!0,get(){return r}})}return e}return v}))})),i=e(((e,t,n)=>{var r;(function(n,i){typeof e==`object`&&t!==void 0?t.exports=i():typeof r==`function`&&r.amd?r(i):(n=typeof globalThis<`u`?globalThis:n||self,n.Manipulator=i())})(n,(function(){function e(e){if(e===`true`)return!0;if(e===`false`)return!1;if(e===Number(e).toString())return Number(e);if(e===``||e===`null`)return null;if(typeof e!=`string`)return e;try{return JSON.parse(decodeURIComponent(e))}catch{return e}}function t(e){return e.replace(/[A-Z]/g,e=>`-${e.toLowerCase()}`)}return{setDataAttribute(e,n,r){e.setAttribute(`data-bs-${t(n)}`,r)},removeDataAttribute(e,n){e.removeAttribute(`data-bs-${t(n)}`)},getDataAttributes(t){if(!t)return{};let n={},r=Object.keys(t.dataset).filter(e=>e.startsWith(`bs`)&&!e.startsWith(`bsConfig`));for(let i of r){let r=i.replace(/^bs/,``);r=r.charAt(0).toLowerCase()+r.slice(1),n[r]=e(t.dataset[i])}return n},getDataAttribute(n,r){return e(n.getAttribute(`data-bs-${t(r)}`))}}}))})),a=e(((e,t,r)=>{var a;(function(r,o){typeof e==`object`&&t!==void 0?t.exports=o(i(),n()):typeof a==`function`&&a.amd?a([`../dom/manipulator`,`./index`],o):(r=typeof globalThis<`u`?globalThis:r||self,r.Config=o(r.Manipulator,r.Index))})(r,(function(e,t){class n{static get Default(){return{}}static get DefaultType(){return{}}static get NAME(){throw Error(`You have to implement the static method "NAME", for each component!`)}_getConfig(e){return e=this._mergeConfigObj(e),e=this._configAfterMerge(e),this._typeCheckConfig(e),e}_configAfterMerge(e){return e}_mergeConfigObj(n,r){let i=t.isElement(r)?e.getDataAttribute(r,`config`):{};return{...this.constructor.Default,...typeof i==`object`?i:{},...t.isElement(r)?e.getDataAttributes(r):{},...typeof n==`object`?n:{}}}_typeCheckConfig(e,n=this.constructor.DefaultType){for(let[r,i]of Object.entries(n)){let n=e[r],a=t.isElement(n)?`element`:t.toType(n);if(!new RegExp(i).test(a))throw TypeError(`${this.constructor.NAME.toUpperCase()}: Option "${r}" provided type "${a}" but expected type "${i}".`)}}}return n}))})),o=e(((e,i,o)=>{var s;(function(o,c){typeof e==`object`&&i!==void 0?i.exports=c(t(),r(),a(),n()):typeof s==`function`&&s.amd?s([`./dom/data`,`./dom/event-handler`,`./util/config`,`./util/index`],c):(o=typeof globalThis<`u`?globalThis:o||self,o.BaseComponent=c(o.Data,o.EventHandler,o.Config,o.Index))})(o,(function(e,t,n,r){class i extends n{constructor(t,n){super(),t=r.getElement(t),t&&(this._element=t,this._config=this._getConfig(n),e.set(this._element,this.constructor.DATA_KEY,this))}dispose(){e.remove(this._element,this.constructor.DATA_KEY),t.off(this._element,this.constructor.EVENT_KEY);for(let e of Object.getOwnPropertyNames(this))this[e]=null}_queueCallback(e,t,n=!0){r.executeAfterTransition(e,t,n)}_getConfig(e){return e=this._mergeConfigObj(e,this._element),e=this._configAfterMerge(e),this._typeCheckConfig(e),e}static getInstance(t){return e.get(r.getElement(t),this.DATA_KEY)}static getOrCreateInstance(e,t={}){return this.getInstance(e)||new this(e,typeof t==`object`?t:null)}static get VERSION(){return`5.3.9`}static get DATA_KEY(){return`bs.${this.NAME}`}static get EVENT_KEY(){return`.${this.DATA_KEY}`}static eventName(e){return`${e}${this.EVENT_KEY}`}}return i}))})),s=e(((e,t,r)=>{var i;(function(r,a){typeof e==`object`&&t!==void 0?t.exports=a(n()):typeof i==`function`&&i.amd?i([`../util/index`],a):(r=typeof globalThis<`u`?globalThis:r||self,r.SelectorEngine=a(r.Index))})(r,(function(e){let t=t=>{let n=t.getAttribute(`data-bs-target`);if(!n||n===`#`){let e=t.getAttribute(`href`);if(!e||!e.includes(`#`)&&!e.startsWith(`.`))return null;e.includes(`#`)&&!e.startsWith(`#`)&&(e=`#${e.split(`#`)[1]}`),n=e&&e!==`#`?e.trim():null}return n?n.split(`,`).map(t=>e.parseSelector(t)).join(`,`):null},n={find(e,t=document.documentElement){return[].concat(...Element.prototype.querySelectorAll.call(t,e))},findOne(e,t=document.documentElement){return Element.prototype.querySelector.call(t,e)},children(e,t){return[].concat(...e.children).filter(e=>e.matches(t))},parents(e,t){let n=[],r=e.parentNode.closest(t);for(;r;)n.push(r),r=r.parentNode.closest(t);return n},prev(e,t){let n=e.previousElementSibling;for(;n;){if(n.matches(t))return[n];n=n.previousElementSibling}return[]},next(e,t){let n=e.nextElementSibling;for(;n;){if(n.matches(t))return[n];n=n.nextElementSibling}return[]},focusableChildren(t){let n=[`a`,`button`,`input`,`textarea`,`select`,`details`,`[tabindex]`,`[contenteditable="true"]`].map(e=>`${e}:not([tabindex^="-"])`).join(`,`);return this.find(n,t).filter(t=>!e.isDisabled(t)&&e.isVisible(t))},getSelectorFromElement(e){let r=t(e);return r&&n.findOne(r)?r:null},getElementFromSelector(e){let r=t(e);return r?n.findOne(r):null},getMultipleElementsFromSelector(e){let r=t(e);return r?n.find(r):[]}};return n}))}));e(((e,t,i)=>{var a;(function(i,c){typeof e==`object`&&t!==void 0?t.exports=c(o(),r(),s(),n()):typeof a==`function`&&a.amd?a([`./base-component`,`./dom/event-handler`,`./dom/selector-engine`,`./util/index`],c):(i=typeof globalThis<`u`?globalThis:i||self,i.Tab=c(i.BaseComponent,i.EventHandler,i.SelectorEngine,i.Index))})(i,(function(e,t,n,r){let i=`.bs.tab`,a=`hide${i}`,o=`hidden${i}`,s=`show${i}`,c=`shown${i}`,l=`click${i}`,u=`keydown${i}`,d=`load${i}`,f=`ArrowRight`,p=`ArrowDown`,m=`Home`,h=`active`,g=`fade`,_=`show`,v=`.dropdown-toggle`,y=`:not(${v})`,b=`.nav-link${y}, .list-group-item${y}, [role="tab"]${y}`,x=`[data-bs-toggle="tab"], [data-bs-toggle="pill"], [data-bs-toggle="list"]`,S=`${b}, ${x}`,C=`.${h}[data-bs-toggle="tab"], .${h}[data-bs-toggle="pill"], .${h}[data-bs-toggle="list"]`;class w extends e{constructor(e){super(e),this._parent=this._element.closest(`.list-group, .nav, [role="tablist"]`),this._parent&&(this._setInitialAttributes(this._parent,this._getChildren()),t.on(this._element,u,e=>this._keydown(e)))}static get NAME(){return`tab`}show(){let e=this._element;if(this._elemIsActive(e))return;let n=this._getActiveElem(),r=n?t.trigger(n,a,{relatedTarget:e}):null;t.trigger(e,s,{relatedTarget:n}).defaultPrevented||r&&r.defaultPrevented||(this._deactivate(n,e),this._activate(e,n))}_activate(e,r){e&&(e.classList.add(h),this._activate(n.getElementFromSelector(e)),this._queueCallback(()=>{e.getAttribute(`role`)===`tab`?(e.removeAttribute(`tabindex`),e.setAttribute(`aria-selected`,!0),this._toggleDropDown(e,!0),t.trigger(e,c,{relatedTarget:r})):e.classList.add(_)},e,e.classList.contains(g)))}_deactivate(e,r){e&&(e.classList.remove(h),e.blur(),this._deactivate(n.getElementFromSelector(e)),this._queueCallback(()=>{e.getAttribute(`role`)===`tab`?(e.setAttribute(`aria-selected`,!1),e.setAttribute(`tabindex`,`-1`),this._toggleDropDown(e,!1),t.trigger(e,o,{relatedTarget:r})):e.classList.remove(_)},e,e.classList.contains(g)))}_keydown(e){if(![`ArrowLeft`,f,`ArrowUp`,p,m,`End`].includes(e.key))return;e.stopPropagation(),e.preventDefault();let t=this._getChildren().filter(e=>!r.isDisabled(e)),n;if([m,`End`].includes(e.key))n=t[e.key===m?0:t.length-1];else{let i=[f,p].includes(e.key);n=r.getNextActiveElement(t,e.target,i,!0)}n&&(n.focus({preventScroll:!0}),w.getOrCreateInstance(n).show())}_getChildren(){return n.find(S,this._parent)}_getActiveElem(){return this._getChildren().find(e=>this._elemIsActive(e))||null}_setInitialAttributes(e,t){this._setAttributeIfNotExists(e,`role`,`tablist`);for(let e of t)this._setInitialAttributesOnChild(e)}_setInitialAttributesOnChild(e){e=this._getInnerElement(e);let t=this._elemIsActive(e),n=this._getOuterElement(e);e.setAttribute(`aria-selected`,t),n!==e&&this._setAttributeIfNotExists(n,`role`,`presentation`),t||e.setAttribute(`tabindex`,`-1`),this._setAttributeIfNotExists(e,`role`,`tab`),this._setInitialAttributesOnTargetPanel(e)}_setInitialAttributesOnTargetPanel(e){let t=n.getElementFromSelector(e);t&&(this._setAttributeIfNotExists(t,`role`,`tabpanel`),e.id&&this._setAttributeIfNotExists(t,`aria-labelledby`,`${e.id}`))}_toggleDropDown(e,t){let r=this._getOuterElement(e);if(!r.classList.contains(`dropdown`))return;let i=(e,i)=>{let a=n.findOne(e,r);a&&a.classList.toggle(i,t)};i(v,h),i(`.dropdown-menu`,_),r.setAttribute(`aria-expanded`,t)}_setAttributeIfNotExists(e,t,n){e.hasAttribute(t)||e.setAttribute(t,n)}_elemIsActive(e){return e.classList.contains(h)}_getInnerElement(e){return e.matches(S)?e:n.findOne(S,e)}_getOuterElement(e){return e.closest(`.nav-item, .list-group-item`)||e}static jQueryInterface(e){return this.each(function(){let t=w.getOrCreateInstance(this);if(typeof e==`string`){if(t[e]===void 0||e.startsWith(`_`)||e===`constructor`)throw TypeError(`No method named "${e}"`);t[e]()}})}}return t.on(document,l,x,function(e){[`A`,`AREA`].includes(this.tagName)&&e.preventDefault(),r.isDisabled(this)||w.getOrCreateInstance(this).show()}),t.on(window,d,()=>{for(let e of n.find(C))w.getOrCreateInstance(e)}),r.defineJQueryPlugin(w),w}))}))();var c={"&":`&amp;`,"<":`&lt;`,">":`&gt;`,'"':`&quot;`,"'":`&#39;`};function l(e){return String(e??``).replace(/[&<>"']/g,e=>c[e])}function u(){let e=crypto.getRandomValues(new Uint8Array(16));e[6]=e[6]&15|64,e[8]=e[8]&63|128;let t=Array.from(e,e=>e.toString(16).padStart(2,`0`)).join(``);return`${t.slice(0,8)}-${t.slice(8,12)}-${t.slice(12,16)}-${t.slice(16,20)}-${t.slice(20)}`}function d(e,t={}){return e.replace(/\{\{(\w+)\}\}/g,(e,n)=>n.endsWith(`Html`)?String(t[n]??``):l(t[n]))}var f=`<div class="container container-app">
  <nav class="navbar navbar-expand navbar-dark bg-dark mb-4 px-3">
    <a class="navbar-brand" href="#/lead">New</a>
    <a class="navbar-brand" href="#/about">About</a>
  </nav>
  {{contentHtml}}
</div>
`,p=e=>d(f,{contentHtml:e}),m=`<p>Please find the full size diagram using the <a href="/assets/images/analysis-component-diagram.png">following link</a></p>
<img src="/assets/images/analysis-component-diagram.png" width="600" height="398" class="img-fluid d-block mx-auto my-4" alt="Component diagram">
<ul class="nav nav-tabs" role="tablist">
  <li class="nav-item" role="presentation"><button class="nav-link active" data-bs-toggle="tab" data-bs-target="#about-general" type="button" role="tab">General</button></li>
  <li class="nav-item" role="presentation"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#about-packaging" type="button" role="tab">Packaging</button></li>
  <li class="nav-item" role="presentation"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#about-lead" type="button" role="tab">Analysis lead service</button></li>
  <li class="nav-item" role="presentation"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#about-report" type="button" role="tab">Analysis report service</button></li>
  <li class="nav-item" role="presentation"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#about-worker" type="button" role="tab">Analysis worker service</button></li>
  <li class="nav-item" role="presentation"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#about-gatekeeper" type="button" role="tab">Gatekeeper</button></li>
  <li class="nav-item" role="presentation"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#about-broker" type="button" role="tab">Message broker</button></li>
</ul>
<div class="tab-content">
  <div class="tab-pane fade show active pt-4" id="about-general" role="tabpanel">
    There are three main services in the solution:
    <ul>
      <li>analysis-lead - persists requests for analysis and triggers analysis by sending a message.</li>
      <li>analysis-report - dispatches the analysis generation message to different report types.
        For every report type it sends an independent message to trigger report generation. Persists generated reports.</li>
      <li>analysis-worker - listens for messages to generate reports of different kinds.</li>
    </ul>
    Every service is ready for horizontal scaling independently from other members.
    The storage - MongoDB - is also chosen with horizontal scaling in mind.
  </div>
  <div class="tab-pane fade pt-4" id="about-packaging" role="tabpanel">
    The solution comes with two packaging options:
    <ul>
      <li>everything is inside of a single jar:
        <ul>
          <li>embedded MongoDB</li>
          <li>all three services: analysis-lead, analysis-report, analysis-worker</li>
          <li>in-memory messaging binder (no broker, messages are delivered synchronously)</li>
          <li>static content of the site</li>
        </ul>
        No gatekeeper and no async messaging, it is a monolithic application for demonstration purposes.</li>
      <li>independent deployment units (docker images):
        <ul>
          <li>RabbitMQ message broker</li>
          <li>gatekeeper</li>
          <li>MongoDB</li>
          <li>analysis-web to serve static content</li>
          <li>analysis-lead, analysis-report and analysis-worker services</li>
        </ul>
        This demonstrates that the solution is ready for horizontal scaling.</li>
    </ul>
  </div>
  <div class="tab-pane fade pt-4" id="about-lead" role="tabpanel">
    <h5>Tech stack</h5>
    REST web service based on Spring Boot with:
    <ul><li>Spring Data - integration with MongoDB</li>{{scsHtml}}<li>Swagger (springdoc) - interface documentation</li></ul>
    <h5>Purpose</h5>
    Service processes analysis lead creation requests.<br>
    It is designed as an independent deployment unit because:
    <ul>
      <li>lead creation is a mission critical workflow in any solution so it must be isolated in order to reduce possible negative impact from other services.</li>
      <li>for the same reason it will most likely have a different scaling strategy from other services.</li>
    </ul>
    <h5>Interface documentation</h5>
    <a href="/swagger-ui.html?urls.primaryName=analysisLeadApi" target="_blank" rel="noopener">Link to interactive interface documentation (swagger)</a>
  </div>
  <div class="tab-pane fade pt-4" id="about-report" role="tabpanel">
    <h5>Tech stack</h5>
    REST web service based on Spring Boot with:
    <ul><li>Spring Data - integration with MongoDB</li>{{scsHtml}}<li>Swagger (springdoc) - interface documentation</li></ul>
    <h5>Purpose</h5>
    Service dispatches a single report generation message to several different messages - one per report type.<br>
    Service listens for generated reports and persists them into the database.
    <h5>Interface documentation</h5>
    <a href="/swagger-ui.html?urls.primaryName=analysisReportApi" target="_blank" rel="noopener">Link to interactive interface documentation (swagger)</a>
  </div>
  <div class="tab-pane fade pt-4" id="about-worker" role="tabpanel">
    <h5>Tech stack</h5>
    Service based on Spring Boot with:
    <ul>{{scsHtml}}</ul>
    <h5>Purpose</h5>
    Service generates analysis reports of different kinds and sends them back to the analysis report service as messages.
  </div>
  <div class="tab-pane fade pt-4" id="about-gatekeeper" role="tabpanel">
    <h5>Tech stack</h5>
    Spring Boot application with:
    <ul><li>Spring Cloud Gateway</li><li>aggregated Swagger UI of the lead and report services</li></ul>
    <h5>Purpose</h5>
    In a distributed system it is the entry point for all clients.<br>
    Authentication and routing rules can be defined on this level.
  </div>
  <div class="tab-pane fade pt-4" id="about-broker" role="tabpanel">
    <h5>Tech stack</h5>
    RabbitMQ (AMQP).
    <h5>Purpose</h5>
    In a distributed system it is the backbone of flexibility in terms of scaling.<br>
    Spring Cloud Stream abstracts the broker, so the RabbitMQ binder can be replaced with Kafka or another implementation,
    as the monolithic application demonstrates with the in-memory binder.
  </div>
</div>
`,h=`<li>Spring Cloud Stream - high-level interface for messaging which allows you to replace backends easily.
  The monolithic build uses the in-memory binder, independent deployment units use the RabbitMQ binder.</li>
`,g=e=>{e.innerHTML=p(d(m,{scsHtml:h}))},_=`/api/v1`;async function v(e,t){let n=await fetch(`${_}${e}`,{...t,headers:{"Content-Type":`application/json`,Accept:`application/json`,...t?.headers}});if(!n.ok)throw Error(`${n.status} ${n.statusText}`);return await n.json()}var y=(e,t)=>v(`/analysis-lead`,{method:`POST`,body:JSON.stringify({uuid:e,url:t})}),b=e=>v(`/basic-analysis-report/${encodeURIComponent(e)}`),x=e=>v(`/login-form-analysis-report/${encodeURIComponent(e)}`),S=`<form id="lead-form" class="col-md-6">
  <div class="input-group">
    <input id="site" type="url" required class="form-control" placeholder="Analyse url...">
    <button id="go" class="btn btn-outline-secondary" type="submit">Go</button>
  </div>
  <div id="lead-error" class="text-danger mt-2" role="alert"></div>
</form>
`;function C(e){e.innerHTML=p(S);let t=e.querySelector(`#lead-form`),n=e.querySelector(`#site`),r=e.querySelector(`#lead-error`);t.addEventListener(`submit`,async e=>{e.preventDefault(),r.textContent=``;try{let e=await y(u(),n.value.trim());location.hash=`#/report/${e.uuid}`}catch(e){r.textContent=`Failed to submit the url: ${e.message}`}})}var w=`Url: {{url}}<br>
Html page title: {{title}}<br>
Html version: {{htmlDocumentVersion}}<br>
Internal links: {{amountOfInternalLinks}}<br>
External links: {{amountOfExternalLinks}}<br><br>
Headings aggregation results:<br>{{headingsHtml}}
`,T=`error msg: {{errorMessage}}
`,E=`<div>h{{level}} - {{amount}}</div>
`,D=`Url: {{url}}<br>Does the page contain login form: {{hasLoginForm}}
`,O=`<ul class="nav nav-tabs" role="tablist">
  <li class="nav-item" role="presentation">
    <button class="nav-link active" data-bs-toggle="tab" data-bs-target="#report-basic" type="button" role="tab">Basic report</button>
  </li>
  <li class="nav-item" role="presentation">
    <button class="nav-link" data-bs-toggle="tab" data-bs-target="#report-login" type="button" role="tab">Login form report</button>
  </li>
</ul>
<div class="tab-content">
  <div class="tab-pane fade show active pt-4" id="report-basic" role="tabpanel">
    <div id="basic-report">Report is loading ...</div>
  </div>
  <div class="tab-pane fade pt-4" id="report-login" role="tabpanel">
    <div id="login-report">Report is loading ...</div>
  </div>
</div>
`,k=`<span class="text-danger">The report is not available.</span>
`,A=1e3,j=120;function M(e){if(!e.isSuccessful)return d(T,{...e});let t=(e.headingsInfo??[]).map(e=>d(E,{...e})).join(``);return d(w,{...e,headingsHtml:t})}function N(e){return d(e.isSuccessful?D:T,{...e})}function P(e,t,n,r){let i=async a=>{if(r())try{t.innerHTML=n(await e())}catch{if(a>=j){t.innerHTML=k;return}setTimeout(()=>void i(a+1),A)}};i(1)}function F(e,t){e.innerHTML=p(O);let n=()=>e.contains(document.getElementById(`basic-report`));P(()=>b(t),e.querySelector(`#basic-report`),M,n),P(()=>x(t),e.querySelector(`#login-report`),N,n)}var I=document.getElementById(`app`);function L(){let[,e,t]=location.hash.split(`/`);switch(e){case`about`:return g(I);case`report`:return t?F(I,decodeURIComponent(t)):C(I);default:return C(I)}}addEventListener(`hashchange`,L),L();