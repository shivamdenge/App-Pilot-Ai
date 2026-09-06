package com.shivamdenge.apppilot_ai.repository;

import com.shivamdenge.apppilot_ai.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanRepository extends JpaRepository<Plan,Long> {
}
