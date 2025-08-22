import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmEventSummary } from './cm-event-summary';

describe('CmEventSummary', () => {
  let component: CmEventSummary;
  let fixture: ComponentFixture<CmEventSummary>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmEventSummary]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmEventSummary);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
