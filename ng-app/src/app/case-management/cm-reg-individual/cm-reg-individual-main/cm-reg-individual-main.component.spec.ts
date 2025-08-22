import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmRegIndividualMainComponent } from './cm-reg-individual-main.component';

describe('CmRegIndividualMainComponent', () => {
  let component: CmRegIndividualMainComponent;
  let fixture: ComponentFixture<CmRegIndividualMainComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmRegIndividualMainComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CmRegIndividualMainComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
