package com.alberto.hrworker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alberto.hrworker.entities.Worker;

public interface WorkerRepository extends JpaRepository<Worker, Long> {

}
