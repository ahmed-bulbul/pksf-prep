INSERT INTO partner_organizations(code,name,division) VALUES
('PO-101','Rural Advancement Foundation','Dhaka'),('PO-102','Northern Agriculture Society','Rajshahi'),
('PO-103','Coastal Livelihood Network','Khulna'),('PO-104','Chattogram Community Trust','Chattogram'),
('PO-105','Sylhet Development Forum','Sylhet'),('PO-106','Barishal Women Initiative','Barishal');

INSERT INTO disbursement_reports(partner_id,fiscal_year,sector,beneficiaries_count,amount_bdt,status,remarks) VALUES
(1,'2025-2026','Agriculture',120,2500000,'APPROVED',''),(2,'2025-2026','Livestock',85,1750000,'APPROVED',''),
(3,'2025-2026','Fisheries',110,2200000,'APPROVED',''),(4,'2025-2026','Microenterprise',95,3000000,'APPROVED',''),
(5,'2025-2026','Agriculture',70,1250000,'APPROVED',''),(6,'2025-2026','Livelihood',60,900000,'APPROVED',''),
(1,'2025-2026','Livestock',45,800000,'SUBMITTED',''),(2,'2025-2026','Agriculture',130,2800000,'SUBMITTED',''),
(3,'2025-2026','Microenterprise',65,1400000,'SUBMITTED',''),(4,'2025-2026','Fisheries',75,1600000,'SUBMITTED',''),
(5,'2025-2026','Livelihood',50,750000,'DRAFT',''),(6,'2025-2026','Agriculture',90,1900000,'DRAFT',''),
(1,'2024-2025','Microenterprise',42,600000,'DRAFT',''),(2,'2024-2025','Fisheries',38,500000,'REJECTED','Insufficient supporting documents'),
(3,'2024-2025','Livestock',32,450000,'REJECTED','Beneficiary records incomplete'),(4,'2024-2025','Agriculture',55,920000,'REJECTED','Budget details required');
