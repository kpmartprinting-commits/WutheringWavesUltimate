WUTHERING WAVES ULTIMATE COMPANION - ANDROID PROJECT

Project Android native berisi dashboard simulasi, character/build guides, combo tips, dan daily checklist.

PENTING:
- Ini bukan cheat yang memodifikasi Wuthering Waves.
- Tombol SIM hanya mengubah status tampilan dan memberi notifikasi.
- Tidak ada injeksi kode, memory editing, bypass anti-cheat, ESP game, unlimited stamina, atau one-hit-kill sungguhan.

CARA MEMBUAT APK OTOMATIS (GRATIS) MELALUI GITHUB:
1. Ekstrak ZIP ini di komputer.
2. Buka https://github.com dan login/buat akun.
3. Buat repository baru (misalnya WutheringWavesUltimate). Pilih Public atau Private.
4. Upload SEMUA ISI folder WutheringWavesUltimate ke repository (termasuk folder tersembunyi .github).
   Pastikan settings.gradle dan build.gradle berada di root repository, bukan di dalam folder bertingkat tambahan.
5. Buka tab Actions pada repository. Jika diminta, aktifkan GitHub Actions.
6. Workflow "Build Android APK" akan berjalan otomatis setelah push. Bisa juga pilih workflow tersebut lalu clique Run workflow.
7. Buka hasil workflow yang selesai (hijau), lalu bagian Artifacts.
8. Download artifact bernama WutheringWavesUltimate-APK. Ekstrak ZIP artifact untuk memperoleh app-debug.apk.
9. Kirim app-debug.apk ke HP Android, buka file tersebut, dan izinkan instalasi dari sumber ini jika Android memintanya.

CATATAN BUILD:
- Workflow memakai Java 17 dan Gradle 8.9.
- APK yang dihasilkan adalah debug APK untuk instalasi/pengujian, bukan rilis Play Store.
- Jika GitHub Actions gagal, buka log job Build Android APK dan periksa langkah yang berwarna merah.

CARA MANUAL DENGAN ANDROID STUDIO:
1. Buka folder project ini melalui File > Open.
2. Tunggu Gradle Sync selesai dan pastikan Android SDK Platform 35 terpasang.
3. Pilih Build > Build Bundle(s) / APK(s) > Build APK(s).
4. APK debug tersedia di app/build/outputs/apk/debug/app-debug.apk.

Minimum Android: Android 6.0 (API 23).
