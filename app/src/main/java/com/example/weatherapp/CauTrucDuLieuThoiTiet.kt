package com.example.weatherapp.data

/**
 * CẤU TRÚC DỰ BÁO THEO GIỜ
 * Xác định xem mỗi mốc giờ trong ngày gồm những thông số nào.
 * Liên kết hiển thị: Dùng cho thanh cuộn ngang 24 giờ ở tệp GiaoDienTrangChiTietThanhPho.kt.
 */
data class DuBaoTheoGio(
    val mocGio: String,         // Lưu mốc thời gian thực. Ví dụ: "21:00", "22:00"
    val nhietDoGio: Int,        // Lưu con số nhiệt độ của giờ đó. Ví dụ: 26, 27
    val dieuKienGio: String     // Lưu tình trạng mây mưa của giờ đó. Ví dụ: "Mưa", "Nhiều mây"
)

/**
 * CẤU TRÚC DỰ BÁO THEO NGÀY
 * Xác định cấu trúc thông tin cho từng ngày trong tuần.
 * Liên kết hiển thị: Dùng cho danh sách cuộn dọc 7 ngày ở tệp GiaoDienTrangChiTietThanhPho.kt.
 */
data class DuBaoTheoNgay(
    val thuTrongTuan: String,   // Lưu tên ngày. Ví dụ: "Thứ Hai", "Thứ Ba"
    val dieuKienNgay: String,   // Lưu trạng thái thời tiết ngày đó. Ví dụ: "Nắng", "Mưa"
    val nhietDoCaoNhat: Int,    // Lưu nhiệt độ đỉnh điểm trong ngày
    val nhietDoThapNhat: Int    // Lưu nhiệt độ thấp nhất trong đêm
)

/**
 * CẤU TRÚC ĐƠN VỊ ĐO LƯỜNG
 * Lưu trữ trạng thái lựa chọn của người dùng về cách hiển thị các chỉ số đo lường.
 * Liên kết đồng bộ: Nhận lệnh từ tệp GiaoDienSua.kt và truyền số liệu quy đổi sang tệp GiaoDienTrangChiTietThanhPho.kt.
 */
data class DonViDoLuong(
    val donViGio: String,          // Giá trị có thể là: "km/h" hoặc "m/s"
    val donViLuongMua: String,     // Giá trị có thể là: "mm" hoặc "inch"
    val donViKhoangCach: String    // Giá trị có thể là: "km" hoặc "dặm"
)

/**
 * KHUÔN MẪU THÔNG TIN THỜI TIẾT TỔNG HỢP CỦA MỘT THÀNH PHỐ
 * Khung chứa dữ liệu cốt lõi lớn nhất của dự án, bao gồm cả các danh sách dự báo con.
 */
data class ThoiTietThanhPho(
    val maId: Int,                          // Số định danh duy nhất để phục vụ chức năng xóa thành phố (CRUD)
    val tenThanhPho: String,                // Tên địa danh. Ví dụ: "Hạ Long"
    val thoiGianHienTai: String,            // Giờ hiện tại theo thời gian thực của địa phương đó
    val dieuKienHienTai: String,            // Tình trạng thời tiết hiện thời. Ví dụ: "Nhiều mây", "Nắng"
    val nhietDoHienTai: Int,                // Con số nhiệt độ ngay lúc này
    val bienDoCaoNhat: Int,                 // Nhiệt độ cao nhất ngày
    val bienDoThapNhat: Int,                 // Nhiệt độ thấp nhất ngày
    val danhSachDuBaoGio: List<DuBaoTheoGio>,   // Mảng chứa danh sách thời tiết 24 giờ tiếp theo
    val danhSachDuBaoNgay: List<DuBaoTheoNgay>, // Mảng chứa danh sách thời tiết 7 ngày tiếp theo
    val tocDoGioGoc: Double,                // Chỉ số tốc độ gió thô chưa quy đổi
    val luongMuaGoc: Double,                // Chỉ số lượng mưa thô chưa quy đổi
    val tamNhienXaGoc: Double               // Chỉ số khoảng cách tầm nhìn thô chưa quy đổi
)