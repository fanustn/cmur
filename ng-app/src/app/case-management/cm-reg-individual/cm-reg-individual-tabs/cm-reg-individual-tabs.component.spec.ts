import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmRegIndividualTabsComponent } from './cm-reg-individual-tabs.component';

describe('CmRegIndividualTabsComponent', () => {
  let component: CmRegIndividualTabsComponent;
  let fixture: ComponentFixture<CmRegIndividualTabsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmRegIndividualTabsComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CmRegIndividualTabsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
