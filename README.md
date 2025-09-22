# ProfilApp_235150201111079_AuliaHaq

## Penjelasan Kode
Project ini menampilkan profil mahasiswa menggunakan Jetpack Compose.  
- `ProfileCard()` adalah komponen utama yang menampilkan foto profil, nama, NIM, serta deskripsi dalam sebuah `Column`.  
- `ProfileImage()` menampilkan gambar profil berbentuk lingkaran dengan border.  
- `FollowButton()` menggunakan state `remember { mutableStateOf() }` untuk mengatur teks tombol antara "Follow" dan "Unfollow".  
- `ProfilePreview()` digunakan untuk melihat preview tampilan di Android Studio.  
- Semua UI ditulis langsung dengan Compose tanpa menggunakan XML layout tradisional.

## Analisis Singkat
Jetpack Compose lebih unggul dibandingkan XML layout karena:  
- **Lebih ringkas**: UI ditulis dalam kode Kotlin, tidak perlu `findViewById`.  
- **Deklaratif & Reaktif**: Perubahan state langsung memicu update tampilan tanpa pemanggilan manual.  
- **Mudah dipelihara**: Komponen UI dibagi ke dalam fungsi kecil (Composable) yang mudah digunakan ulang.  
- **Preview cepat**: Perubahan layout bisa langsung dilihat di Android Studio tanpa run ulang aplikasi.
