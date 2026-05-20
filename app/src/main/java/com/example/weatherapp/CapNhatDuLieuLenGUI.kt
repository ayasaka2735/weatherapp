package com.example.weatherapp.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.weatherapp.data.ThoiTietThanhPho
import com.example.weatherapp.data.DuBaoTheoGio
import com.example.weatherapp.data.DuBaoTheoNgay
import com.example.weatherapp.data.DonViDoLuong

/**
 * LỚP CẬP NHẬT DỮ LIỆU LÊN GUI (VIEWMODEL)
 * Nơi chứa toàn bộ kho dữ liệu động của ứng dụng, bảo vệ dữ liệu không bị xóa sạch khi xoay màn hình điện thoại.
 */
class CapNhatDuLieuLenGUI : ViewModel() {

    // 1. BIẾN TRẠNG THÁI: Danh sách các thành phố hiển thị ngoài Trang Chủ
    private val _danhSachThanhPho = mutableStateOf<List<ThoiTietThanhPho>>(emptyList())
    val danhSachThanhPho: State<List<ThoiTietThanhPho>> = _danhSachThanhPho

    // 2. BIẾN TRẠNG THÁI: Lưu trữ cấu hình đơn vị đo lường (Mặc định ban đầu là km/h, mm, km)
    private val _donViHienTai = mutableStateOf(DonViDoLuong("km/h", "mm", "km"))
    val donViHienTai: State<DonViDoLuong> = _donViHienTai

    // 3. BIẾN TRẠNG THÁI: Lưu chữ viết người dùng đang nhập ở ô tìm kiếm ngoài Trang Tìm Kiếm
    private val _tuKhoaTimKiem = mutableStateOf("")
    val tuKhoaTimKiem: State<String> = _tuKhoaTimKiem

    // 4. BIẾN TRẠNG THÁI: Ghi nhớ thông điệp báo lỗi dữ liệu đầu vào (Input Validation Error)
    private val _loiNhapLieu = mutableStateOf<String?>(null)
    val loiNhapLieu: State<String?> = _loiNhapLieu

    // 5. BIẾN TRẠNG THÁI: Ghi nhớ thành phố cụ thể mà người dùng vừa click để hiển thị riêng bên Trang Chi Tiết
    private val _thanhPhoDuocChon = mutableStateOf<ThoiTietThanhPho?>(null)
    val thanhPhoDuocChon: State<ThoiTietThanhPho?> = _thanhPhoDuocChon

    // Khởi tạo hệ thống: Tự động chạy để nạp sẵn dữ liệu giả lập cho ứng dụng khi vừa mở lên lần đầu
    init {
        napDuLieuMaoDauMoPhong()
    }

    /**
     * HÀM NẠP DỮ LIỆU GIẢ LẬP BAN ĐẦU
     */
    private fun napDuLieuMaoDauMoPhong() {
        val danhSachGioHaLong = listOf(
            DuBaoTheoGio("21:00", 27, "Nhiều mây"),
            DuBaoTheoGio("22:00", 26, "Nhiều mây"),
            DuBaoTheoGio("23:00", 26, "Mưa"),
            DuBaoTheoGio("00:00", 25, "Mưa")
        )
        val danhSachNgayHaLong = listOf(
            DuBaoTheoNgay("Thứ Hai", "Nhiều mây", 32, 25),
            DuBaoTheoNgay("Thứ Ba", "Mưa", 30, 24),
            DuBaoTheoNgay("Thứ Tư", "Nắng", 34, 26),
            DuBaoTheoNgay("Thứ Năm", "Nắng", 35, 27),
            DuBaoTheoNgay("Thứ Sáu", "Ít mây", 33, 26),
            DuBaoTheoNgay("Thứ Bảy", "Nhiều mây", 31, 25),
            DuBaoTheoNgay("Chủ Nhật", "Mưa", 29, 24)
        )

        _danhSachThanhPho.value = listOf(
            ThoiTietThanhPho(1, "Hạ Long", "21:30", "Nhiều mây", 27, 32, 25, danhSachGioHaLong, danhSachNgayHaLong, 15.0, 5.2, 10.0),
            ThoiTietThanhPho(2, "Hà Nội", "21:30", "Nắng", 30, 36, 28, emptyList(), emptyList(), 12.5, 0.0, 12.0),
            ThoiTietThanhPho(3, "Đà Nẵng", "21:30", "Ít mây", 29, 34, 26, emptyList(), emptyList(), 18.0, 1.0, 15.0)
        )
    }

