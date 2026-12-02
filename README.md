# İsn Academy — Android

İsn Academy, gönderilen marka logosunu kullanan ve İngilizce A1 başlangıç alıştırmaları içeren özgün bir Android uygulama prototipidir. Dersler, XP puanı ve tamamlanan ders bilgisi cihazda saklanır. İnternet bağlantısı ve hesap oluşturma gerektirmez.

## Debug APK nasıl alınır?

Bu proje GitHub Actions ile debug APK oluşturacak şekilde ayarlanmıştır. Bu oturumda GitHub hesabınıza bağlı bir connector etkin olmadığından depoyu hesabınıza ben yükleyemiyorum. Klasörü GitHub’a kendiniz yükleyin veya GitHub connector’ını etkinleştirdikten sonra yeniden paylaşın.

1. GitHub’da **New repository** ile `isn-academy-android` adında bir depo oluşturun. İlk yüklemede boş depo seçmek kolaydır.
2. Bu proje klasöründeki dosyaları depoya yükleyin. Bilgisayarınızda Git varsa proje klasöründe şu komutları kullanın (remote adresini kendi deponuzun adresiyle değiştirin):

   ```bash
   git init -b main
   git add .
   git commit -m "Create Is Academy Android app"
   git remote add origin https://github.com/KULLANICI_ADINIZ/isn-academy-android.git
   git push -u origin main
   ```

3. GitHub deposunda **Actions → Build Android debug APK → Run workflow** seçin. `main` dalına yapılan push da otomatik derlemeyi başlatır.
4. Derleme yeşil tikle bitince ilgili workflow çalıştırmasını açın. Sayfanın altındaki **Artifacts → isn-academy-debug-apk** bağlantısından ZIP’i indirin; içindeki dosya `app-debug.apk` olacaktır.
5. APK’yi Android telefona aktarın ve açın. Telefon, tarayıcı/dosya yöneticisi için “Bu kaynaktan yüklemeye izin ver” onayı isteyebilir.

Artifact’lar workflow başına 30 gün saklanır. Bu, Play Store’a yayın için imzalanmış bir release APK değil; test ve doğrudan cihaza kurulum için Android’in debug anahtarıyla üretilen APK’dır.

## Yerelde derleme

Android SDK, JDK 17 ve Gradle 8.9 kurulu bir ortamda proje kökünden:

```bash
gradle assembleDebug
```

Çıktı: `app/build/outputs/apk/debug/app-debug.apk`.

## Kapsam

- İsn Academy adı ve kullanıcı tarafından sağlanan logo
- İngilizce A1 için 6 kısa, etkileşimli çoktan seçmeli alıştırma
- XP, seri göstergesi, ders ilerlemesi ve kilitli sonraki dersler
- XP ve tamamlanan derslerin Android cihazda yerel saklanması
- GitHub Actions ile tekrarlanabilir debug APK derlemesi

Bu bir başlangıç prototipidir. Gerçek hesap senkronizasyonu, çoklu dil kursları, konuşma tanıma ve yönetim paneli içermez.
