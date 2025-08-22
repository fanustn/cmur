import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Router,RouterModule } from '@angular/router';
import { DataTablesModule } from 'angular-datatables';
import { CaseManagementService } from '../services/casemanagement.service';
import { FormsModule } from '@angular/forms';
import { NgbDatepickerModule, NgbDate } from '@ng-bootstrap/ng-bootstrap';


@Component({
  selector: 'app-cm-prvr-reg-details',
  standalone: true,
  imports: [CommonModule,RouterModule, FormsModule,NgbDatepickerModule, DataTablesModule,],
  templateUrl: './cm-prvr-reg-details.component.html',
  styleUrl: './cm-prvr-reg-details.component.css'
})
export class CmPrvrRegDetailsComponent {

	cmPrvrReg: any = {};
  error = '';
  success = '';
  stateMasterList: any[];

  constructor(private router: Router, private cmService: CaseManagementService) {
  
   this.stateMasterList = this.cmService.getStateMasterList();
    this.cmPrvrReg = this.cmService.getPrvrReg();
  }

  ngOnInit():void  {
   this.cmService.loadStateMasterList()
   		.subscribe( list => { 
   		this.stateMasterList = list;
   		console.log('states', list);
	
   });
  }

  searchCaseManagerRegistrationSearch() {
    this.router.navigate(['tncomp-home/case-management/case-manager-registration-search']);
  }

  onDate(d:NgbDate){this.cmPrvrReg.dateFormRecieved = new Date(Date.UTC(d.year, d.month -1, d.day));
	console.log('date select:', d);
	console.log('model after select:', this.cmPrvrReg.dateFormReceived);
	console.log('is Date:', this.cmPrvrReg.dateFormReceived instanceof Date);



  }
  	
  formSubmit() {

    this.cmPrvrReg.sigInd = this.cmPrvrReg.sigInd ? '1' : '0';
    if (this.cmPrvrReg.sigInd == '0') {
      this.error = "Please Sign before saving.";
      this.success = "";
    } else if (this.cmPrvrReg.dateFormRecieved && this.cmPrvrReg.dateFormRecieved > new Date()) {
      this.error = "Received Date cannot be greater than today's Date.";
      this.success = "";
      return;
    }

    if ((this.cmPrvrReg.zip1 == null || this.cmPrvrReg.zip1 == 0) && this.cmPrvrReg.zip2 != null && this.cmPrvrReg.zip2 > 0) {
      this.error = "Please enter zip1 before entering zip2";
      this.success = "";
      return;
    }
console.log('date value:', this.cmPrvrReg.dateFormReceived);
console.log('is date:', this.cmPrvrReg.dateFormReceived instanceof Date);
console.log('type of:',typeof this.cmPrvrReg.dateFormReceived);


    this.cmService.savePrvrReg(this.cmPrvrReg)
      .subscribe(data => {
        var resp = data as any;
        if (resp) {
          if (this.cmPrvrReg.registrationID) {
            this.success = "CM Provider Registration details are successfully Updated.";
          } else {
            this.success = "CM Provider Registration IS SUCCESSFULLY CREATED.";
          }
          this.cmPrvrReg = resp;
          this.cmPrvrReg.sigInd = this.cmPrvrReg.sigInd == '1' ? true : false;
          this.cmService.setPrvrReg(this.cmPrvrReg);
          this.error = "";
        } else {
          if (this.cmPrvrReg.registrationID) {
            this.error = "error while creating CM Provider Registration.";
          } else {
            this.error = "error while updating CM Provider Registration.";
          }
          this.success = "";
        }
      }, error => this.error = error);
  }

}
