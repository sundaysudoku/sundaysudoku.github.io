# Ahoj! bản web (iPhone, iPad)

App nằm ở `/ahoj/`, là trang tĩnh, không cần bước build. Mở
https://sundaysudoku.github.io/ahoj/ trong Safari rồi thêm vào Màn hình chính. Sau lần mở đầu tiên có mạng,
app chạy được khi không có mạng.

| File | Vai trò |
| --- | --- |
| `ahoj/content.json` | Toàn bộ nội dung bài học, xuất từ app Android |
| `ahoj/logic.js` | Tạo bài tập, chấm đáp án, mở khóa, điểm, chuỗi ngày |
| `ahoj/app.js`, `ahoj/app.css` | Giao diện |
| `ahoj/audio.js`, `ahoj/audio/` | Giọng đọc thu sẵn, mỗi chặng một gói |
| `ahoj/sw.js` | Lưu app để chạy offline |

## Sau khi sửa

```
node tools/ahoj/check.mjs --stamp
```

Lệnh này cập nhật mã phiên bản trong `sw.js` và chạy kiểm tra. Nếu quên, máy đã cài app sẽ không nhận bản mới.
Bản mới được tải ngầm khi mở app và dùng từ lần mở kế tiếp, sau khi đã đóng hẳn app.

## Lấy lại nội dung từ app Android

`Export.kt` biên dịch cùng các file nội dung Kotlin rồi ghi `content.json` vào thư mục hiện tại:

```
K=slovak-app/app/src/main/java/com/sundaysudoku/ahoj
kotlinc $K/{Content,Exercises,Skills,Skills1,Skills2,Skills3,MockExam}.kt tools/ahoj/Export.kt -include-runtime -d export.jar
cd ahoj && java -cp ../export.jar com.sundaysudoku.ahoj.ExportKt
```

## Thu lại giọng đọc

Cần `pip install piper-tts`, `ffmpeg` và giọng
[sk_SK-lili-medium](https://huggingface.co/rhasspy/piper-voices/tree/main/sk/sk_SK/lili/medium) (dữ liệu giấy phép CC0):

```
python tools/ahoj/make_audio.py sk_SK-lili-medium.onnx
```
