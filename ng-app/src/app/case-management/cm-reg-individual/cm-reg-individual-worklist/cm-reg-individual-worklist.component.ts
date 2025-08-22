import { Component, OnInit } from '@angular/core';
import {Router} from '@angular/router';
import { CaseManagementService } from '../../services/casemanagement.service'
import { Subject } from 'rxjs';
import { DataTablesModule } from 'angular-datatables';
import {  CommonModule, DatePipe, NgForOf, NgIf } from '@angular/common';

@Component({
  selector: 'app-cm-reg-individual-worklist',
  standalone: true,
  imports: [DataTablesModule, DatePipe, CommonModule],
  templateUrl: './cm-reg-individual-worklist.component.html',
  styleUrl: './cm-reg-individual-worklist.component.css'
})
export class CmRegIndividualWorklistComponent implements OnInit {

  user: any;
  cmRegIndvList: any[] = [];

  error = '';
  success = '';

  dtOptions: DataTables.Settings = {};
  dtTrigger: Subject<any> = new Subject();

  constructor(private router: Router, private caseManagementService: CaseManagementService) { }

  ngOnInit() {
    this.dtOptions = {
      pagingType: 'full_numbers',
      pageLength: 10
    };

    this.caseManagementService.getCMRegistrationSearchEntity({})
      .subscribe(response => {
        this.cmRegIndvList = response as any;
        console.log('sample rows', Object.keys(this.cmRegIndvList?.[0] || {}));
        this.dtTrigger.next({});
        if (this.cmRegIndvList.length > 0) {
          this.success = " Worklist Link Is Successfully Retrieved.";
          this.error = "";

        } else {
          this.error = "THERE ARE NO RESULTS TO DISPLAY FOR THE ENTERED SEARCH.";
          this.success = "";
        }

      }, error => {
        this.error = error;
        this.error = "THERE ARE NO RESULTS TO DISPLAY FOR THE ENTERED SEARCH.";
      });

  }
  searchCaseManagerRegistrationWorklist() {
    this.router.navigate(['case-management/cm-reg-individual-search']);
  }
  addCaseManagementRegistrationWorklist() {
    //Empty
    this.router.navigate(['case-management/cm-reg-individual-details']);
  }
  openCaseManagementRegistrationDetails(index:number) {
    //Indexed
    this.router.navigate(['case-management/case-management/cm-reg-individual-details']);
  }
}
