import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmRegIndividualWorklistComponent } from './cm-reg-individual-worklist.component';

describe('CmRegIndividualWorklistComponent', () => {
  let component: CmRegIndividualWorklistComponent;
  let fixture: ComponentFixture<CmRegIndividualWorklistComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmRegIndividualWorklistComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CmRegIndividualWorklistComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
