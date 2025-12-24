package com.rupesh.JobPortal.Repository;

import com.rupesh.JobPortal.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job , Long> {
}
