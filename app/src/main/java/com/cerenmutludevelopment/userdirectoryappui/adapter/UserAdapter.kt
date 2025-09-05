/**
 * @author Ceren Mutlu Development
 * @version 1.0
 */
package com.cerenmutludevelopment.userdirectoryappui.adapter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

// RecyclerView kütüphanesi
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

// Uygulama içi sınıf importları
import com.cerenmutludevelopment.userdirectoryappui.R
import com.cerenmutludevelopment.userdirectoryappui.model.User

class UserAdapter(
    /** Kullanıcı tıklandığında çağrılacak callback fonksiyonu */
    private val onUserClick: (User) -> Unit
) : ListAdapter<User, UserAdapter.UserViewHolder>(UserDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)

        return UserViewHolder(view, onUserClick)
    }
    

      /* ViewHolder'ı belirli pozisyondaki veri ile bağlayan metod */

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {

        holder.bind(getItem(position))
    }

    class UserViewHolder(

        itemView: View,
        private val onUserClick: (User) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {
        

        /** Kullanıcı avatarını (ilk harf) gösteren TextView */
        private val avatarTextView: TextView = itemView.findViewById(R.id.avatarTextView)
        private val nameTextView: TextView = itemView.findViewById(R.id.nameTextView)
        private val emailTextView: TextView = itemView.findViewById(R.id.emailTextView)
        private val phoneTextView: TextView = itemView.findViewById(R.id.phoneTextView)


        fun bind(user: User) {
            // Avatar için kullanıcı adının ilk harfini al (büyük harf olarak)
            avatarTextView.text = user.name.firstOrNull()?.toString()?.uppercase() ?: "?"
            
            // Kullanıcı bilgilerini ilgili TextView'lara ata
            nameTextView.text = user.name
            emailTextView.text = user.email
            phoneTextView.text = user.phone

            itemView.setOnClickListener {
                onUserClick(user)
            }
        }
    }
    
    /**
     * Liste güncellemelerinde performans optimizasyonu sağlar
     * Hangi öğelerin değiştiğini belirleyerek sadece gerekli güncellemeleri yapar
     */
    private class UserDiffCallback : DiffUtil.ItemCallback<User>() {
        

        override fun areItemsTheSame(oldItem: User, newItem: User): Boolean {

            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: User, newItem: User): Boolean {

            return oldItem == newItem
        }
    }
}