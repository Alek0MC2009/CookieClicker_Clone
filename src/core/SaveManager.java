package core;

import org.ini4j.Wini;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;

public class SaveManager {
    private Wini ini;
    private File file; // No IntelliJ, no lo convertiré a variable local

    public SaveManager(String savePath) throws IOException {
        file = new File(savePath);

        if (!file.exists()) {
            file.createNewFile();
        }

        ini = new Wini(file);

        if (ini == null) {
            throw new IllegalStateException("The save file can't be loaded: " + savePath);
        }
    }

    // --------------------
    //        SET
    // --------------------
    public void setString(String section, String key, String value) {
        ini.put(section, key, value);
        Guardar();
    }

    public void setBigNumber(String section, String key, BigDecimal value) {
        ini.put(section, key, value.toPlainString());
        Guardar();
    }

    public void setInt(String section, String key, int value) {
        ini.put(section, key, value);
        Guardar();
    }

    public void setBool(String section, String key, Boolean value) {
        ini.put(section, key, value);
        Guardar();
    }

    // --------------------
    //        GET
    // --------------------
    public String getString(String section, String key, String defaultValue) {
        String value = ini.get(section, key, String.class);
        return value != null ? value : defaultValue;
    }

    public int getInt(String section, String key, int defaultValue) {
        try {
            return ini.get(section, key, Integer.class);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public double getDouble(String section, String key, double defaultValue) {
        try {
            return ini.get(section, key, Double.class);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public BigDecimal getBigDecimal(String section, String key, BigDecimal defaultValue) {
        try {
            String value = ini.get(section, key, String.class);
            return value != null ? new BigDecimal(value) : defaultValue;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public boolean getBool(String section, String key, boolean defaultValue) {
        try {
            return ini.get(section, key, Boolean.class);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public File getFile() {
        return file;
    }

    // --------------------
    //       SAVE
    // --------------------
    private void Guardar() {
        try {
            ini.store();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
