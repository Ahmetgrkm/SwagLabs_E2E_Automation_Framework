# Cucumber-Selenium-TestNG Framework

Bu proje, **Cucumber, Selenium ve TestNG** kullanılarak hazırlanmış bir **otomasyon test frameworküdür**. Amacı, web uygulamalarını **BDD (Behavior Driven Development) yaklaşımıyla** test etmek ve test otomasyonunu **modüler, okunabilir ve sürdürülebilir** hale getirmektir.

Bu proje hem öğrenme amaçlıdır hem de GitHub portföyü için kullanılabilir.

---

## 🔹 Özellikler

- **BDD ile Testler:** Test senaryoları `.feature` dosyalarında doğal dilde yazılır.
- **Selenium WebDriver:** Web sayfalarında gerçek kullanıcı hareketlerini simüle eder.
- **TestNG ile Çalıştırma:** Paralel testler, test gruplamaları ve raporlama.
- **Page Object Model (POM):** Kod tekrarı minimize edilir, bakım kolaylaşır.
- **Cucumber Hooks:** Test öncesi ve sonrası setup/teardown işlemleri.
- **Maven Projesi:** Bağımlılıklar otomatik yönetilir.

---

## 🔹 Proje Yapısı

cucumber-selenium-testng/
├── src/
│ ├── main/java/
│ │ └── pages/ ← Page Object sınıfları
│ └── test/
│ ├── java/
│ │ └── stepdefs/ ← Step Definition sınıfları
│ └── resources/
│ ├── features/ ← .feature dosyaları
│ └── testng.xml ← TestNG suite dosyası
├── pom.xml ← Maven bağımlılık ve proje ayarları
├── README.md ← Bu dosya
└── .github/workflows/ci.yml ← CI/CD pipeline (GitHub Actions)


---

## 🔹 Kurulum ve Çalıştırma

1. Projeyi klonlayın:

```
git clone https://github.com/kullaniciadi/cucumber-selenium-testng.git
cd cucumber-selenium-testng 
```
2.Maven bağımlılıklarını indir:
```
mvn clean install
```
3.Testleri TestNG ile çalıştır:
```
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```
4.Alternatif:
```
Alternatif olarak IntelliJ IDEA’da testng.xml dosyasını sağ tıklayıp Run diyebilirsiniz.
```
## 🔹Kullanılan Kütüphaneler

Selenium Java: WebDriver ile tarayıcı otomasyonu

Cucumber Java: BDD destekli test yazımı

Cucumber TestNG: TestNG ile Cucumber entegrasyonu

WebDriverManager: Driver yönetimini otomatikleştirir

SLF4J: Logger için (isteğe bağlı)

