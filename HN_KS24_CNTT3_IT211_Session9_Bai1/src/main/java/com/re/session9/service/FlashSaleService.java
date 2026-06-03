package com.re.session9.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FlashSaleService {

    public void applyDiscount(String userId, String code) {

        log.info("Đang xử lý mã: {} cho user: {}", code , userId);
        try {
            System.out.println("Thành công!");
        } catch (Exception e) {
           log.error(e.getMessage());
        }

    }

}