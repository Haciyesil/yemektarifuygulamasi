package com.haco.vize_sinavi

import android.app.AlertDialog
import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class yemek : AppCompatActivity() {
    private lateinit var toolbar: Toolbar
    private lateinit var listViewMeals: ListView
    private val yemekListesi = mutableListOf<YemekModel>()
    private lateinit var adapter: ArrayAdapter<String>

    data class YemekModel(
        val ad: String,
        val malzemeler: String,
        val tarif: String
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.yemek)

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Yemek Listesi"

        listViewMeals = findViewById(R.id.listViewMeals)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf<String>())
        listViewMeals.adapter = adapter


        ornekYemekleriEkle()


        listViewMeals.setOnItemClickListener { _, _, position, _ ->
            val secilenYemek = yemekListesi[position]
            val intent = Intent(this, yemek_detay::class.java)
            intent.putExtra("yemek_adi", secilenYemek.ad)
            intent.putExtra("malzemeler", secilenYemek.malzemeler)
            intent.putExtra("tarif", secilenYemek.tarif)
            startActivity(intent)
        }



    }

    private fun ornekYemekleriEkle() {
        // Örnek yemek 1: Karnıyarık
        yemekListesi.add(YemekModel(
            "Adiyaman (Besni) tava",
            "6 adet patlıcan\n250 gr kıyma\n2 adet soğan\n2 adet domates\n2 adet yeşil biber\n2 diş sarımsak\nTuz, karabiber\nSıvı yağ",
            "1. Önce soğan yeşil biber ,yemeklik sarımsak ,1 domates küp küp doğranıp sıvı yağ ve kuşbaşı et ,tuz ,karabiber tavanın en altına dizilerek karıştırılır.\n" +
                    "Onun üstüne küp küp doğranmış patlıcanlar eklenir.\n" +
                    "En üste de patlıcanların üstünü 2 parmak geçecek kadar küp küp doğranmış domates eklenir.\n" +
                    "Domateslerin üstüne tuz serpilir. Arada karıştırarak taş fırında 3 saat pişirilir."
        ))

        // Örnek yemek 2: Mercimek Çorbası
        yemekListesi.add(YemekModel(
            "Adıyaman Çiğköfte",
            "bulgur, isot, salça, soğan ve tuzdur.",
            "Soğan püresini, sarımsak püresini, salçaları ve bulguru 5 dakika boyunca kademe 4'te yoğurdum.\n" +
                    "Ardından zeytinyağı, nar ekşisi, limon suyu ve baharatları ilave ettim, ara ara spatula destekleyerek 5 dakika daha yoğurdum.\n" +
                    "Finalde buzları ekledim. ...\n" +
                    "Bol taze yeşillik ve limonla servis ettim."
        ))

        // Örnek yemek 3: İçli Köfte
        yemekListesi.add(YemekModel(
            "Adıyaman Hıtabı",
            "350-400 gram kavurma\n" +
                    "2 adet soğan\n" +
                    "3-4 diş sarımsak\n" +
                    "Çeyrek demet maydanoz\n" +
                    "Kırmızı toz biber\n" +
                    "Karabiber\n" +
                    "Kimyon\n" +
                    "Tuz",
            "İlk olarak ılık su maya ve toz şekeri karıştırıp 5 dk mayalandırın.\n" +
                    "Ardından hamur için tüm malzemeleri derince bir kaba ekleyip yoğurun.\n" +
                    "Üzerini kapatıp 1 saat dinlendirin.\n" +
                    "O sırada bir kenarda ince doğranmış soğan, sarımsak, maydonoz ve kavurmayı baharatlarla birlikte karıştırın. (baharatları damak zevkinize göre ekleyebilirsiniz).\n" +
                    "Hamurunuzdan mandalina büyüklüğünde parçalar koparıp 25-28 cm genişliğinde yuvarlak bir hamur açın.\n" +
                    "Hamurun yarısına hazırladığınız harcı ekleyin ve diğer ucuyla yarım daire olacak şekilde katlayın.\n" +
                    "Parmaklarınızla kenarları açılmasın diye bastırın.\n" +
                    "Önceden ısıtılmış tavada her yüzünü çevirerek ortalama 3-4 dk pişirin.\n" +
                    "Kavurmalı hitaplarınız yenmeye hazır."
        ))


        adapter.clear()
        yemekListesi.forEachIndexed { index, yemek ->
            adapter.add("${index + 1}. ${yemek.ad}")
        }
    }



    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_yemek_ekle -> {
                yemekEkleDialog()
                true
            }
            R.id.menu_oyun -> {
                val intent = Intent(this, oyun::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun yemekEkleDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.yemek_ekle)

        val window = dialog.window
        window?.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT)
        window?.setGravity(Gravity.CENTER)

        val editTextAd = dialog.findViewById<EditText>(R.id.editTextYemekAdi)
        val editTextMalzemeler = dialog.findViewById<EditText>(R.id.editTextMalzemeler)
        val editTextTarif = dialog.findViewById<EditText>(R.id.editTextTarif)
        val buttonIptal = dialog.findViewById<Button>(R.id.buttonIptal)
        val buttonKaydet = dialog.findViewById<Button>(R.id.buttonKaydet)

        buttonKaydet.setOnClickListener {
            val yemekAdi = editTextAd.text.toString()
            val malzemeler = editTextMalzemeler.text.toString()
            val tarif = editTextTarif.text.toString()

            if (yemekAdi.isNotEmpty() && malzemeler.isNotEmpty() && tarif.isNotEmpty()) {
                val yeniYemek = YemekModel(yemekAdi, malzemeler, tarif)
                yemekListesi.add(yeniYemek)
                adapter.add("${yemekListesi.size}. $yemekAdi")
                adapter.notifyDataSetChanged()

                dialog.dismiss()
                Toast.makeText(this, "Yemek eklendi", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Tüm alanları doldurun!", Toast.LENGTH_SHORT).show()
            }
        }

        buttonIptal.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }
}