package com.re.examcarteenwallet.repository;

import com.re.examcarteenwallet.entity.SystemLog;
import org.springframework.data.jpa.repository.JpaRepository;

// Câu 4.2: Repository dùng để lưu log hệ thống trong transaction độc lập.
public interface SystemLogRepository extends JpaRepository<SystemLog, Long> {
}
