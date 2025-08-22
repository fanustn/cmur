import { Routes } from '@angular/router';
import { PageNotFound } from './page-not-found/page-not-found';
import { CmurHome } from './cmur-home/cmur-home';
import { TncompHome } from './tncomp/tncomp';

export const routes: Routes = [
	
//	{
//		path:'tncomp-home',
//		component:TncompHome,
//		children:[]
//	},
	{
		path:'',
		component:CmurHome
	},
	{
		path:'case-management', 
		loadChildren:()=> import('./case-management/case-management.routes')
		.then(m=>m.CaseManagementRoutes)
		
	},
	{
		path:'ur', loadChildren: ()=>import('./utilization-review/utilization-review.routes')
		.then(m=>m.UtilizationReviewRoutes)
	},
	{
		path:'login',
		component:TncompHome
	},
	
	{
		path:'pageNotFound',
		component:PageNotFound
	},
	{
		path:'**',
		redirectTo:'pageNotFound'
	}
];
