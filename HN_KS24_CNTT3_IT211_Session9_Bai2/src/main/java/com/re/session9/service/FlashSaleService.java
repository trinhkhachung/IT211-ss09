package com.re.session9.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FlashSaleService {

    public void applyDiscount(String userId, String code) {
        if (code.equals("VIP")) {
            log.info("Áp dụng thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            log.warn("Mã giảm giá đã hết hạn: {}", code);
        } else if (code.equals("INVALID")) {
            log.warn("Mã giảm giá không hợp lệ: {}", code);
        } else {
            log.error("Lỗi mất kết nối DB khi check mã: {}", code);
        }
    }

}