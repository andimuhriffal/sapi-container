package com.sapi_service.sapi_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sensor_data")
public class SensorData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double xg;
    private double yg;
    private double zg;
    private double avgMag;
    private double varMag;
    private double pitch;
    private double roll;
    private double hpRMS;
    private int peakCount;
    private String activity;

    private LocalDateTime timestamp = LocalDateTime.now();

    // === GETTER & SETTER ===
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getXg() { return xg; }
    public void setXg(double xg) { this.xg = xg; }

    public double getYg() { return yg; }
    public void setYg(double yg) { this.yg = yg; }

    public double getZg() { return zg; }
    public void setZg(double zg) { this.zg = zg; }

    public double getAvgMag() { return avgMag; }
    public void setAvgMag(double avgMag) { this.avgMag = avgMag; }

    public double getVarMag() { return varMag; }
    public void setVarMag(double varMag) { this.varMag = varMag; }

    public double getPitch() { return pitch; }
    public void setPitch(double pitch) { this.pitch = pitch; }

    public double getRoll() { return roll; }
    public void setRoll(double roll) { this.roll = roll; }

    public double getHpRMS() { return hpRMS; }
    public void setHpRMS(double hpRMS) { this.hpRMS = hpRMS; }

    public int getPeakCount() { return peakCount; }
    public void setPeakCount(int peakCount) { this.peakCount = peakCount; }

    public String getActivity() { return activity; }
    public void setActivity(String activity) { this.activity = activity; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
