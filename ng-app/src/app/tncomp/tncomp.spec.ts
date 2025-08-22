import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Tncomp } from './tncomp';

describe('Tncomp', () => {
  let component: Tncomp;
  let fixture: ComponentFixture<Tncomp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Tncomp]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Tncomp);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