    /**
     * HÀM THAY ĐỔI CHỮ Ô TÌM KIẾM: Chạy liên tục mỗi khi người dùng gõ phím ở Trang Tìm Kiếm
     */
    fun thayDoiTuKhoaTimKiem(chuoiMoi: String) {
        _tuKhoaTimKiem.value = chuoiMoi
        _loiNhapLieu.value = null // Xóa thông báo lỗi cũ đi để người dùng gõ tiếp
    }

    /**
     * CHỨC NĂNG THÊM (CREATE TRONG CRUD): Nhận tên thành phố từ Trang Tìm Kiếm để xử lý thêm mới
     */
    fun hanhDongThemThanhPho(tenThanhPhoNhapVao: String) {
        // KIỂM TRA HỢP LỆ (Input Validation): Nếu gõ trống hoặc chỉ gõ phím cách thì kích hoạt lỗi, dừng lệnh
        if (tenThanhPhoNhapVao.trim().isEmpty()) {
            _loiNhapLieu.value = "Tên thành phố không được phép để trống!"
            return
        }

        // Tạo mã số ID tự động tăng để quản lý xóa sửa ổn định
        val idTuDongTang = (_danhSachThanhPho.value.maxOfOrNull { it.maId } ?: 0) + 1
        val thanhPhoMoi = ThoiTietThanhPho(
            maId = idTuDongTang,
            tenThanhPho = tenThanhPhoNhapVao.trim(),
            thoiGianHienTai = "21:30",
            dieuKienHienTai = "Nắng",
            nhietDoHienTai = 32,
            bienDoCaoNhat = 35,
            bienDoThapNhat = 27,
            danhSachDuBaoGio = listOf(DuBaoTheoGio("Hiện tại", 32, "Nắng")),
            danhSachDuBaoNgay = listOf(DuBaoTheoNgay("Hôm nay", "Nắng", 35, 27)),
            tocDoGioGoc = 8.0,
            luongMuaGoc = 0.0,
            tamNhienXaGoc = 14.0
        )

        // Đổ bản ghi mới vào danh sách bằng cách cộng mảng
        _danhSachThanhPho.value = _danhSachThanhPho.value + thanhPhoMoi
        _tuKhoaTimKiem.value = "" // Làm sạch ô nhập liệu văn bản sau khi thêm thành công
        _loiNhapLieu.value = null
    }

    /**
     * CHỨC NĂNG XÓA (DELETE TRONG CRUD): Nhận lệnh xóa từ nút bấm ở Trang Sửa
     */
    fun hanhDongXoaThanhPho(idCanXoa: Int) {
        // Dùng bộ lọc của Kotlin để lọc bỏ thành phố mang ID cần xóa ra khỏi danh sách ngoài Trang Chủ
        _danhSachThanhPho.value = _danhSachThanhPho.value.filter { it.maId != idCanXoa }

        // Nếu thành phố đang xóa trùng với thành phố đang được mở xem chi tiết thì giải phóng tiêu điểm
        if (_thanhPhoDuocChon.value?.maId == idCanXoa) {
            _thanhPhoDuocChon.value = null
        }
    }

    /**
     * CHỨC NĂNG CẬP NHẬT ĐƠN VỊ ĐO LƯỜNG (UPDATE TRONG CRUD): Nhận cấu hình hệ thống từ Trang Sửa
     */
    fun hanhDongCapNhatDonVi(gioMoi: String, muaMoi: String, khoangCachMoi: String) {
        _donViHienTai.value = DonViDoLuong(gioMoi, muaMoi, khoangCachMoi)
    }

    /**
     * HÀM GHI NHẬN TIÊU ĐIỂM XEM CHI TIẾT
     */
    fun hanhDongChonThanhPhoXemChiTiet(thanhPho: ThoiTietThanhPho) {
        _thanhPhoDuocChon.value = thanhPho
    }

    /**
     * LOGIC THỐNG KÊ KOTLIN: Đếm tổng số lượng bản ghi thành phố hiện tại đang có trong kho dữ liệu
     */
    fun layTongSoThanhPhoThongKe(): Int {
        return _danhSachThanhPho.value.size
    }
}