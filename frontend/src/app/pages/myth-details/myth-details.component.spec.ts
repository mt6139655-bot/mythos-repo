import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MythDetailsComponent } from './myth-details.component';

describe('MythDetailsComponent', () => {
  let component: MythDetailsComponent;
  let fixture: ComponentFixture<MythDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ MythDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MythDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
