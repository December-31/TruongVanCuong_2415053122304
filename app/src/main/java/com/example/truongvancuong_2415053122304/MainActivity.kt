package com.example.truongvancuong_2415053122304

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.truongvancuong_2415053122304.databinding.ActivityMainBinding
import com.example.truongvancuong_2415053122304.model.VatTu
import com.example.truongvancuong_2415053122304.model.QuyTacVatTu_2304
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.truongvancuong_2415053122304.model.chuanHoaTen_2304
import com.example.truongvancuong_2415053122304.model.vietTatTen_2304
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val ds = mutableListOf<VatTu>()
    private var soThuTu = 1
    private var maDangChon: String? = null
    private lateinit var adapter: VatTuAdapter
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = VatTuAdapter(ds) { v ->
            maDangChon = v.maVatTu_2304
            binding.txtDangChon.text = "Đang chọn: ${v.maVatTu_2304}"
            moDialog_2304(v.maVatTu_2304)
        }
        binding.rvVatTu.layoutManager = LinearLayoutManager(this)
        binding.rvVatTu.adapter = adapter
        binding.btnThem.setOnClickListener { themVatTu_2304() }
    }   private fun themVatTu_2304() {
        val ten = binding.edtTenVatTu.text.toString().chuanHoaTen_2304()
        if (ten.length !in 2..40) { binding.edtTenVatTu.error = "Tên 2-40 ký tự"; return }
        val sl = binding.edtTonDau.text.toString().trim().toIntOrNull()
        if (sl == null || sl !in 1..9) { binding.edtTonDau.error = "Tồn đầu từ 1 đến 9"; return }
        val nhom = QuyTacVatTu_2304.phanLoai_2304(sl)
        if (nhom == "Không hợp lệ") { binding.edtTonDau.error = "Không hợp lệ"; return }
        val ma = QuyTacVatTu_2304.taoMaVatTu_2304(soThuTu++)
        ds.add(VatTu(ma, ten, sl, ten.vietTatTen_2304(), nhom))
        adapter.notifyItemInserted(ds.size - 1)
        binding.edtTenVatTu.text.clear(); binding.edtTonDau.text.clear()
        binding.edtTenVatTu.error = null; binding.edtTonDau.error = null
    }
    private fun moDialog_2304(ma: String) {
        val v = ds.firstOrNull { it.maVatTu_2304 == ma } ?: return
        AlertDialog.Builder(this).setTitle("Chi tiết vật tư")
            .setMessage("Mã: ${v.maVatTu_2304}\nTên: ${v.tenVatTu_2304}\nTồn đầu: ${v.tonDau_2304}\n" +
                    "Viết tắt: ${v.tenVietTat_2304}\nNhóm: ${v.nhomPhanLoai_2304}")
            .setPositiveButton("Đóng", null).show()
    }
}