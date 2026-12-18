package org.pksf.dss.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.pksf.dss.entity.PartnerOrganization;

import java.util.List;

public interface PartnerRepository extends JpaRepository<PartnerOrganization, Long> {
    List<PartnerOrganization> findByActiveTrueOrderByNameAsc();
}
