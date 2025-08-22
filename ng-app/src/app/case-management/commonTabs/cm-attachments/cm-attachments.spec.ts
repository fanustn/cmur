import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmAttachments } from './cm-attachments';

describe('CmAttachments', () => {
  let component: CmAttachments;
  let fixture: ComponentFixture<CmAttachments>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmAttachments]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmAttachments);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
