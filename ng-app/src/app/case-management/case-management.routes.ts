import {Routes} from '@angular/router';
import { CaseManagementMain } from './case-management-main/case-management-main';
import { CaseManagerProviderRegistrationSearch } from './case-manager-provider-registration-search/case-manager-provider-registration-search';
import { CaseManagerProviderRegistrationAdd } from './case-manager-provider-registration-add/case-manager-provider-registration-add';
import { CmAnnotations } from './commonTabs/cm-annotations/cm-annotations';
import { CmAttachments } from './commonTabs/cm-attachments/cm-attachments';
import { CmCertificationStatus } from './commonTabs/cm-certification-status/cm-certification-status';
import { CmEventSummary } from './commonTabs/cm-event-summary/cm-event-summary';
import { CmNotifications } from './commonTabs/cm-notifications/cm-notifications';
import { CmProviderDetails } from './commonTabs/cm-provider-details/cm-provider-details';
import { CmRegistrationDetails } from './commonTabs/cm-registration-details/cm-registration-details';
import { CaseManagerProviderRegistrationListComponent } from './case-manager-provider-registration-list/case-manager-provider-registration-list.component';
import { CmPrvrRegDetailsComponent } from './cm-prvr-reg-details/cm-prvr-reg-details.component';
import { CmRegIndividualSearchComponent } from './cm-reg-individual/cm-reg-individual-search/cm-reg-individual-search.component';
import { CmRegIndividualWorklistComponent } from './cm-reg-individual/cm-reg-individual-worklist/cm-reg-individual-worklist.component';
import { CmRegIndividualTabsComponent } from './cm-reg-individual/cm-reg-individual-tabs/cm-reg-individual-tabs.component';
import { CmRegIndividualCertComponent } from './cm-reg-individual/cm-reg-individual-cert/cm-reg-individual-cert.component';


export const CaseManagementRoutes: Routes =[
	{
		path: '',
		component:CaseManagementMain,
		children:[
			{path:'', redirectTo:'record', pathMatch:'full'},
			{path:'case-manager-provider-registration-search', component:CaseManagerProviderRegistrationSearch},
			{path:'cm-prvr-reg-details', component:CmPrvrRegDetailsComponent},
			{path:'case-manager-provider-registration-list', component:CaseManagerProviderRegistrationListComponent},
			//these files are just import here to avoid run time warnings
			{path:'CmAnnotations', component:CmAnnotations},
			{path:'CmAttachments', component:CmAttachments},
			{path:'CmCertificationStatus', component:CmCertificationStatus},
			{path:'CmEventSummary', component:CmEventSummary},
			{path:'CmNotifications', component:CmNotifications},
			{path:'CmProviderDetails', component:CmProviderDetails},
			{path:'CmRegistrationDetails', component:CmRegistrationDetails},
			// until here needs to be checked and configured 
			{path: 'cm-reg-individual-search', component: CmRegIndividualSearchComponent},
			{path: 'cm-reg-individual-worklist', component: CmRegIndividualWorklistComponent},
			{path: 'cm-reg-individual-details', component: CmRegIndividualTabsComponent},
			{path: 'cm-reg-individual-cert', component: CmRegIndividualCertComponent},



//			{path:'', redirectTo:'record', pathMatch:'full'},

		]
	
}]
