import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

export interface UserResponse {
  id: number;
  name: string;
  email: string;
  role: 'READER' | 'CONTRIBUTOR' | 'ADMIN';
}

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private apiUrl = 'http://localhost:8080/api/users';

  constructor(
    private http: HttpClient,
    private authService: AuthService
  ) { }

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();

    return new HttpHeaders({
      Authorization: `Bearer ${token}`
    });
  }

  getAllUsers(): Observable<UserResponse[]> {
    return this.http.get<UserResponse[]>(
      this.apiUrl,
      { headers: this.getHeaders() }
    );
  }

  updateUserRole(
    id: number,
    role: string
  ): Observable<UserResponse> {

    return this.http.put<UserResponse>(
      `${this.apiUrl}/${id}/role`,
      { role },
      { headers: this.getHeaders() }
    );
  }
}