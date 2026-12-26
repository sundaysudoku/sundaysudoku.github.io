# Ahoj! – luyện thi tiếng Slovak A2 cho người Việt

App Android (Kotlin + Jetpack Compose) chạy offline, giao diện và giải thích bằng tiếng Việt.
Mục tiêu: học xong toàn bộ lộ trình thì đủ kiến thức và kỹ năng để dự kỳ thi A2 tiếng Slovak
(kỳ thi cần cho thủ tục cư trú dài hạn theo luật 404/2011, có hiệu lực từ 15/7/2025).

## Kỳ thi A2 và cách app bám theo

Bộ Giáo dục Slovakia chỉ quy định kỹ năng cần kiểm tra và ngưỡng đạt 70% tổng điểm viết và nói.
Số bài, điểm và thời gian do từng trung tâm thi quyết định. App bám theo đề mẫu công khai của
Studia Academica Slovaca (Đại học Comenius):

| Phần | Bài | Điểm | Thời gian |
| --- | --- | --- | --- |
| Đọc hiểu và ngữ pháp | 5 | 25 | 30 phút |
| Nghe hiểu | 4 | 25 | 25 phút |
| Viết (mô tả tranh 50–60 từ, trả lời email 70–80 từ) | 2 | 20 | 30 phút |
| Nói (tình huống giao tiếp, mô tả tranh) | 2 | không công bố | khoảng 6–20 phút |

Chủ đề theo danh sách kỹ năng của Bộ: gia đình và con người, điều kiện sống, học tập, công việc,
mua sắm, ăn uống, sức khỏe, đi lại và phương tiện công cộng, thể thao, phim ảnh, thời tiết, giấy tờ.

## Lộ trình

12 chặng, mỗi chặng 8 đến 9 bài theo thứ tự:

1. Từ vựng (2–3 bài): chọn nghĩa, nghe, ghép cặp, xếp câu, gõ lại
2. Ngữ pháp: thẻ giải thích và bài luyện chọn đáp án, viết dạng đúng của từ trong ngoặc
3. Đọc hiểu: văn bản đời thường (email, quảng cáo, thông báo, thực đơn), câu hỏi a/b/c, đúng/sai, biển báo
4. Nghe hiểu: thông báo và hội thoại đọc bằng TTS, chọn đáp án, điền từ hoặc số, chọn câu đáp
5. Viết: xếp câu, rồi viết tin nhắn, email hoặc mô tả tranh, tự chấm theo bài mẫu và tiêu chí
6. Nói: đọc to câu mẫu có nhận dạng giọng nói, rồi trả lời giám khảo, đóng vai tình huống, mô tả tranh
7. Kiểm tra cuối chặng: 18 câu, cần 70%

| Chặng | Chủ đề | Ngữ pháp |
| --- | --- | --- |
| 1 | Gia đình và con người | giống danh từ, môj/moja/moje, cách 4 |
| 2 | Một ngày của tôi | thì hiện tại, động từ với sa, giờ giấc |
| 3 | Nhà ở | cách 6 sau v, na |
| 4 | Ăn uống | cách 2, số lượng, gọi món |
| 5 | Mua sắm | cách 7, so sánh hơn và nhất |
| 6 | Đi lại trong thành phố | do, na, k + hướng đi, mệnh lệnh |
| 7 | Sức khỏe | bolí ma, đại từ, musieť, môcť, nesmieť |
| 8 | Công việc và giấy tờ | ngôi vy, chcel by som, mohli by ste |
| 9 | Thì quá khứ | -l, -la, -li + som, si, sme, ste |
| 10 | Tương lai và dự định | budem + nguyên mẫu, động từ hoàn thành, pôjdem |
| 11 | Học tập và giải trí | rád, páči sa mi, chutí mi |
| 12 | Mô tả và thời tiết | tính từ theo giống, thời tiết, bốn mùa |

Ngoài ra có **Đề thi thử A2** đầy đủ 4 phần, 100 điểm, cần 70% để đạt, và **Ôn tập** các từ hay sai.

## Giới hạn cần biết

- Bài nghe dùng giọng TTS của máy, một giọng đọc cả hội thoại. Máy cần có giọng tiếng Slovak.
- Mô tả tranh dùng lời tả bằng tiếng Việt thay cho hình vẽ.
- Bài viết và bài nói tự do do người học tự chấm theo bài mẫu, app không chấm tự động.
- Điểm phần nói trong đề thi thử (30 điểm) là cách tính riêng của app.
- Nội dung tiếng Slovak chưa được người bản xứ rà soát.

## Cấu trúc code

| File | Vai trò |
| --- | --- |
| `Content.kt` | Chặng, bài từ vựng, thứ tự học, bài kiểm tra cuối chặng |
| `Skills.kt`, `Skills1–3.kt` | Bài ngữ pháp, đọc, nghe, viết, nói của từng chặng |
| `MockExam.kt` | Đề thi thử |
| `Exercises.kt` | Các dạng bài, hàm dựng nội dung, chấm đáp án |
| `Progress.kt` | XP, chuỗi ngày, mở khóa, lỗi sai, điểm thi thử |
| `Speaker.kt` | Đọc tiếng Slovak bằng TTS |
| `MainActivity.kt` | Bản đồ bài học |
| `SessionScreen.kt`, `SkillBodies.kt` | Màn hình làm bài và giao diện từng dạng bài |

## Build

```
cd slovak-app
./gradlew testDebugUnitTest assembleDebug
```

GitHub Actions tự build APK cho mỗi PR (mục Artifacts) và phát hành bản mới nhất ở release `slovak-app-latest` khi gộp vào `main`.
