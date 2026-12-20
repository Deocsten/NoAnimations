# No Animations (Forge 1.8.9)

Mod client cho Minecraft **1.8.9 (Forge)** giúp tắt animation và hiệu ứng trong game. Mỗi hiệu ứng có công tắc bật/tắt riêng.

## Tải về

Vào mục [Releases](../../releases) và tải file `noanimations-x.x.x.jar`, rồi bỏ vào thư mục `.minecraft/mods`.
Cần cài sẵn Forge `1.8.9-11.15.1.2318` hoặc mới hơn.

## Tuỳ chỉnh

Trong game: `Esc → Mod Options → No Animations → Config` (hoặc từ nút `Mods` ở màn hình chính).
Thay đổi có tác dụng ngay. File cấu hình: `.minecraft/config/noanimations.cfg`.

| Nhóm | Tuỳ chọn | Mặc định |
|---|---|---|
| Chung | Bật/tắt toàn bộ mod | Bật |
| Camera | Rung camera khi bị đánh (hurt cam) | Tắt hiệu ứng |
| Camera | Lắc màn hình khi đi (view bobbing) | Tắt hiệu ứng |
| Camera | Thay đổi FOV (chạy nhanh, thuốc tốc độ, kéo cung) | Tắt hiệu ứng |
| Camera | Méo màn hình do buồn nôn / cổng Nether | Tắt hiệu ứng |
| Tay & vật phẩm | Hoạt ảnh vung tay | Giữ nguyên |
| Tay & vật phẩm | Hoạt ảnh đổi vật phẩm trên tay | Tắt hiệu ứng |
| Tay & vật phẩm | Ánh phù phép trên vật phẩm / giáp | Giữ nguyên |
| Lớp phủ | Lửa, khối, bí ngô, cổng Nether che màn hình | Tắt hiệu ứng |
| Lớp phủ | Lớp phủ dưới nước | Giữ nguyên |
| Hạt hiệu ứng | Tắt toàn bộ hạt | Giữ nguyên |
| Hạt hiệu ứng | Hạt vụ nổ, hoạt ảnh nhặt đồ | Tắt hiệu ứng |
| Hạt hiệu ứng | Hạt khối, thuốc, chí mạng, khói | Giữ nguyên |
| Thế giới | Mưa / tuyết | Tắt hiệu ứng |
| Thế giới | Vết nứt khi đào, màu đỏ khi bị đánh, hoạt ảnh chết, tia sét | Giữ nguyên |

## Tự build

```bash
./gradlew build
```
File jar nằm ở `build/libs/`. Cần JDK 17 để chạy Gradle (mod được biên dịch cho Java 8).
Mỗi lần push lên `main`, GitHub Actions sẽ tự build; push tag `v*` sẽ tạo Release kèm file jar.

Dựa trên [Forge1.8.9Template](https://github.com/nea89o/Forge1.8.9Template).
