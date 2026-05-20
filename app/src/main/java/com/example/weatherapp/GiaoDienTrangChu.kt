package com.example.weatherapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.viewmodel.CapNhatDuLieuLenGUI

/**
 * GIAO DIỆN MÀN HÌNH TRANG CHỦ CHÍNH
 */
@Composable
fun GiaoDienTrangChu(
    viewModel: CapNhatDuLieuLenGUI,
    moTrangTimKiem: () -> Unit,
    moTrangSua: () -> Unit,
    moTrangChiTiet: () -> Unit
) {
    // Đọc luồng danh sách thành phố từ bộ não lưu trữ tập trung về giao diện
    val danhSachThanhPhoHienThi = viewModel.danhSachThanhPho.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // HÀNG NGANG CÔNG CỤ TRÊN CÙNG: Chứa nút tìm kiếm và nút sửa danh sách riêng biệt
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween, // Căn đều đẩy hai nút ra hai biên rìa trái phải giống iPhone
            verticalAlignment = Alignment.CenterVertically
        ) {
            // NÚT TÌM KIẾM: Khi chạm vào sẽ mở ra tệp GiaoDienTimKiem biệt lập hoàn toàn không ảnh hưởng trang chủ
            Button(onClick = moTrangTimKiem) {
                Text(text = "Tìm Kiếm 🔍", fontSize = 14.sp)
            }

            // NÚT SỬA DANH SÁCH: Khi chạm vào sẽ mở ra tệp GiaoDienSua biệt lập hoàn toàn không ảnh hưởng trang chủ
            Button(onClick = moTrangSua) {
                Text(text = "Sửa Danh Sách ⚙️", fontSize = 14.sp)
            }
        }

        // Chữ văn bản hiển thị kết quả tính toán thống kê bằng logic Kotlin theo yêu cầu chấm điểm cơ bản của GV
        Text(
            text = "Tổng số thành phố đang theo dõi: ${viewModel.layTongSoThanhPhoThongKe()}",
            fontSize = 13.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // KHỐI DANH SÁCH CUỘN DỌC HIỆU NĂNG CAO (LazyColumn) hiển thị các hàng thành phố thời tiết
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp) // Khoảng cách giãn giữa các khung thẻ hàng
        ) {
            items(danhSachThanhPhoHienThi) { thanhPho ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // Khi người dùng click chạm vào hàng ngang bất kỳ, đánh dấu tiêu điểm thành phố rồi dẫn sang tệp GiaoDienTrangChiTietThanhPho
                            viewModel.hanhDongChonThanhPhoXemChiTiet(thanhPho)
                            moTrangChiTiet()
                        },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    // Chia bố cục hàng ngang thành vế Trái và vế Phải
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // VẾ BÊN TRÁI: Khối cột dọc xếp Tên thành phố -> Thời gian -> Điều kiện thời tiết hiện tại
                        Column {
                            Text(text = thanhPho.tenThanhPho, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            Text(text = thanhPho.thoiGianHienTai, fontSize = 14.sp, color = MaterialTheme.colorScheme.outline)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = thanhPho.dieuKienHienTai, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                        }

                        // VẾ BÊN PHẢI: Khối cột dọc hiển thị Nhiệt độ hiện tại cỡ lớn và biên độ nhiệt độ Cao/Thấp căn lề phải gọn gàng
                        Column(horizontalAlignment = Alignment.End) {
                            Text(text = "${thanhPho.nhietDoHienTai}°", fontSize = 38.sp, fontWeight = FontWeight.Light)
                            Text(
                                text = "Cao: ${thanhPho.bienDoCaoNhat}° Thấp: ${thanhPho.bienDoThapNhat}°",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.outline
                            )
                        }
                    }
                }
            }
        }
    }
}