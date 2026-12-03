package com.example.truongvancuong_2415053122304.model

data class VatTu(
    val maVatTu_2304: String,
    val tenVatTu_2304: String,
    val tonDau_2304: Int,
    val tenVietTat_2304: String,
    val nhomPhanLoai_2304: String
)
fun String.chuanHoaTen_2304(): String = this.trim()

fun String.vietTatTen_2304(): String =
    this.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        .joinToString("") { it.first().uppercase() }
object QuyTacVatTu_2304 {
    fun taoMaVatTu_2304(soThuTu: Int): String = "VT$soThuTu"
    fun phanLoai_2304(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Tồn ít"
        in 4..6 -> "Tồn vừa"
        in 7..9 -> "Tồn nhiều"
        else -> "Không hợp lệ"
    }
}