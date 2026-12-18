import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Partner } from '../../models';
import { ReportApiService } from '../../services/report-api.service';

@Component({
    selector: 'app-report-form',
    standalone: true,
    imports: [CommonModule, ReactiveFormsModule],
    templateUrl: './report-form.component.html'
})
export class ReportFormComponent {
    private readonly fb = inject(FormBuilder);
    private readonly api = inject(ReportApiService);
    @Input() open = false;
    @Input() partners: Partner[] = [];
    @Output() closed = new EventEmitter<void>();
    @Output() saved = new EventEmitter<void>();
    saving = false;
    error = '';
    readonly sectors = ['Agriculture', 'Microenterprise', 'Livestock', 'Fisheries', 'Livelihood'];
    readonly form = this.fb.group({
        partnerId: ['', Validators.required],
        fiscalYear: ['2025-2026', [Validators.required, Validators.maxLength(15)]],
        sector: ['', Validators.required],
        beneficiariesCount: [null as number | null, [Validators.required, Validators.min(1)]],
        amountBdt: [null as number | null, [Validators.required, Validators.min(0.01)]],
        remarks: ['']
    });

    invalid(name: string): boolean { const control = this.form.get(name); return !!control?.invalid && control.touched; }
    close(): void { this.closed.emit(); }

    create(): void {
        this.form.markAllAsTouched();
        if (this.form.invalid) return;
        this.saving = true;
        this.error = '';
        const value = this.form.getRawValue();
        this.api.createReport({
            partnerId: Number(value.partnerId), fiscalYear: value.fiscalYear!, sector: value.sector!,
            beneficiariesCount: Number(value.beneficiariesCount), amountBdt: Number(value.amountBdt), remarks: value.remarks || ''
        }).subscribe({
            next: () => { this.saving = false; this.form.reset({ fiscalYear: '2025-2026' }); this.saved.emit(); },
            error: response => { this.saving = false; this.error = response.error?.message || 'Could not create report.'; }
        });
    }
}
