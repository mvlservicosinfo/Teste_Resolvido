import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface ShortUrlResponse {
  code: string;
  shortUrl: string;
  originalUrl: string;
}

@Injectable()
export class ShortUrlService {
  private readonly apiUrl = 'http://localhost:8080/api/short-urls';

  constructor(private readonly http: HttpClient) {}

  create(originalUrl: string): Observable<ShortUrlResponse> {
    return this.http.post<ShortUrlResponse>(this.apiUrl, { originalUrl });
  }
}
