import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmCertificationStatus } from './cm-certification-status';

describe('CmCertificationStatus', () => {
  let component: CmCertificationStatus;
  let fixture: ComponentFixture<CmCertificationStatus>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmCertificationStatus]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmCertificationStatus);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
