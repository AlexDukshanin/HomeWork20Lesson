import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework20lesson.databinding.ItemLayoutBinding

class MyAdapter : RecyclerView.Adapter<MyAdapter.ViewHolder>() {

    private val items = mutableListOf<String>()

    class ViewHolder(val binding: ItemLayoutBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.textView.text = items[position]
    }

    override fun getItemCount() = items.size

    fun addItem(text: String) {
        items.add(text)
        notifyItemInserted(items.size - 1)
    }

    fun isEmpty() = items.isEmpty()
}