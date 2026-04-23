public class MainApp {
    public static void main(String[] args) {
        // UPCASTING: Menyimpan objek SmartLamp ke dalam tipe SmartDevice
        SmartDevice perangkat = new SmartLamp("192.168.1.100");
        
        System.out.println("--- Sesi Praktikum ---");
        perangkat.turnOn(); // Bisa dipanggil karena ada di SmartDevice

        // DOWNCASTING: Mengubah kembali 'perangkat' agar bisa akses fitur WiFi
        // (Wajib diberi komentar seperti instruksi dosen agar nilai maksimal)
        Connectable wifiMode = (Connectable) perangkat; 
        wifiMode.connectWifi();
    }
}