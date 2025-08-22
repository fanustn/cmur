import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import {NgbNavModule} from '@ng-bootstrap/ng-bootstrap';
import { FormsModule } from '@angular/forms';
import {NgbDatepickerModule} from '@ng-bootstrap/ng-bootstrap'
import {DataTablesModule} from 'angular-datatables';
import {Subject} from 'rxjs';


@Component({
  selector: 'app-cm-annotations',
  standalone: true,
  imports: [CommonModule, NgbNavModule, FormsModule, NgbDatepickerModule, DataTablesModule],
  templateUrl: './cm-annotations.html',
  styleUrl: './cm-annotations.css'
})
export class CmAnnotations {


  // result: any;
  errorMsg: any;
  error:string |null = null ;
  success:string |null = null ;
  annotationList: any;
  // annotationText: string;
  
  // to be fixed 
  dtOptions: any = {};
  dtTrigger: Subject <any> = new Subject();
  
  annote: any = {
    createdBy: '',
    lastUpdatedByUserid: '',
  };
  formEntry: any= {
	dateCreated:'',
	lastUpdateDate:''
  };

  isAnnoteAdd: boolean = false;

  constructor() { }

  ngOnInit() {

  }

  addNewAnnotation() {
    this.isAnnoteAdd = true;
  }

  saveOrUpdate(ann: any) {
  }

  reset(ann: any) {

  }
  downloadAnnSummaryCSV() {
  }
  downloadAnnSummaryPdf() {
  }

}
