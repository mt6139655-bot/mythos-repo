import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ContributorSubmissionsComponent } from './contributor-submissions.component';

describe('ContributorSubmissionsComponent', () => {
  let component: ContributorSubmissionsComponent;
  let fixture: ComponentFixture<ContributorSubmissionsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ContributorSubmissionsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ContributorSubmissionsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
