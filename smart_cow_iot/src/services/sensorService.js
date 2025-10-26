// sensorService.js
export const fetchSensorData = async () => {
  try {
    const response = await fetch("http://192.168.1.27:8081/api/sapi", {
      method: "GET",
      headers: { "Content-Type": "application/json" },
    });

    if (!response.ok) {
      throw new Error(`Gagal fetch data: ${response.status}`);
    }

    const data = await response.json();

    // ✅ Kalau backend return array → ambil data terakhir
    // ✅ Kalau return object → langsung pakai
    const latestData = Array.isArray(data)
      ? data[data.length - 1] ?? null
      : data;

    return latestData;
  } catch (error) {
    console.error("❌ Error fetchSensorData:", error);
    return null; // biar dashboard bisa handle null
  }
};
