package com.masti.repositories;

import com.masti.models.TicketConsumptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketConsumptionRepository extends JpaRepository<TicketConsumptionEntity, Long> {
}
