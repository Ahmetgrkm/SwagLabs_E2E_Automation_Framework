package utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties prop = new Properties();

    static {
        try(InputStream input = new FileInputStream("src/test/resources/config.properties")) { //dosyayı açmamızı sağlar.
            prop.load(input); //prop nesnesine açılan dosyadaki tüm ayarları yükler
        }catch (Exception e) {
            e.printStackTrace();
            throw  new RuntimeException("config properties okunmadı"); //eğer okunmazsa testi çalıştırmanın bir manası yok program direk dursun.
        }
    }
    public static String get(String key) { //config properties içindeki ayarları almak için.
        return prop.getProperty(key);
    }
    public static int getInt(String key) {  //int değeri olan bekleme sürelerini almak için.
        return Integer.parseInt(prop.getProperty(key));
    }
}
