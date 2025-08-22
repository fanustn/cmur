import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmRegIndividualSearchComponent } from './cm-reg-individual-search.component';

describe('CmRegIndividualSearchComponent', () => {
  let component: CmRegIndividualSearchComponent;
  let fixture: ComponentFixture<CmRegIndividualSearchComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmRegIndividualSearchComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CmRegIndividualSearchComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
