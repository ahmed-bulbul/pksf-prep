export type Status='DRAFT'|'SUBMITTED'|'APPROVED'|'REJECTED';
export interface Partner{id:number;code:string;name:string;division:string}
export interface Report{id:number;partnerId:number;partnerCode:string;partnerName:string;division:string;fiscalYear:string;sector:string;beneficiariesCount:number;amountBdt:number;status:Status;remarks:string|null;createdAt:string}
export interface Summary{division:string;totalAmountBdt:number;totalBeneficiariesCount:number}
export interface Page<T>{content:T[];number:number;size:number;totalElements:number;totalPages:number}
