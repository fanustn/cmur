import { Component } from '@angular/core';
import {Router, RouterModule} from '@angular/router';
import {Subject} from 'rxjs';
import {DataTablesModule} from 'angular-datatables';
import { CaseManagementService } from '../services/casemanagement.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-case-manager-provider-registration-list',
  standalone: true,
  imports: [CommonModule,RouterModule, DataTablesModule],
  templateUrl: './case-manager-provider-registration-list.component.html',
  styleUrl: './case-manager-provider-registration-list.component.css'
})
export class CaseManagerProviderRegistrationListComponent {


  user: any;
  prvrRegList: any[] = [];
  statusList = ["Active", "Inactive", "Revoked", "Pending"];
  error = '';
  success = '';

  dtOptions: DataTables.Settings = {};
  dtTrigger: Subject<any> = new Subject<any>();

  constructor(private router: Router, private cmService: CaseManagementService) { }

  ngOnInit() {
    this.dtOptions = {
      pagingType: 'full_numbers',
      pageLength: 10
    };

    this.cmService.fetchPrvrReg(this.cmService.getSearchPrvrReg())
      .subscribe(response => {
        this.prvrRegList = response as any;
        this.dtTrigger.next(undefined);
        if (this.prvrRegList.length > 0) {
          this.success = "CM Provider Registration List Is Successfully Retrieved.";
          this.error = "";
          
          
           for (var st = 0; st < this.prvrRegList.length; st++) {
              this.prvrRegList[st].registerSTA = this.statusList[this.prvrRegList[st].registerSTA];
          }

        } else {
          this.error = "THERE ARE NO RESULTS TO DISPLAY FOR THE ENTERED SEARCH.";
          this.success = "";
        }

      }, error => {
        this.error = "THERE ARE NO RESULTS TO DISPLAY FOR THE ENTERED SEARCH.";
      });

  }
  
  onSearch() {
    this.router.navigate(['cmur-home/case-management/case-manager-provider-registration-search']);
  }
  onAdd() {
    this.cmService.setPrvrReg(this.cmService.newPrvrReg());
    this.router.navigate(['/case-management/cm-prvr-reg-details']);
  }
  onViewItem(cmPrvReg: any) {
    this.cmService.setPrvrReg(cmPrvReg);
    this.router.navigate(['case-management/cm-prvr-reg-details']);
  }

}
