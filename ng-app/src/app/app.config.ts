import { ApplicationConfig, importProvidersFrom, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { APP_BASE_HREF } from '@angular/common';
import { UsMmDdYyyyFormatter } from './shared/us-mmddyyyy-formatter';
import { routes } from './app.routes';
import { NgbDateAdapter, NgbDateNativeUTCAdapter, NgbDateParserFormatter, NgbModule } from '@ng-bootstrap/ng-bootstrap';

export const appConfig: ApplicationConfig = {
  providers: [
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),
    {provide:APP_BASE_HREF, useValue:'/TNComp'},
    
    importProvidersFrom(NgbModule),
    {provide: NgbDateAdapter, useClass:NgbDateNativeUTCAdapter},
    {provide: NgbDateParserFormatter, useClass:UsMmDdYyyyFormatter}
  ]
};
