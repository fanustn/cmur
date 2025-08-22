import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TncompFooter } from './tncomp-footer';

describe('TncompFooter', () => {
  let component: TncompFooter;
  let fixture: ComponentFixture<TncompFooter>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TncompFooter]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TncompFooter);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
