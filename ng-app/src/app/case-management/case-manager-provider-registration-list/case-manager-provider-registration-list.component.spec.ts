import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CaseManagerProviderRegistrationListComponent } from './case-manager-provider-registration-list.component';

describe('CaseManagerProviderRegistrationListComponent', () => {
  let component: CaseManagerProviderRegistrationListComponent;
  let fixture: ComponentFixture<CaseManagerProviderRegistrationListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseManagerProviderRegistrationListComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CaseManagerProviderRegistrationListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
