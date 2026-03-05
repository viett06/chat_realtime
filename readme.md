# 📂 Luồng xử lý File Upload

1. **Client** upload file `avatar.jpg` với `userId="123"`
2. Gọi: `FileService.saveFile("avatar.jpg", "123")`
3. Tạo `fileUploadSubPath = "users/123"`
4. Gọi: `FileService.uploadFile("avatar.jpg", "users/123")`
5. Xác định `finalUploadPath = "./uploads/users/123"`
6. Tạo thư mục `./uploads/users/123` (nếu chưa có)
7. Lấy extension: `getFileExtension("avatar.jpg") = "jpg"`
8. Tạo `targetFilePath = "./uploads/users/123/1681234567890.jpg"`
9. Lưu file vật lý vào `targetFilePath`
10. Trả về đường dẫn:
    ```
    ./uploads/users/123/1681234567890.jpg
    ```

---

## 🔑 Ghi chú
- `userId` được dùng để tạo thư mục riêng cho từng người dùng.
- Tên file được đổi sang timestamp để tránh trùng lặp.
- Thư mục `uploads` cần có quyền ghi (write permission).


# 🔐 Luồng xử lý đăng nhập với JWT

1. **User** đăng nhập bằng thông qua keycloack
2. Nhận được **JWT token** với các claims
3. Parse token → `Map<String, Object> attributes`
4. Gọi: `fromTokenAttributes(attributes)`
5. Tạo **User mới** với các thuộc tính:
    - `id` = `"sub"` từ token
    - `firstName` = `"given_name"` hoặc `"nickname"`
    - `lastName` = `"family_name"`
    - `email` = `"email"`
    - `lastSeen` = thời gian hiện tại
6. Trả về **User object** (chưa lưu DB)
