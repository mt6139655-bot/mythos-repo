
import { Component } from '@angular/core';

@Component({
  selector: 'app-contributor',
  templateUrl: './contributor.component.html',
  styleUrls: ['./contributor.component.css']
})
export class ContributorComponent {

  submission = {
    title: '',
    civilization: '',
    category: '',
    description: '',
    story: '',
    image: ''
  };

  civilizations = [
    'Egyptian',
    'Greek',
    'Norse',
    'Japanese',
    'Roman',
    'Other'
  ];

  categories = [
    'Deities',
    'Creation',
    'Afterlife',
    'Tragedy',
    'Magic',
    'Mystery',
    'Legends',
    'Other'
  ];

  submitStory() {
    if (
      !this.submission.title ||
      !this.submission.civilization ||
      !this.submission.category ||
      !this.submission.description ||
      !this.submission.story
    ) {
      alert('Please fill in all required fields.');
      return;
    }

    console.log('New Myth Submission:', this.submission);

    alert('Your story has been submitted successfully for review!');

    this.submission = {
      title: '',
      civilization: '',
      category: '',
      description: '',
      story: '',
      image: ''
    };
  }

}
