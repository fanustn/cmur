import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmProviderDetails } from './cm-provider-details';

describe('CmProviderDetails', () => {
  let component: CmProviderDetails;
  let fixture: ComponentFixture<CmProviderDetails>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmProviderDetails]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmProviderDetails);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
