package com.example.i230786

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class myaccount : AppCompatActivity() {
    private lateinit var postList: ArrayList<Post>
    private lateinit var adapter: FirebasePostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_myaccount)

        val homepg = findViewById<ImageButton>(R.id.homebtn)
        val explorepg = findViewById<ImageButton>(R.id.searchbtn)
        val newpostpg = findViewById<ImageButton>(R.id.newpostbtn)
        val notifpg = findViewById<ImageButton>(R.id.notifbtn)
        val hlpage = findViewById<de.hdodenhof.circleimageview.CircleImageView>(R.id.hl1)
        val storypg = findViewById<de.hdodenhof.circleimageview.CircleImageView>(R.id.profile_pic)
        val editpg = findViewById<ImageView>(R.id.editprofilebtn)

        val recyclerView = findViewById<RecyclerView>(R.id.posts)
        postList = ArrayList()
        adapter = FirebasePostAdapter(postList)
        recyclerView.layoutManager = GridLayoutManager(this, 3)
        recyclerView.adapter = adapter

        loadPosts()



        homepg.setOnClickListener {
            startActivity(Intent(this, home::class.java))
            finish()
        }

        explorepg.setOnClickListener {
            startActivity(Intent(this, explore::class.java))
        }

        newpostpg.setOnClickListener {
            startActivity(Intent(this, createpost::class.java))
        }

        notifpg.setOnClickListener {
            startActivity(Intent(this, followingnotif::class.java))
        }

        hlpage.setOnClickListener {
            startActivity(Intent(this, highlight::class.java))
        }

        storypg.setOnClickListener {
            startActivity(Intent(this, mystory::class.java))
        }

        editpg.setOnClickListener {
            startActivity(Intent(this, editprofile::class.java))
        }
    }

    private fun loadPosts() {
        val databaseRef = FirebaseDatabase.getInstance().getReference("posts")
        databaseRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                postList.clear()
                for (postSnapshot in snapshot.children) {
                    val imageBase64 = postSnapshot.child("imageBase64").getValue(String::class.java)
                    if (imageBase64 != null) {
                        postList.add(Post(imageBase64))
                    }
                }
                postList.reverse()
                adapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

}
