import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmRegIndividualCertComponent } from './cm-reg-individual-cert.component';

describe('CmRegIndividualCertComponent', () => {
  let component: CmRegIndividualCertComponent;
  let fixture: ComponentFixture<CmRegIndividualCertComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmRegIndividualCertComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CmRegIndividualCertComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
