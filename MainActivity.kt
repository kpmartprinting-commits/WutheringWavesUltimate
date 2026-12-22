package com.kpprinting.wwultimate

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 7, 19)
    private val panel = Color.rgb(25, 19, 42)
    private val purple = Color.rgb(181, 108, 255)
    private val white = Color.rgb(245, 240, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(22, 28, 22, 28) }
        scroll.addView(root)

        val brand = TextView(this).apply {
            text = "WUTHERING WAVES\nULTIMATE COMPANION"
            setTextColor(white); textSize = 25f; typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER; setPadding(8, 18, 8, 8)
        }
        root.addView(brand)
        val sub = TextView(this).apply { text = "ANDROID EDITION  •  VERSION 1.0"; setTextColor(purple); textSize = 11f; gravity = Gravity.CENTER; setPadding(0, 0, 0, 22) }
        root.addView(sub)
        addSection(root, "MOD MENU • SIMULATOR", "Fitur berikut hanya simulasi antarmuka/panduan. Tidak mengubah game atau memberi cheat online.")
        listOf(
            "Damage Boost" to "Simulasi kalkulator damage dan rekomendasi statistik.",
            "One Hit Kill" to "Panduan rotasi burst untuk memaksimalkan damage.",
            "Stamina Manager" to "Tips efisiensi Waveplate dan aktivitas harian.",
            "ESP / Enemy Radar" to "Radar latihan berbasis panduan; bukan pelacak game.",
            "Build Optimizer" to "Panduan senjata, echo, main stat, dan substat.",
            "Combo Guide" to "Panduan urutan serangan dan koordinasi karakter."
        ).forEach { (name, desc) -> addToggleCard(root, name, desc) }
        addSection(root, "TOOLS & GUIDES", "Pilih panduan untuk melihat ringkasan.")
        listOf("Character Guide", "Echo & Weapon Guide", "Daily Checklist", "Beginner Tips", "Advanced Combat Tips").forEach { label ->
            val b = Button(this).apply { text = label; setTextColor(white); setBackgroundColor(panel); isAllCaps = false }
            b.setOnClickListener { showInfo(label) }
            val lp = LinearLayout.LayoutParams(-1, -2); lp.setMargins(0, 5, 0, 5); root.addView(b, lp)
        }
        val footer = TextView(this).apply {
            text = "SAFE COMPANION APP\nTidak meminta login, password, atau akses ke data game."
            setTextColor(Color.LTGRAY); textSize = 11f; gravity = Gravity.CENTER; setPadding(0, 24, 0, 8)
        }
        root.addView(footer)
        setContentView(scroll)
    }

    private fun addSection(root: LinearLayout, title: String, desc: String) {
        val t = TextView(this).apply { text = title; setTextColor(purple); textSize = 14f; typeface = Typeface.DEFAULT_BOLD; setPadding(0, 18, 0, 5) }
        val d = TextView(this).apply { text = desc; setTextColor(Color.LTGRAY); textSize = 12f; setPadding(0, 0, 0, 10) }
        root.addView(t); root.addView(d)
    }

    private fun addToggleCard(root: LinearLayout, name: String, desc: String) {
        val card = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(14, 10, 14, 10); setBackgroundColor(panel) }
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val title = TextView(this).apply { text = name; setTextColor(white); textSize = 15f; typeface = Typeface.DEFAULT_BOLD }
        row.addView(title, LinearLayout.LayoutParams(0, -2, 1f))
        val sw = Switch(this).apply { text = "SIM"; setTextColor(purple); isChecked = false }
        row.addView(sw)
        val detail = TextView(this).apply { text = desc; setTextColor(Color.LTGRAY); textSize = 11f; setPadding(0, 5, 0, 0) }
        card.addView(row); card.addView(detail)
        sw.setOnCheckedChangeListener { _, checked ->
            Toast.makeText(this, if (checked) "$name: mode simulasi aktif" else "$name: nonaktif", Toast.LENGTH_SHORT).show()
        }
        val lp = LinearLayout.LayoutParams(-1, -2); lp.setMargins(0, 5, 0, 5); root.addView(card, lp)
    }

    private fun showInfo(title: String) {
        val msg = when (title) {
            "Character Guide" -> "Bangun tim dengan memperhatikan role DPS, Sub-DPS, dan Support. Sesuaikan elemen, kebutuhan energi, serta sinergi Outro Skill."
            "Echo & Weapon Guide" -> "Prioritaskan senjata yang cocok dengan scaling karakter. Pilih main stat Echo sesuai role, lalu optimalkan Crit Rate, Crit DMG, dan stat yang relevan."
            "Daily Checklist" -> "Periksa aktivitas harian, klaim hadiah, gunakan Waveplate, selesaikan event aktif, dan tingkatkan karakter secara bertahap."
            "Beginner Tips" -> "Pelajari dodge counter, intro/outro, forte circuit, dan timing liberation. Simpan resource untuk karakter yang benar-benar akan digunakan."
            else -> "Latih rotasi tim, manfaatkan parry pada serangan yang bisa ditangkis, kelola energi Resonance Liberation, dan sesuaikan rotasi dengan cooldown."
        }
        android.app.AlertDialog.Builder(this).setTitle(title).setMessage(msg).setPositiveButton("TUTUP", null).show()
    }
}
