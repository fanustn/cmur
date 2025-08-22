import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CmPrvrRegDetailsComponent } from './cm-prvr-reg-details.component';

describe('CmPrvrRegDetailsComponent', () => {
  let component: CmPrvrRegDetailsComponent;
  let fixture: ComponentFixture<CmPrvrRegDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CmPrvrRegDetailsComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CmPrvrRegDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
