package com.example.weatherapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.viewmodel.CapNhatDuLieuLenGUI

/**
 * GIAO DIỆN MÀN HÌNH TRANG TÌM KIẾM BIỆT LẬP HOÀN TOÀN KHÔNG TÁC ĐỘNG TRANG CHỦ
 */
@Composable
fun GiaoDienTimKiem(
    viewModel: CapNhatDuLieuLenGUI,
    hanhDongQuayLai: () -> Unit
) {
    // Đọc trạng thái chữ đang gõ và lỗi xác thực đầu vào từ bộ não ViewModel tập trung
    val chuoiChuDangGo = viewModel.tuKhoaTimKiem.value
    val thôngBáoLỗiDữLiệu = viewModel.loiNhapLieu.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Tìm Kiếm Địa Danh Mới",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // THÀNH PHẦN Ô NHẬP LIỆU VĂN BẢN TIÊU CHUẨN (TextField) cho phép người dùng gõ chữ tìm kiếm thành phố mới
        TextField(
            value = chuoiChuDangGo,
            onValueChange = { chuoiMoi -> viewModel.thayDoiTuKhoaTimKiem(chuoiMoi) },
            label = { Text("Gõ tên thành phố (Ví dụ: Hạ Long, Hà Nội...)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true // Quy định chỉ gõ văn bản trên một dòng ngang duy nhất
        )

        // CƠ CHẾ KIỂM TRA HỢP LỆ ĐẦU VÀO (INPUT VALIDATION): Nếu để trống nhấn nút sẽ in chữ đỏ báo lỗi lập tức dưới ô gõ
        if (thôngBáoLỗiDữLiệu != null) {
            Text(
                text = thôngBáoLỗiDữLiệu,
                color = MaterialTheme.colorScheme.error,
                fontSize = 14.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, start = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // HÀNG NGANG CHỨA CÁC NÚT LỆNH THỰC THI HÀNH ĐỘNG CHỐT DỮ LIỆU
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // NÚT XÁC NHẬN: Gọi lệnh tạo mới bản ghi (Create trong cụm CRUD) nạp thành phố vào danh sách ngoài Trang Chủ
            Button(
                onClick = {
                    viewModel.hanhDongThemThanhPho(chuoiChuDangGo)
                    // Điều kiện an toàn: Nếu không phát sinh lỗi bỏ trống văn bản thì tự động đóng trang tìm kiếm để lùi về Trang Chủ
                    if (viewModel.loiNhapLieu.value == null && chuoiChuDangGo.trim().isNotEmpty()) {
                        hanhDongQuayLai()
                    }
                },
                modifier = Modifier.weight(1f) // Sử dụng trọng số weight chia đều không gian nút bấm ngang nhau
            ) {
                Text("Xác Nhận Thêm")
            }

            // NÚT QUAY LẠI: Đóng giao diện tìm kiếm biệt lập này, quay về Trang Chủ mà không tác động hay thay đổi bất cứ dữ liệu gì
            OutlinedButton(
                onClick = hanhDongQuayLai,
                modifier = Modifier.weight(1f)
            ) {
                Text("Quay Lại")
            }
        }
    }
}