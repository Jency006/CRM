import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';
import { environment } from '../../../environments/environment';
import { LoginRequest, RegisterRequest, TokenResponse } from '../models/auth.models';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly router = inject(Router);
  private readonly accessKey = 'investorhub.accessToken';
  private readonly refreshKey = 'investorhub.refreshToken';

  login(request: LoginRequest): Observable<TokenResponse> {
    return this.http.post<TokenResponse>(`${environment.apiUrl}/api/auth/login`, request)
      .pipe(tap(response => this.storeTokens(response)));
  }

  register(request: RegisterRequest): Observable<TokenResponse> {
    return this.http.post<TokenResponse>(`${environment.apiUrl}/api/auth/register`, request)
      .pipe(tap(response => this.storeTokens(response)));
  }

  logout(): void {
    const refreshToken = this.getRefreshToken();
    if (refreshToken) {
      this.http.post(`${environment.apiUrl}/api/auth/logout`, { refreshToken }).subscribe({
        complete: () => this.clearAndNavigate()
      });
    } else {
      this.clearAndNavigate();
    }
  }

  isAuthenticated(): boolean {
    return !!this.getAccessToken();
  }

  getAccessToken(): string | null {
    return localStorage.getItem(this.accessKey);
  }

  getRefreshToken(): string | null {
    return localStorage.getItem(this.refreshKey);
  }

  private storeTokens(response: TokenResponse): void {
    localStorage.setItem(this.accessKey, response.accessToken);
    localStorage.setItem(this.refreshKey, response.refreshToken);
  }

  private clearAndNavigate(): void {
    localStorage.removeItem(this.accessKey);
    localStorage.removeItem(this.refreshKey);
    void this.router.navigate(['/login']);
  }
}
