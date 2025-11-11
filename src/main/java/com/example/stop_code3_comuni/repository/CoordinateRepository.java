package com.example.stop_code3_comuni.repository;

import com.example.stop_code3_comuni.model.entity.Coordinate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoordinateRepository extends JpaRepository <Coordinate, Integer> {
}
