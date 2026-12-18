import { CommonModule, CurrencyPipe } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Subject, debounceTime, distinctUntilChanged } from 'rxjs';
import { Report, Status } from '../../models';

export interface ReportFilters { division: string; status: string; search: string }
export interface WorkflowAction { report: Report; status: Status; remarks?: string }

@Component({
    selector: 'app-reports-table',
    standalone: true,
    imports: [CommonModule, CurrencyPipe],
    templateUrl: './reports-table.component.html'
})
export class ReportsTableComponent {
    @Input() reports: Report[] = [];
    @Input() loading = false;
    @Input() page = 0;
    @Input() size = 10;
    @Input() totalPages = 0;
    @Input() totalElements = 0;
    @Output() filtersChange = new EventEmitter<ReportFilters>();
    @Output() pageChange = new EventEmitter<number>();
    @Output() workflowAction = new EventEmitter<WorkflowAction>();

    readonly divisions = ['Dhaka', 'Rajshahi', 'Khulna', 'Chattogram', 'Sylhet', 'Barishal', 'Rangpur', 'Mymensingh'];
    readonly statuses: Status[] = ['DRAFT', 'SUBMITTED', 'APPROVED', 'REJECTED'];
    private readonly searchChanges = new Subject<string>();
    private filters: ReportFilters = { division: '', status: '', search: '' };

    constructor() {
        this.searchChanges.pipe(debounceTime(300), distinctUntilChanged()).subscribe(search => {
            this.filters = { ...this.filters, search };
            this.emitFilters();
        });
    }

    searchChanged(event: Event): void { this.searchChanges.next((event.target as HTMLInputElement).value); }
    divisionChanged(event: Event): void { this.filters = { ...this.filters, division: (event.target as HTMLSelectElement).value }; this.emitFilters(); }
    statusChanged(event: Event): void { this.filters = { ...this.filters, status: (event.target as HTMLSelectElement).value }; this.emitFilters(); }
    private emitFilters(): void { this.filtersChange.emit({ ...this.filters }); }

    reject(report: Report): void {
        const remarks = prompt('Please enter a reason for rejecting this report:');
        if (remarks === null) return;
        if (!remarks.trim()) { alert('Rejection remarks are required.'); return; }
        this.workflowAction.emit({ report, status: 'REJECTED', remarks: remarks.trim() });
    }
}
