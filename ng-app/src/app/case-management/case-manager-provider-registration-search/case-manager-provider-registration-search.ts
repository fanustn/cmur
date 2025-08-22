import { Component } from '@angular/core';
import { RouterModule, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { SharedService } from '../../service/shared.service';
import { CaseManagementService } from '../services/casemanagement.service';

@Component({
  selector: 'app-case-manager-provider-registration-search',
  standalone: true,
  imports: [FormsModule, CommonModule, HttpClientModule],
  templateUrl: './case-manager-provider-registration-search.html',
  styleUrl: './case-manager-provider-registration-search.css'
})
export class CaseManagerProviderRegistrationSearch {

	
  stateMasterList : any;
  cmPrvrReg: any;
  error:string |null = null ;
  success:string |null = null ;

   constructor(private router: Router,
    private cmService: CaseManagementService, private sharedService: SharedService) {}

  ngOnInit() {
    
    this.stateMasterList = this.cmService.getStateMasterList();
    this.cmPrvrReg =  this.cmService.newPrvrReg();
    if(!this.stateMasterList){
      this.sharedService.stateMasterList().subscribe(
        (result: any) => {
          this.cmService.setStateMasterList(result as any);
          this.stateMasterList = this.cmService.getStateMasterList();
        }
      );
    }
   
  }
  
  clear(){
    this.cmPrvrReg =  this.cmService.newPrvrReg();
  }
  
  addCaseManagementProviderRegistrationWorklist() {
    this.cmService.setPrvrReg(this.cmService.newPrvrReg());
    this.router.navigate(['case-management/cm-prvr-reg-details']);
  }

  searchCaseManagerProviderRegistrationSearch() {
    this.cmService.setSearchPrvrReg(this.cmPrvrReg);
    this.router.navigate(['/case-management/case-manager-provider-registration-list']);
  }
}
