package com.example.mytimer

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mytimer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private lateinit var mediaPlay: MediaPlayer

    private var takeSeconds = "00"
    private var takeMinutes = "00"
    private var takeHour = "00"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel: TimerViewModel by viewModels()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mediaPlay = MediaPlayer.create(this,R.raw.music_seconds)

        viewModel.seconds.observe(this) {s ->
            takeSeconds = if (s < 10) "0$s" else s.toString()
            mediaPlay.start()
            binding.tvTimer.text = takeHour + ":" + takeMinutes + ":" + takeSeconds
        }

        viewModel.minutes.observe(this) {m ->
            takeMinutes = if (m < 10) "0$m" else m.toString()
            binding.tvTimer.text = takeHour + ":" + takeMinutes + ":" + takeSeconds
        }

        viewModel.hour.observe(this) {h ->
            takeHour = if (h < 10) "0$h" else h.toString()
            binding.tvTimer.text = takeHour + ":" + takeMinutes + ":" + takeSeconds
        }

        binding.tvTimer.text = takeHour + ":" + takeMinutes + ":" + takeSeconds

        binding.btnStart.setOnClickListener {
            viewModel.timerStart()
        }

        binding.btnStop.setOnClickListener {
            viewModel.timerStop()
        }

    }
}