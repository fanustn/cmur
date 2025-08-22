import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TncompHeader } from './tncomp-header';

describe('TncompHeader', () => {
  let component: TncompHeader;
  let fixture: ComponentFixture<TncompHeader>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TncompHeader]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TncompHeader);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
