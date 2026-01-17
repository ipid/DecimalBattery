package me.ipid.android.decimalbattery

import android.os.Bundle
import android.os.Handler
import android.util.Log
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import me.ipid.android.decimalbattery.databinding.ActivityMainBinding

private const val TAG = "MainActivity"

/**
 * The interval between battery updates（ms）。
 */
const val UPDATE_INTERVAL: Long = 500

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // A cached global handler that updates the battery on a regular basis
    val handler = Handler()

    // A globally unique Runnable for updating the battery
    val updater = this.BatteryUpdater()

    /**
     * Update the battery value and recursively update it again after the specified time.
     */
    inner class BatteryUpdater : Runnable {
        override fun run() {
            // Try lazy initialization, pop the box if it doesn't work
            val initSucceed = BatteryInfo.init(this@MainActivity)
            if (!initSucceed) {
                mustExitDialog()
                return
            }

            // Update the battery text
            val batteryStr = String.format(
                "%.2f%%",
                BatteryInfo.getBattery(
                    this@MainActivity,
                    2 * UPDATE_INTERVAL
                ) * 100.0
            )
            binding.textBattery.text = batteryStr

            // postDelayed is executed only once, so a recursive call is required
            handler.postDelayed(this, UPDATE_INTERVAL)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onStart() {
        super.onStart()

        // Update the battery immediately on resume
        Log.d(TAG, "onStart: 回到前台，开始更新电量")
        updater.run()
    }

    override fun onStop() {
        super.onStop()

        // Stop updating the battery after switching to the background
        Log.d(TAG, "onStop: 切入后台，删除电量更新 updater")
        handler.removeCallbacks(updater)
    }

    private fun mustExitDialog() {
        AlertDialog.Builder(this)
            .setTitle(resources.getString(R.string.app_name))
            .setMessage(resources.getString(R.string.dialog_unsupported))
            .setPositiveButton(resources.getString(R.string.dialog_button_ok)) { _, _ -> this.finish() }
            .setOnCancelListener { this.finish() }
            .setOnDismissListener { this.finish() }
            .show()
    }
}