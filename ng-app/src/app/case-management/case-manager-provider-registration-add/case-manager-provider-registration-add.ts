import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import {NgbNavModule} from'@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-case-manager-provider-registration-add',
  standalone: true,
  imports: [NgbNavModule, CommonModule],
  templateUrl: './case-manager-provider-registration-add.html',
  styleUrl: './case-manager-provider-registration-add.css'
})
export class CaseManagerProviderRegistrationAdd {
	user: any;
	error:string |null = null ;
  	success:string |null = null ;
	
	constructor(private router: Router){}
	
	searchCaseManagerRegistrationSearch() {
    this.router.navigate(['tncomp-home/case-management/case-manager-provider-registration-search']);
  }

  formSubmit() {

  }
	
}
