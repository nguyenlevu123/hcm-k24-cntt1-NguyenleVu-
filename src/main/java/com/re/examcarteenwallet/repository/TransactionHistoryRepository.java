package com.re.examcarteenwallet.repository;

import com.re.examcarteenwallet.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {

    // Câu 3.1: Method Query tìm biên lai theo mã ví và hỗ trợ phân trang.
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    // Câu 3.2: Custom Query HQL lọc các giao dịch có số tiền lớn hơn giá trị truyền vào.
    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findTransactionsGreaterThan(@Param("amount") BigDecimal amount);
}
