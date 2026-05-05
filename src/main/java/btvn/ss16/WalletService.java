package btvn.ss16;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    // 1. Đảm bảo tính nguyên tử: Hoàn trả (Rollback) tự động khi có lỗi RuntimeException
    @Transactional(rollbackFor = RuntimeException.class)
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        // a. Lấy Ví A ra và trừ tiền (Giả mã)
        // Wallet fromWallet = walletRepository.findById(fromWalletId).orElseThrow();
        // fromWallet.setBalance(fromWallet.getBalance().subtract(amount));
        // walletRepository.save(fromWallet);

        // b. Giả lập quăng lỗi ngay sau khi Ví A vừa bị trừ tiền
        if (true) {
            throw new RuntimeException("Lỗi hệ thống: Vấp ngã ngắt kết nối mạng!");
        }

        // Lấy Ví B ra và cộng tiền
        // Wallet toWallet = walletRepository.findById(toWalletId).orElseThrow();
        // toWallet.setBalance(toWallet.getBalance().add(amount));
        // walletRepository.save(toWallet);
    }

    // 2. Propagation.REQUIRES_NEW: Luôn luôn tạo một phiên giao dịch mới tinh và độc lập
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        // Giả mã: Lưu lịch sử lỗi vào database
        // SystemLog log = new SystemLog(message);
        // systemLogRepository.save(log);
    }
}
