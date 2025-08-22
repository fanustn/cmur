import {Routes} from '@angular/router';
import { UtilizationReviewMain } from './utilization-review-main/utilization-review-main';

export const UtilizationReviewRoutes: Routes = [
	{
		path:'ur',
		component: UtilizationReviewMain,
		children:[
			{path:'', redirectTo:'ur-main', pathMatch:'full'},
			{path:'ur-main', component:UtilizationReviewMain},
			
		]
	 }]
