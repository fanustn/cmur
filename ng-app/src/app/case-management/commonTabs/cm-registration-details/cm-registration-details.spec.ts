import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmRegistrationDetails } from './cm-registration-details';

describe('CmRegistrationDetails', () => {
  let component: CmRegistrationDetails;
  let fixture: ComponentFixture<CmRegistrationDetails>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmRegistrationDetails]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmRegistrationDetails);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
