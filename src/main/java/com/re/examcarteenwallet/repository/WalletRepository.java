package com.re.examcarteenwallet.repository;

import com.re.examcarteenwallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

// Câu 4: Repository dùng để lấy và lưu ví trong nghiệp vụ chuyển tiền.
public interface WalletRepository extends JpaRepository<Wallet, Long> {
}
