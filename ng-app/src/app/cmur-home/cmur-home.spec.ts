import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmurHome } from './cmur-home';

describe('CmurHome', () => {
  let component: CmurHome;
  let fixture: ComponentFixture<CmurHome>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmurHome]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CmurHome);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
