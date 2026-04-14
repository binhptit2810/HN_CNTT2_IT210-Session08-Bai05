# Travel Booking - Malicious Input Test Cases

1. **Tour code injection-like format**
   - Input: `tourCode = VN_12<script>`
   - Expected: Validator `@TourCode` chặn vì không khớp regex `^(VN|INT)_\\d{5}$`.
   - Result safety: Trả về form cùng lỗi field `tourCode`, không phát sinh 500.

2. **Price inversion attack**
   - Input: `adultPrice = 500000`, `childPrice = 800000`
   - Expected: Class-level validator `@ValidTourRules` gắn lỗi vào `childPrice`.
   - Result safety: Request không đi tới bước lưu; giữ dữ liệu cũ trên form.

3. **Broken schedule payload**
   - Input: `startDate = 2026-06-20`, `endDate = 2026-06-19`
   - Expected: `@ValidTourRules` gắn lỗi field `endDate`.
   - Result safety: Không crash server do validation được xử lý bởi `BindingResult`.

4. **Backdate payload**
   - Input: `startDate = yesterday`
   - Expected: `@FutureOrPresent` chặn và báo lỗi `startDate`.
   - Result safety: Trả lại form với lỗi đỏ tại ô ngày.

