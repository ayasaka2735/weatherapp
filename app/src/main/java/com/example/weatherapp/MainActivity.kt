package com.example.weatherapp

import android.os.Bundle
import android.util.Log // Thư viện ghi nhật ký hệ thống ra Logcat
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.weatherapp.navigation.DieuHuongChuyenManHinhApp
import com.example.weatherapp.viewmodel.CapNhatDuLieuLenGUI

/**
 * CÁNH CỔNG KHỞI CHẠY CHÍNH CỦA ỨNG DỤNG (MAIN ACTIVITY)
 * Nơi tiếp nhận các sự kiện hệ thống và là điểm neo để vẽ giao diện Jetpack Compose.
 */
class MainActivity : ComponentActivity() {

    // ĐÃ SỬA: Thay thế hoàn toàn biến cũ bằng biến 'capNhatDuLieuLenGUI' theo đúng yêu cầu của bạn
    private val capNhatDuLieuLenGUI: CapNhatDuLieuLenGUI by viewModels()

    // 1. VÒNG ĐỜI KHỞI TẠO: Chạy đầu tiên khi người dùng bấm vào biểu tượng app ngoài màn hình
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Ghi log báo cáo ra Logcat để giáo viên chấm điểm vòng đời
        Log.d("NhatKyVongDoi", "=== Giai đoạn onCreate: Ứng dụng bắt đầu được tạo cấu trúc ===")

        setContent {
            MaterialTheme {
                // Khung nền bao bọc toàn bộ giao diện máy
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // ĐÃ SỬA: Truyền biến 'capNhatDuLieuLenGUI' vào làm tham số vị trí cho sơ đồ điều hướng
                    DieuHuongChuyenManHinhApp(capNhatDuLieuLenGUI)
                }
            }
        }
    }

    // 2. VÒNG ĐỜI XUẤT HIỆN: Chạy ngay sau onCreate, chuẩn bị đưa giao diện lên trước mắt người dùng
    override fun onStart() {
        super.onStart()
        Log.d("NhatKyVongDoi", "=== Giai đoạn onStart: Màn hình bắt đầu lộ diện ===")
    }

    // 3. VÒNG ĐỜI TƯƠNG TÁC: App đã sẵn sàng 100%, người dùng có thể click bấm nút vuốt màn hình thoải mái
    override fun onResume() {
        super.onResume()
        Log.d("NhatKyVongDoi", "=== Giai đoạn onResume: Ứng dụng đang chạy hoạt động bình thường ===")
    }

    // 4. VÒNG ĐỜI TẠM DỪNG: Chạy khi có một cuộc gọi đến hoặc người dùng thoát app ra màn hình chính
    override fun onPause() {
        super.onPause()
        Log.d("NhatKyVongDoi", "=== Giai đoạn onPause: Ứng dụng bị tạm dừng tương tác ===")
    }
}