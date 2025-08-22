import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CaseManagerProviderRegistrationSearch } from './case-manager-provider-registration-search';

describe('CaseManagerProviderRegistrationSearch', () => {
  let component: CaseManagerProviderRegistrationSearch;
  let fixture: ComponentFixture<CaseManagerProviderRegistrationSearch>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseManagerProviderRegistrationSearch]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CaseManagerProviderRegistrationSearch);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
