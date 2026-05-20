package com.example.weatherapp.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.viewmodel.CapNhatDuLieuLenGUI

/**
 * GIAO DIỆN TRANG ĐÍCH XEM CHI TIẾT THỜI TIẾT THÀNH PHỐ RIÊNG BIỆT KIỂU IPHONE
 */
@Composable
fun GiaoDienTrangChiTietThanhPho(
    viewModel: CapNhatDuLieuLenGUI,
    hanhDongQuayLai: () -> Unit
) {
    // Đọc thông tin thành phố đang chọn tiêu điểm và hệ đơn vị đo lường hiện tại trong bộ não ViewModel
    val thanhPhoDangXem = viewModel.thanhPhoDuocChon.value
    val donViHeThong = viewModel.donViHienTai.value

    // KHỐI BOX LỚN NHẤT BAO HÀM TẤT CẢ CÁC KHỐI LỚP ĐỒ HỌA THEO ĐÚNG YÊU CẦU THIẾT KẾ
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (thanhPhoDangXem == null) {
            Text(text = "Dữ liệu thành phố trống!", modifier = Modifier.align(Alignment.Center))
        } else {
            // Khối Cột Dọc lớn chứa toàn bộ nội dung chi tiết, hỗ trợ cuộn dọc màn hình an toàn tránh vỡ bố cục
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()) // Kích hoạt thanh cuộn dọc mượt mà cho cả trang
                    .padding(bottom = 60.dp), // Khoảng trống tránh đè nút bấm dưới đáy
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // KHỐI KHU VỰC 1 (Column): Tên thành phố đang click -> Nhiệt độ -> Điều kiện thời tiết -> Nhiệt độ Cao/Thấp ngày
                Spacer(modifier = Modifier.height(24.dp))
                Text(text = thanhPhoDangXem.tenThanhPho, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text(text = "${thanhPhoDangXem.nhietDoHienTai}°", fontSize = 72.sp, fontWeight = FontWeight.ExtraLight)
                Text(text = thanhPhoDangXem.dieuKienHienTai, fontSize = 20.sp, color = MaterialTheme.colorScheme.secondary)
                Text(text = "Cao nhất: ${thanhPhoDangXem.bienDoCaoNhat}°  Thấp nhất: ${thanhPhoDangXem.bienDoThapNhat}°", fontSize = 14.sp)

                Spacer(modifier = Modifier.height(32.dp))

                // KHỐI KHU VỰC 2 (LazyRow/Row cuộn ngang mượt mà): Hiển thị dự báo thời tiết liên tiếp trong 24 giờ tính từ thời điểm dùng ứng dụng theo thời gian thực
                Text(text = "Dự báo thời tiết các giờ sắp tới", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()) // Kích hoạt tính năng cuộn ngang tự do cho mốc 24h thực tế
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    thanhPhoDangXem.danhSachDuBaoGio.forEach { dongMocGio ->
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = dongMocGio.mocGio, fontSize = 14.sp)
                                Text(text = "☁️", fontSize = 20.sp, modifier = Modifier.padding(vertical = 4.dp)) // Ký hiệu thời tiết mô phỏng ảnh đồ họa
                                Text(text = "${dongMocGio.nhietDoGio}°", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // KHỐI KHU VỰC 3 (Column đóng vai trò danh sách cuộn dọc gọn gàng): Hiển thị dự báo thời tiết 7 ngày kế tiếp
                Text(text = "Dự báo thời tiết 7 ngày kế tiếp", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    thanhPhoDangXem.danhSachDuBaoNgay.forEach { dongMocNgay ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = dongMocNgay.thuTrongTuan, modifier = Modifier.weight(1f), fontSize = 16.sp, fontWeight = FontWeight.Medium)
                                Text(text = "🌧️ ${dongMocNgay.dieuKienNgay}", modifier = Modifier.weight(1f), fontSize = 14.sp)
                                Text(text = "${dongMocNgay.nhietDoCaoNhat}°C / ${dongMocNgay.nhietDoThapNhat}°C", fontSize = 14.sp, fontWeight = FontWeight.Light)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // KHỐI KHU VỰC 4 (Gồm các Cột phụ chứa các Hàng ngang bên trong): Hiển thị thông tin Gió, Mưa, Khoảng cách tầm nhìn tự nhận diện đổi số liệu theo cấu hình Trang Sửa
                Text(text = "Các chỉ số đo lường chuyên sâu", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))

                // THUẬT TOÁN LOGIC KOTLIN CHẠY TỰ ĐỘNG: Quy đổi tốc độ gió thô từ km/h sang m/s nếu người dùng đổi cấu hình ở Trang Sửa
                val soDoGioHienThi = if (donViHeThong.donViGio == "m/s") {
                    String.format("%.1f", thanhPhoDangXem.tocDoGioGoc / 3.6) // Lấy số km/h đem chia cho 3.6 để ra m/s chuẩn xác
                } else {
                    thanhPhoDangXem.tocDoGioGoc.toString()
                }

                // THUẬT TOÁN LOGIC KOTLIN CHẠY TỰ ĐỘNG: Quy đổi lượng mưa thô từ mm sang inch nếu người dùng đổi cấu hình ở Trang Sửa
                val soDoMuaHienThi = if (donViHeThong.donViLuongMua == "inch") {
                    String.format("%.2f", thanhPhoDangXem.luongMuaGoc / 25.4) // Lấy số mm đem chia cho 25.4 để ra đơn vị inch
                } else {
                    thanhPhoDangXem.luongMuaGoc.toString()
                }

                // THUẬT TOÁN LOGIC KOTLIN CHẠY TỰ ĐỘNG: Quy đổi tầm nhìn xa từ km sang dặm nếu người dùng đổi cấu hình ở Trang Sửa
                val soDoKhoangCachHienThi = if (donViHeThong.donViKhoangCach == "dặm") {
                    String.format("%.1f", thanhPhoDangXem.tamNhienXaGoc * 0.621371) // Lấy số km nhân hệ số để ra dặm
                } else {
                    thanhPhoDangXem.tamNhienXaGoc.toString()
                }

                // Đổ các văn bản con số sau khi đã xử lý quy đổi tự động thông minh lên các hàng ngang giao diện
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Card(modifier = Modifier.weight(1f)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = "Tốc độ gió 💨", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                            Text(text = "$soDoGioHienThi ${donViHeThong.donViGio}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Card(modifier = Modifier.weight(1f)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = "Lượng mưa 💧", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                            Text(text = "$soDoMuaHienThi ${donViHeThong.donViLuongMua}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = "Khoảng cách tầm nhìn xa 👁️", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                        Text(text = "$soDoKhoangCachHienThi ${donViHeThong.donViKhoangCach}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // NÚT QUAY LẠI TRANG CHỦ: Được ghim cố định dưới đáy cùng của Trang Chi Tiết biệt lập này
        Button(
            onClick = hanhDongQuayLai,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
        ) {
            Text("Quay Lại Trang Chủ")
        }
    }
}