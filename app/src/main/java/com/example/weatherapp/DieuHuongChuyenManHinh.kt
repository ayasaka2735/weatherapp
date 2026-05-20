package com.example.weatherapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapp.viewmodel.CapNhatDuLieuLenGUI
import com.example.weatherapp.ui.GiaoDienTrangChu
import com.example.weatherapp.ui.GiaoDienTimKiem
import com.example.weatherapp.ui.GiaoDienSua
import com.example.weatherapp.ui.GiaoDienTrangChiTietThanhPho

/**
 * ĐỊNH NGHĨA TÊN TUYẾN ĐƯỜNG CỦA CÁC MÀN HÌNH ĐỘC LẬP CHUẨN IPHONE
 */
object TuyenDuongChuyenTrang {
    const val MAN_HINH_TRANG_CHU = "tuyen_duong_trang_chu"
    const val MAN_HINH_TIM_KIEM = "tuyen_duong_tim_kiem"
    const val MAN_HINH_SUA = "tuyen_duong_sua"
    const val MAN_HINH_CHI_TIET = "tuyen_duong_chi_tiet"
}

/**
 * SƠ ĐỒ ĐIỀU HƯỚNG CHUYỂN MÀN HÌNH CHÍNH
 * Đảm bảo các trang mở ra riêng biệt không đè hay tác động thô bạo lên nhau, nút Back hệ thống chạy chuẩn.
 */
@Composable
fun DieuHuongChuyenManHinhApp(boDieuKhienViewModel: CapNhatDuLieuLenGUI) {
    // Khởi tạo bộ điều khiển trung gian của thư viện Navigation Compose
    val boDieuHuongNavController = rememberNavController()

    // Thiết lập cây sơ đồ, đặt Trang Chủ làm điểm xuất phát mặc định của ứng dụng
    NavHost(
        navController = boDieuHuongNavController,
        startDestination = TuyenDuongChuyenTrang.MAN_HINH_TRANG_CHU
    ) {
        // TUYẾN 1: Điểm xuất phát giao diện Trang Chủ chính
        composable(route = TuyenDuongChuyenTrang.MAN_HINH_TRANG_CHU) {
            GiaoDienTrangChu(
                viewModel = boDieuKhienViewModel,
                moTrangTimKiem = { boDieuHuongNavController.navigate(TuyenDuongChuyenTrang.MAN_HINH_TIM_KIEM) },
                moTrangSua = { boDieuHuongNavController.navigate(TuyenDuongChuyenTrang.MAN_HINH_SUA) },
                moTrangChiTiet = { boDieuHuongNavController.navigate(TuyenDuongChuyenTrang.MAN_HINH_CHI_TIET) }
            )
        }

        // TUYẾN 2: Trang Đích Tìm Kiếm riêng biệt hoàn toàn
        composable(route = TuyenDuongChuyenTrang.MAN_HINH_TIM_KIEM) {
            GiaoDienTimKiem(
                viewModel = boDieuKhienViewModel,
                hanhDongQuayLai = { boDieuHuongNavController.popBackStack() } // Đóng trang quay lại Trang Chủ an toàn
            )
        }

        // TUYẾN 3: Trang Đích Sửa Danh Sách & Cài Đặt đơn vị riêng biệt hoàn toàn
        composable(route = TuyenDuongChuyenTrang.MAN_HINH_SUA) {
            GiaoDienSua(
                viewModel = boDieuKhienViewModel,
                hanhDongQuayLai = { boDieuHuongNavController.popBackStack() }
            )
        }

        // TUYẾN 4: Trang Đích Xem Chi Tiết Thời Tiết thành phố được chọn riêng biệt hoàn toàn
        composable(route = TuyenDuongChuyenTrang.MAN_HINH_CHI_TIET) {
            GiaoDienTrangChiTietThanhPho(
                viewModel = boDieuKhienViewModel,
                hanhDongQuayLai = { boDieuHuongNavController.popBackStack() }
            )
        }
    }
}