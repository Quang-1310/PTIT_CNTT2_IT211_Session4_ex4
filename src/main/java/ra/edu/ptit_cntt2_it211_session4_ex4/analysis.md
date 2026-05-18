1. Sai HTTP Method theo chuẩn RESTful
Theo quy ước chuẩn RESTful, hành động cập nhật/thay thế toàn bộ một tài nguyên đã biết trước ID bắt buộc phải sử dụng phương thức PUT (@PutMapping). Dùng POST ở đây làm hỗn loạn tư duy phân cấp tài nguyên hệ thống.

2. Kiểu trả về trực tiếp Entity (Product)
Hàm trả về trực tiếp đối tượng Product. Điều này vi phạm nguyên tắc đóng gói dữ liệu của dự án. Hệ thống của bạn đang đồng bộ cấu trúc trả về qua một lớp bọc định dạng là ApiDataResponse