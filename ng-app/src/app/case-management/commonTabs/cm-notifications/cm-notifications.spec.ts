import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmNotifications } from './cm-notifications';

describe('CmNotifications', () => {
  let component: CmNotifications;
  let fixture: ComponentFixture<CmNotifications>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmNotifications]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmNotifications);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
