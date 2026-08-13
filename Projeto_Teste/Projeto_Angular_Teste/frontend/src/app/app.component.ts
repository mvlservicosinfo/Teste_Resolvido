import { Component } from '@angular/core';
import { ShortUrlService, ShortUrlResponse } from './short-url.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html'
})
export class AppComponent {
  originalUrl = '';
  result?: ShortUrlResponse;
  error = '';
  loading = false;
  copied = false;
  history: ShortUrlResponse[] = [];

  constructor(private readonly service: ShortUrlService) {}

  shorten(): void {
    if (!this.originalUrl.trim()) {
      this.error = 'Informe uma URL.';
      return;
    }

    this.error = '';
    this.result = undefined;
    this.copied = false;
    this.loading = true;

    this.service.create(this.originalUrl).subscribe({
      next: response => {
        this.result = response;
        this.history.unshift(response);
        this.originalUrl = '';
        this.loading = false;
      },
      error: () => {
        this.error = 'Não foi possível encurtar a URL. Verifique se ela começa com http:// ou https:// e se a API está no ar.';
        this.loading = false;
      }
    });
  }

  copyToClipboard(url: string): void {
    navigator.clipboard.writeText(url).then(() => {
      this.copied = true;
      setTimeout(() => this.copied = false, 2000);
    });
  }
}
