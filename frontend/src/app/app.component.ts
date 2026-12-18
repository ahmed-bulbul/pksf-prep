
import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Partner } from './models';
import { ReportSummaryComponent } from './components/report-summary/report-summary.component';
import { ReportsTableComponent } from './components/reports-table/reports-table.component';
import { ReportFormComponent } from './components/report-form/report-form.component';
import { ReportApiService } from './services/report-api.service';
import { Report, Status, Summary } from './models';

@Component({
    selector: 'app-root',
    standalone: true,
    imports: [
        CommonModule,
        ReportSummaryComponent,
        ReportsTableComponent,
        ReportFormComponent
    ],
    templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
    private api = inject(ReportApiService);
    reports: Report[] = [];
    summaries: Summary[] = [];
    partners: Partner[] = [];

    loading = false;
    formOpen = false;

    message = '';

    page = 0;
    size = 10;

    totalPages = 0;
    totalElements = 0;

    division = '';
    status = '';
    private searchValue = '';

    ngOnInit(): void {
        this.loadSummary();
        this.loadPartners();
        this.loadReports();

    }

    loadSummary(): void {
        this.api.getSummary()
            .subscribe({
                next: response => {
                    this.summaries = response;
                },
                error: () => {
                    this.summaries = [];
                }
            });
    }

    loadPartners(): void {
        this.api.getPartners()
            .subscribe({
                next: response => {
                    this.partners = response;
                }
            });
    }

    loadReports(): void {
        this.loading = true;

        this.api.getReports({page:this.page,size:this.size,sort:'createdAt,desc',division:this.division,status:this.status,search:this.searchValue})
            .subscribe({
                next: response => {
                    this.reports = response.content;
                    this.totalPages = response.totalPages;
                    this.totalElements = response.totalElements;
                    this.loading = false;
                },
                error: () => {
                    this.reports = [];
                    this.loading = false;

                    this.notify(
                        'Could not load reports. Check the API connection.'
                    );
                }
            });
    }

    applyFilters(filters: {division:string;status:string;search:string}): void {
        this.division = filters.division;
        this.status = filters.status;
        this.searchValue = filters.search;
        this.page = 0;
        this.loadReports();
    }

    changePage(page: number): void {
        this.page = page;
        this.loadReports();
    }
    handleWorkflow(action: {report: Report; status: Status; remarks?: string}): void {
        this.api.transition(action.report.id, action.status, action.remarks).subscribe({
            next: () => {
                this.refresh();
                this.notify(`Report ${action.status.toLowerCase()}.`);
            },
            error: e => this.notify(e.error?.message || 'Could not update report.')
        });
    }

    handleSaved(): void {
        this.formOpen = false;
        this.refresh();
        this.notify('Draft report created.');
    }

    refresh(): void {
        this.loadReports();
        this.loadSummary();
    }

    notify(message: string): void {
        this.message = message;
        setTimeout(() => this.message = '', 3000);
    }
}
