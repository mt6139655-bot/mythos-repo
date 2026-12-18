
import { Component } from '@angular/core';

@Component({
  selector: 'app-contributor-submissions',
  templateUrl: './contributor-submissions.component.html',
  styleUrls: ['./contributor-submissions.component.css']
})
export class ContributorSubmissionsComponent {

  submissions = [
    {
      id: 1,
      title: 'The Phoenix Rebirth',
      civilization: 'Greek',
      category: 'Legends',
      date: 'December 15, 2026',
      status: 'Pending'
    },
    {
      id: 2,
      title: 'The Secret of Ra',
      civilization: 'Egyptian',
      category: 'Deities',
      date: 'December 10, 2026',
      status: 'Approved'
    },
    {
      id: 3,
      title: 'The Lost Kingdom',
      civilization: 'Norse',
      category: 'Mystery',
      date: 'December 5, 2026',
      status: 'Rejected'
    }
  ];

}

