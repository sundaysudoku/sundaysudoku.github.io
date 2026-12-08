# Ahoj! – học tiếng Slovak trình độ A2 cho người Việt

App Android (Kotlin + Jetpack Compose) chạy offline, giao diện và giải thích bằng tiếng Việt.

## Thiết kế

- **Bản đồ bài học**: 8 chặng trình độ A2 (Một ngày của tôi, Thì quá khứ, Tương lai và dự định, Mua sắm, Sức khỏe, Đi lại trong thành phố, Công việc và giấy tờ, Mô tả và thời tiết), mỗi chặng 3 bài. Bài đầu của mỗi chặng mở sẵn, các bài sau mở lần lượt. Mỗi chặng có một mẹo ngữ pháp ngắn.
- **Dạng bài**: chọn nghĩa, chọn từ Slovak, nghe rồi chọn (giọng đọc TTS của máy), ghép cặp, xếp từ thành câu, gõ lại (có hàng phím chữ có dấu, bỏ qua lỗi thiếu dấu nhưng có nhắc).
- **Động lực**: XP, mục tiêu 30 XP mỗi ngày, chuỗi ngày học, 5 tim mỗi bài. Câu sai được hỏi lại ở cuối bài.
- **Ôn tập**: lấy các mục đã học, ưu tiên mục hay sai nhất, không mất tim.
- **Lưu trữ**: tiến độ lưu cục bộ bằng SharedPreferences, không cần mạng hay tài khoản.

## Cấu trúc code

| File | Vai trò |
| --- | --- |
| `Content.kt` | Toàn bộ nội dung khóa học. Thêm bài mới ở đây. |
| `Exercises.kt` | Sinh bài tập từ nội dung và chấm đáp án. |
| `Progress.kt` | XP, chuỗi ngày, mở khóa, thống kê lỗi sai. |
| `Speaker.kt` | Đọc tiếng Slovak bằng TTS. |
| `MainActivity.kt` | Màn hình bản đồ. |
| `SessionScreen.kt` | Màn hình bài học và ôn tập. |

## Build

```
cd slovak-app
./gradlew assembleDebug
```

GitHub Actions tự build APK cho mỗi PR (mục Artifacts) và phát hành bản mới nhất ở release `slovak-app-latest` khi gộp vào `main`.

Để nghe phát âm, máy cần có giọng tiếng Slovak: Cài đặt > Hệ thống > Ngôn ngữ > Chuyển văn bản thành giọng nói.
