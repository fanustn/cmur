import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CaseManagerProviderRegistrationAdd } from './case-manager-provider-registration-add';

describe('CaseManagerProviderRegistrationAdd', () => {
  let component: CaseManagerProviderRegistrationAdd;
  let fixture: ComponentFixture<CaseManagerProviderRegistrationAdd>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseManagerProviderRegistrationAdd]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CaseManagerProviderRegistrationAdd);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
