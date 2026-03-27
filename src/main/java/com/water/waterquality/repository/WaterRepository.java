package com.water.waterquality.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.water.waterquality.model.WaterData;

public interface WaterRepository extends JpaRepository<WaterData, Long> {
}