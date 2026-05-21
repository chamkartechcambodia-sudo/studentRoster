package com.stepitacademy.studentroster

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * Adapter is the bridge between the Student list (data) and the RecyclerView (UI).
 *
 * Three required overrides:
 *   1. onCreateViewHolder — inflate item_student.xml when RecyclerView needs a NEW row view
 *   2. onBindViewHolder   — bind data into a (possibly recycled) row view
 *   3. getItemCount       — total number of rows
 *
 * The `onItemClick` parameter is a Kotlin lambda — a function passed as a value.
 * The caller (MainActivity) decides what to do when a row is clicked; the adapter
 * only knows "tell whoever cares that THIS student was tapped".
 */
class StudentAdapter(
    private val students: List<Student>,
    private val onItemClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    /**
     * `inner class` lets the ViewHolder access the adapter's properties directly
     * (students, onItemClick) without having to pass them as constructor arguments.
     */
    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAvatar: TextView = itemView.findViewById(R.id.tvAvatar)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvId: TextView = itemView.findViewById(R.id.tvId)
        val tvMail: TextView = itemView.findViewById(R.id.textMail)

        init {
            // Attach the click listener ONCE here, not inside onBindViewHolder.
            // Reason: this ViewHolder will be reused for many rows during scroll;
            // re-attaching a listener every bind wastes allocations.
            //
            // We use bindingAdapterPosition (not the bind-time position) so the
            // listener always reads the CURRENT position at click time — important
            // for cases where the list changed since the row was bound.
            itemView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(students[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.tvName.text = student.name
        holder.tvId.text = student.id
        holder.tvMail.text = student.email

        // M2: avatar = first letter of the name, uppercased.
        //     firstOrNull() guards against an empty name string.
        holder.tvAvatar.text = student.name.firstOrNull()?.uppercase() ?: "?"

        // M2 (bonus): a stable color per student, picked from a small palette.
        //     Using backgroundTintList (not setTint on the shared drawable) avoids
        //     mutating the drawable that every row reuses.
      //  val color = AVATAR_COLORS[student.name.hashCode().mod(AVATAR_COLORS.size)]
      //  holder.tvAvatar.backgroundTintList = ColorStateList.valueOf(color)
    }

    override fun getItemCount(): Int = students.size

    companion object {
        private val AVATAR_COLORS = listOf(
            0xFF1976D2.toInt(), // blue
            0xFF388E3C.toInt(), // green
            0xFFD32F2F.toInt(), // red
            0xFF7B1FA2.toInt(), // purple
            0xFFF57C00.toInt(), // orange
            0xFF00796B.toInt()  // teal
        )
    }
}
