package com.example.truongvancuong_2415053122304
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.truongvancuong_2415053122304.model.VatTu
import com.example.truongvancuong_2415053122304.databinding.ItemVatTuBinding
class VatTuAdapter(
    private val ds: List<VatTu>,
    private val onClick: (VatTu) -> Unit
) : RecyclerView.Adapter<VatTuAdapter.VH>() {

    class VH(val b: ItemVatTuBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemVatTuBinding.inflate(LayoutInflater.from(p.context), p, false))
    override fun getItemCount() = ds.size

    override fun onBindViewHolder(h: VH, i: Int) {
        val v = ds[i]
        h.b.txtDong.text = "${v.maVatTu_2304} · ${v.tenVatTu_2304} · tồn đầu ${v.tonDau_2304}"
        h.b.root.setOnClickListener { onClick(v) }
    }
}