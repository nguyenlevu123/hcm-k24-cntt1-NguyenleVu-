package com.re.examcarteenwallet.service;

import com.re.examcarteenwallet.entity.SystemLog;
import com.re.examcarteenwallet.entity.Wallet;
import com.re.examcarteenwallet.repository.SystemLogRepository;
import com.re.examcarteenwallet.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final SystemLogRepository systemLogRepository;

    public WalletService(WalletRepository walletRepository, SystemLogRepository systemLogRepository) {
        this.walletRepository = walletRepository;
        this.systemLogRepository = systemLogRepository;
    }

    // Câu 4.1: Transaction đảm bảo nếu có RuntimeException thì toàn bộ thao tác chuyển tiền bị rollback.
    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        Wallet fromWallet = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví chuyển tiền"));

        Wallet toWallet = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví nhận tiền"));

        // Trừ tiền từ ví A.
        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));

        // Giả lập lỗi ngay sau khi ví A vừa bị trừ tiền để kiểm tra rollback.
        throw new RuntimeException("Lỗi hệ thống sau khi trừ tiền khỏi ví chuyển");

        // Đường đi thành công sau khi bỏ dòng giả lập lỗi ở trên.
        // toWallet.setBalance(toWallet.getBalance().add(amount));
        // walletRepository.save(fromWallet);
        // walletRepository.save(toWallet);
    }

    // Câu 4.2: REQUIRES_NEW luôn tạo transaction mới để lưu log độc lập với transferMoney.
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        systemLogRepository.save(new SystemLog(message));
    }
}
