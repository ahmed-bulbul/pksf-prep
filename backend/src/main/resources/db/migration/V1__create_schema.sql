CREATE TABLE partner_organizations (
 id BIGSERIAL PRIMARY KEY,
 code VARCHAR(20) NOT NULL UNIQUE,
 name VARCHAR(150) NOT NULL,
 division VARCHAR(50) NOT NULL,
 active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE disbursement_reports (
 id BIGSERIAL PRIMARY KEY,
 partner_id BIGINT NOT NULL REFERENCES partner_organizations(id),
 fiscal_year VARCHAR(15) NOT NULL,
 sector VARCHAR(60) NOT NULL,
 beneficiaries_count INTEGER NOT NULL CHECK (beneficiaries_count > 0),
 amount_bdt NUMERIC(15,2) NOT NULL CHECK (amount_bdt > 0),
 status VARCHAR(20) NOT NULL DEFAULT 'DRAFT' CHECK (status IN ('DRAFT','SUBMITTED','APPROVED','REJECTED')),
 remarks TEXT,
 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
 updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_reports_partner ON disbursement_reports(partner_id);
CREATE INDEX idx_reports_status ON disbursement_reports(status);
CREATE INDEX idx_reports_fiscal_year ON disbursement_reports(fiscal_year);
