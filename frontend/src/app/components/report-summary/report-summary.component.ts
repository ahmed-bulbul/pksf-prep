import { CommonModule, CurrencyPipe } from '@angular/common';
import { Component, Input } from '@angular/core';
import { Summary } from '../../models';

@Component({
    selector: 'app-report-summary',
    standalone: true,
    imports: [CommonModule, CurrencyPipe],
    templateUrl: './report-summary.component.html'
})
export class ReportSummaryComponent {
    @Input() summaries: Summary[] = [];
    readonly icons = ['↗', '⌁', '◈', '⌂'];

    get totalBeneficiaries(): number {
        return this.summaries.reduce((sum, item) => sum + item.totalBeneficiariesCount, 0);
    }

    progress(amount: number): number {
        const max = Math.max(...this.summaries.map(item => item.totalAmountBdt), 1);
        return Math.max(8, amount / max * 100);
    }
}
