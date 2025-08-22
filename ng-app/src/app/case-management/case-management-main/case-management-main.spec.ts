import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CaseManagementMain } from './case-management-main';

describe('CaseManagementMain', () => {
  let component: CaseManagementMain;
  let fixture: ComponentFixture<CaseManagementMain>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseManagementMain]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CaseManagementMain);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
