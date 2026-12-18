import { Component, OnInit } from '@angular/core';
import { UserService } from '../../core/services/user.service';
import type { UserResponse } from '../../core/services/user.service';

@Component({
  selector: 'app-admin',
  templateUrl: './admin.component.html',
  styleUrls: ['./admin.component.css']
})
export class AdminComponent implements OnInit {

  activeTab = 'submissions';

  users: UserResponse[] = [];
  isLoadingUsers = false;
  userError = '';
  userSuccess = '';

  stats = [
    { label: 'Total Myths', value: 24 },
    { label: 'Pending Reviews', value: 5 },
    { label: 'Approved Stories', value: 19 }
  ];

  submissions = [
    {
      id: 1,
      title: 'The Phoenix Rebirth',
      civilization: 'Greek',
      category: 'Legends',
      contributor: 'Alex Morgan',
      status: 'Pending'
    },
    {
      id: 2,
      title: 'The Secret of Ra',
      civilization: 'Egyptian',
      category: 'Deities',
      contributor: 'Sarah Ahmed',
      status: 'Pending'
    },
    {
      id: 3,
      title: 'The Sword of Odin',
      civilization: 'Norse',
      category: 'Mythology',
      contributor: 'John Smith',
      status: 'Pending'
    }
  ];

  constructor(private userService: UserService) { }

  ngOnInit(): void {
    this.loadUsers();
  }

  selectTab(tab: string): void {
    this.activeTab = tab;

    if (tab === 'users') {
      this.loadUsers();
    }
  }

  loadUsers(): void {
    this.isLoadingUsers = true;
    this.userError = '';

    this.userService.getAllUsers().subscribe({
      next: (users) => {
        this.users = users;
        this.isLoadingUsers = false;
      },
      error: (error) => {
        this.isLoadingUsers = false;
        this.userError =
          error.error?.message || 'Failed to load users.';
      }
    });
  }

  changeRole(user: UserResponse, newRole: string): void {
    if (user.role === newRole) {
      return;
    }

    this.userError = '';
    this.userSuccess = '';

    this.userService.updateUserRole(user.id, newRole).subscribe({
      next: (updatedUser) => {
        user.role = updatedUser.role;
        this.userSuccess = 'User role updated successfully!';
      },
      error: (error) => {
        this.userError =
          error.error?.message || 'Failed to update user role.';
      }
    });
  }

  approveSubmission(id: number): void {
    const submission = this.submissions.find(
      item => item.id === id
    );

    if (submission) {
      submission.status = 'Approved';
    }
  }

  rejectSubmission(id: number): void {
    this.submissions = this.submissions.filter(
      item => item.id !== id
    );
  }
}

