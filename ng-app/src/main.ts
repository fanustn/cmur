import '@angular/localize/init';
import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import {routes} from './app/app.routes';

import * as $ from 'jquery';
(window as any).$ = $;
(window as any).jquery = $;

import 'datatables.net';
import 'datatables.net-bs5';

//import 'bootstrap/dist/css/bootstrap.min.css';
//import 'datatables.net-bs5/css/datatables.bootstrap5.css';

bootstrapApplication(App, {providers:[
	provideHttpClient(),
	provideRouter(routes)
]})
  .catch((err) => console.error(err));

 /*
 original code
  bootstrapApplication(App, appConfig)
  .catch((err) => console.error(err));*/