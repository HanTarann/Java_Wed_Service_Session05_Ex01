package ra.edu.session05_ex01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session05Ex01Application {
    /*
    1. REST yêu cầu dùng danh từ số nhiều cho URL, không dùng động từ.
    => Đúng.

    Ví dụ đúng:
    - /students
    - /products/1

    Ví dụ sai:
    - /getStudent
    - /createProduct


    2. Ví dụ API quản lý sinh viên

    Ví dụ đúng:
    - GET /students -> lấy danh sách sinh viên
    - POST /students -> thêm sinh viên mới

    Ví dụ sai:
    - GET /getAllStudents
    - POST /createStudent


    3. Các phương thức HTTP

    GET
    - Mục đích: lấy dữ liệu
    - Body: thường không có

    POST
    - Mục đích: tạo dữ liệu mới
    - Body: thường có

    PUT
    - Mục đích: cập nhật toàn bộ dữ liệu
    - Body: thường có

    PATCH
    - Mục đích: cập nhật một phần dữ liệu
    - Body: thường có

    DELETE
    - Mục đích: xóa dữ liệu
    - Body: thường không có


    4. Phân biệt PUT và PATCH

    Sản phẩm ban đầu:
    { "id": 1, "name": "Bút bi", "price": 5000 }

    Ví dụ PUT:
    PUT /products/1
    Body:
    { "name": "Bút mực" }

    Kết quả:
    { "id": 1, "name": "Bút mực", "price": null }

    => PUT cập nhật toàn bộ dữ liệu.
    => Field không gửi lên có thể bị null hoặc mất dữ liệu.


    Ví dụ PATCH:
    PATCH /products/1
    Body:
    { "name": "Bút mực" }

    Kết quả:
    { "id": 1, "name": "Bút mực", "price": 5000 }

    => PATCH chỉ cập nhật field được gửi lên.
    => Các field khác vẫn giữ nguyên.


    5. HTTP Status Codes

    200 OK
    - Ý nghĩa: request thành công
    - Ví dụ: lấy danh sách sinh viên thành công

    201 Created
    - Ý nghĩa: tạo dữ liệu mới thành công
    - Ví dụ: thêm sinh viên mới thành công

    204 No Content
    - Ý nghĩa: thành công nhưng không trả dữ liệu
    - Ví dụ: xóa sinh viên thành công

    400 Bad Request
    - Ý nghĩa: request sai dữ liệu
    - Ví dụ: thiếu name hoặc email

    404 Not Found
    - Ý nghĩa: không tìm thấy dữ liệu
    - Ví dụ: không tìm thấy sinh viên theo id

    500 Internal Server Error
    - Ý nghĩa: lỗi phía server
    - Ví dụ: lỗi code hoặc lỗi database
    */
    public static void main(String[] args) {
        SpringApplication.run(Session05Ex01Application.class, args);
    }

}
