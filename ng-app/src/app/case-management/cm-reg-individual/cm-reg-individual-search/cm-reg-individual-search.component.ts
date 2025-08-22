import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule, Router } from '@angular/router';


@Component({
  selector: 'app-cm-reg-individual-search',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './cm-reg-individual-search.component.html',
  styleUrl: './cm-reg-individual-search.component.css'
})
export class CmRegIndividualSearchComponent implements OnInit {

  indivReg: any;
  error:string |null = null ;
  success:string |null = null ;

  constructor(private router: Router) { }

  ngOnInit() {

  }
  
  addCaseManagementRegistrationWorklist() {
    this.router.navigate(['case-management/cm-reg-individual-details']);
  }

  searchCaseManagerRegistrationSearch() {
    this.router.navigate(['case-management/cm-reg-individual-worklist']);
  }

}
