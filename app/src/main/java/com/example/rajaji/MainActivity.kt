package com.example.rajaji

import android.content.Intent
import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity

import com.denzcoskun.imageslider.constants.ScaleTypes
import com.denzcoskun.imageslider.models.SlideModel
import com.example.rajaji.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val imageList = ArrayList<SlideModel>()
        imageList.add(SlideModel(R.drawable.banner1, ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.birthday, ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.banner5, ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.banner6, ScaleTypes.FIT))

        imageList.add(SlideModel(R.drawable.dhol, ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.banner1, ScaleTypes.FIT))
        val imageSlider = binding.imageSlider
        imageSlider.setImageList(imageList)
        imageSlider.setImageList(imageList, ScaleTypes.FIT)
        binding.djband.setOnClickListener {
            val intent = Intent(this,band::class.java)
            startActivity(intent)
        }
        binding.Singer.setOnClickListener {
            val intent = Intent(this, Singeer::class.java)
            startActivity(intent)
        }
        binding.Dancer.setOnClickListener {
            val intent = Intent(this, Daancer::class.java)
            startActivity(intent)
        }
        binding.decoration.setOnClickListener {
            val intent = Intent(this, Decoration::class.java)
            startActivity(intent)
        }
        binding.Hotel.setOnClickListener {
            val intent = Intent(this, Hotel::class.java)
            startActivity(intent)
        }
        binding.tent.setOnClickListener {
            val intent = Intent(this, Carpet::class.java)
            startActivity(intent)
        }
        binding.resturent.setOnClickListener {
            val intent = Intent(this, Resturent::class.java)
            startActivity(intent)
        }
        binding.cook.setOnClickListener {
            val intent = Intent(this, Cook::class.java)
            startActivity(intent)
        }
        binding.bar.setOnClickListener {
            val intent = Intent(this, Bar::class.java)
            startActivity(intent)
        }
        binding.bridemakeup.setOnClickListener {
            val intent = Intent(this, Bmakeup::class.java)
            startActivity(intent)
        }
        binding.photographer.setOnClickListener {
            val intent = Intent(this, PhotographerActivity::class.java)
            startActivity(intent)
        }
        binding.GMakeup.setOnClickListener {
            val intent = Intent(this, Groom::class.java)
            startActivity(intent)
        }
binding.imageButton.setOnClickListener{
    val intent=Intent(this,MainActivity2::class.java)
    startActivity(intent)
}

    }
}