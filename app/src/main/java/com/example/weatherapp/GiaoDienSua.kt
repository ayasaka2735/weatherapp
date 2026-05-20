package com.example.weatherapp.ui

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
 * GIAO DIỆN TRANG SỬA DANH SÁCH VÀ TÙY CHỈNH CẤU HÌNH ĐƠN VỊ ĐO LƯỜNG RIÊNG BIỆT
 */
@Composable
fun GiaoDienSua(
    viewModel: CapNhatDuLieuLenGUI,
    hanhDongQuayLai: () -> Unit
) {
    val danhSachSuaXoa = viewModel.danhSachThanhPho.value
    val donViDangCauHinh = viewModel.donViHienTai.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Cấu Hình Hệ Thống & Sửa Danh Sách", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Tùy Biến Hệ Đơn Vị Đo Lường", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)

                // 1. HÀNG BẤM CHỌN ĐƠN VỊ TỐC ĐỘ GIÓ
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Đơn vị tốc độ gió:")
                    Row {
                        Button(
                            onClick = { viewModel.hanhDongCapNhatDonVi("km/h", donViDangCauHinh.donViLuongMua, donViDangCauHinh.donViKhoangCach) },
                            colors = ButtonDefaults.buttonColors(containerColor = if (donViDangCauHinh.donViGio == "km/h") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary)
                        ) { Text("km/h") }
                        Spacer(modifier = Modifier.width(4.dp))
                        Button(
                            onClick = { viewModel.hanhDongCapNhatDonVi("m/s", donViDangCauHinh.donViLuongMua, donViDangCauHinh.donViKhoangCach) },
                            colors = ButtonDefaults.buttonColors(containerColor = if (donViDangCauHinh.donViGio == "m/s") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary)
                        ) { Text("m/s") }
                    }
                }

                // 2. HÀNG BẤM CHỌN ĐƠN VỊ LƯỢNG MƯA
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Đơn vị lượng mưa:")
                    Row {
                        Button(
                            onClick = { viewModel.hanhDongCapNhatDonVi(donViDangCauHinh.donViGio, "mm", donViDangCauHinh.donViKhoangCach) },
                            colors = ButtonDefaults.buttonColors(containerColor = if (donViDangCauHinh.donViLuongMua == "mm") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary)
                        ) { Text("mm") }
                        Spacer(modifier = Modifier.width(4.dp))

                        // 🔥 ĐOẠN NÀY ĐÃ ĐƯỢC SỬA LỖI: Bỏ chữ 'donViDangChu =' để truyền tham số vị trí chuẩn xác tỉ mỉ 🔥
                        Button(
                            onClick = { viewModel.hanhDongCapNhatDonVi(donViDangCauHinh.donViGio, "inch", donViDangCauHinh.donViKhoangCach) },
                            colors = ButtonDefaults.buttonColors(containerColor = if (donViDangCauHinh.donViLuongMua == "inch") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary)
                        ) { Text("inch") }
                    }
                }

                // 3. HÀNG BẤM CHỌN ĐƠN VỊ KHOẢNG CÁCH TẦM NHÌN
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Đơn vị khoảng cách:")
                    Row {
                        Button(
                            onClick = { viewModel.hanhDongCapNhatDonVi(donViDangCauHinh.donViGio, donViDangCauHinh.donViLuongMua, "km") },
                            colors = ButtonDefaults.buttonColors(containerColor = if (donViDangCauHinh.donViKhoangCach == "km") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary)
                        ) { Text("km") }
                        Spacer(modifier = Modifier.width(4.dp))
                        Button(
                            onClick = { viewModel.hanhDongCapNhatDonVi(donViDangCauHinh.donViGio, donViDangCauHinh.donViLuongMua, "dặm") },
                            colors = ButtonDefaults.buttonColors(containerColor = if (donViDangCauHinh.donViKhoangCach == "dặm") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary)
                        ) { Text("dặm") }
                    }
                }
            }
        }

        Text(text = "Quản Lý Xóa Thành Phố Khỏi Hàng", fontWeight = FontWeight.SemiBold, fontSize = 16.sp, modifier = Modifier.padding(bottom = 8.dp))

        LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(danhSachSuaXoa) { thanhPho ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = thanhPho.tenThanhPho, fontSize = 18.sp, fontWeight = FontWeight.Medium)
                        Button(
                            onClick = { viewModel.hanhDongXoaThanhPho(thanhPho.maId) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                        ) {
                            Text("Xóa 🗑️", fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        Button(
            onClick = hanhDongQuayLai,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Hoàn Tất & Lưu")
        }
    }
}