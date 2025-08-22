import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { CmRegIndividualMainComponent } from '../cm-reg-individual-main/cm-reg-individual-main.component';
import { NgbNavModule } from '@ng-bootstrap/ng-bootstrap';
import { CmRegIndividualCertComponent } from '../cm-reg-individual-cert/cm-reg-individual-cert.component';
import { CmAnnotations } from '../../commonTabs/cm-annotations/cm-annotations';

@Component({
  selector: 'app-cm-reg-individual-tabs',
  standalone: true,
  imports: [CommonModule,NgbNavModule, CmRegIndividualMainComponent, CmRegIndividualCertComponent, CmAnnotations],
  templateUrl: './cm-reg-individual-tabs.component.html',
  styleUrl: './cm-reg-individual-tabs.component.css'
})
export class CmRegIndividualTabsComponent implements OnInit {
constructor(private router: Router) { }

  error = '';
  success = '';
  ngOnInit() {

  }
  
  searchCaseManagerRegistrationSearch(){
    this.router.navigate(['tncomp-home/case-management/cm-reg-individual-search']);
  }
}
