import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Page, Partner, Report, Status, Summary } from '../models';

export interface ReportQuery {
    page: number;
    size: number;
    sort: string;
    division?: string;
    status?: string;
    search?: string;
}

export interface CreateReportRequest {
    partnerId: number;
    fiscalYear: string;
    sector: string;
    beneficiariesCount: number;
    amountBdt: number;
    remarks?: string;
}

@Injectable({ providedIn: 'root' })
export class ReportApiService {
    private readonly http = inject(HttpClient);
    private readonly baseUrl = 'http://localhost:8080/api';

    getPartners(): Observable<Partner[]> {
        return this.http.get<Partner[]>(`${this.baseUrl}/partners`);
    }

    getSummary(): Observable<Summary[]> {
        return this.http.get<Summary[]>(`${this.baseUrl}/reports/summary`);
    }

    getReports(query: ReportQuery): Observable<Page<Report>> {
        let params = new HttpParams()
            .set('page', query.page)
            .set('size', query.size)
            .set('sort', query.sort);
        for (const key of ['division', 'status', 'search'] as const) {
            const value = query[key];
            if (value) params = params.set(key, value);
        }
        return this.http.get<Page<Report>>(`${this.baseUrl}/reports`, { params });
    }

    createReport(request: CreateReportRequest): Observable<Report> {
        return this.http.post<Report>(`${this.baseUrl}/reports`, request);
    }

    transition(id: number, status: Status, remarks?: string): Observable<Report> {
        return this.http.patch<Report>(`${this.baseUrl}/reports/${id}/status`, { status, remarks });
    }
}
