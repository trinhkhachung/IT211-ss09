Phần 1 :  Phân tích

Phân tích sự khác biệt Dev vs Prod

Dev (phát triển)

Mục tiêu: dễ quan sát, debug nhanh.

Log in ra console, mức DEBUG để thấy chi tiết.

Không cần xoay vòng file vì log chỉ phục vụ ngắn hạn.

Prod (sản xuất)

Mục tiêu: lưu log lâu dài, tránh đầy ổ cứng.

Log ghi vào file app.log, mức INFO để giảm “rác”.

Có cơ chế RollingFileAppender: cắt file khi >10MB, nén, giữ tối đa 30 ngày.