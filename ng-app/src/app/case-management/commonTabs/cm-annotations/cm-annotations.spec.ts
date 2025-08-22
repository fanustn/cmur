import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmAnnotations } from './cm-annotations';

describe('CmAnnotations', () => {
  let component: CmAnnotations;
  let fixture: ComponentFixture<CmAnnotations>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmAnnotations]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmAnnotations);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
