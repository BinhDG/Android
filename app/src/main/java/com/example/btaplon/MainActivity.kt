
package com.example.btaplon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat // CẦN THÊM IMPORT NÀY
import com.example.btaplon.screen.ScreenNavigation
import com.example.btaplon.ui.theme.BtapLonTheme // CẦN THÊM IMPORT NÀY

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Bật chế độ Edge-to-Edge: KHIẾN ỨNG DỤNG VẼ RA SAU STATUS BAR VÀ NAVIGATION BAR
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            // SỬ DỤNG BTAPLONTHEME thay vì MaterialTheme
            BtapLonTheme {
                ScreenNavigation()
            }
        }
    }
}