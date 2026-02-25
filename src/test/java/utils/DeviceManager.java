package utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class DeviceManager {

    public static String getConnectedDevice() {
        List<String> devices = new ArrayList<>();

        try {
            Process process = Runtime.getRuntime().exec("adb devices");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {

                if (line.endsWith("device") && !line.startsWith("List")) {
                    String deviceId = line.split("\\s+")[0];
                    devices.add(deviceId);
                }
            }

            reader.close();
            process.waitFor();

        } catch (Exception e) {
            throw new RuntimeException("Failed to read adb devices", e);
        }

        if (devices.isEmpty()) {
            throw new RuntimeException("No connected devices found!");
        }

        System.out.println("Using device: " + devices.get(0));
        return devices.get(0);
    }
}