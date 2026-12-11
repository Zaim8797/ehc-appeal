package com.example.ehc_appeal.repository;

import com.example.ehc_appeal.model.Appeal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppealRepository extends JpaRepository<Appeal, Integer> {
}
