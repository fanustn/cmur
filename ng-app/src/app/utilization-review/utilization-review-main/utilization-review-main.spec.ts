import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UtilizationReviewMain } from './utilization-review-main';

describe('UtilizationReviewMain', () => {
  let component: UtilizationReviewMain;
  let fixture: ComponentFixture<UtilizationReviewMain>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UtilizationReviewMain]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UtilizationReviewMain);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
