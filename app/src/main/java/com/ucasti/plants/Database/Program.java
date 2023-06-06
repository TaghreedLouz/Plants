package com.ucasti.plants.Database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity
public class Program implements Serializable {
    @PrimaryKey(autoGenerate = true)
    long programId;
    String name;
    String startIrrigation;

    String startIrrigationTime;

    String endIrrigation;

    String endIrrigationTime;
    String numberOfDay;
    String irrigationCycle;
    String quantityOfWater;

    String temperature;

    String humidity;
    String ph;
    String ec;

    public Program() {
    }

    public Program(String name) {
        this.name = name;
    }

    public Program(String name, String startIrrigation, String startIrrigationTime, String endIrrigation,
                   String endIrrigationTime, String numberOfDay, String irrigationCycle,
                   String quantityOfWater, String temperature,String humidity, String ph, String ec) {
        this.name = name;
        this.startIrrigation = startIrrigation;
        this.startIrrigationTime = startIrrigationTime;
        this.endIrrigation = endIrrigation;
        this.endIrrigationTime = endIrrigationTime;
        this.numberOfDay = numberOfDay;
        this.irrigationCycle = irrigationCycle;
        this.quantityOfWater = quantityOfWater;
        this.temperature = temperature;
        this.humidity = humidity;
        this.ph = ph;
        this.ec = ec;
    }

    public Program(long programId, String name, String startIrrigation, String startIrrigationTime,
                   String endIrrigation, String endIrrigationTime, String numberOfDay, String irrigationCycle,
                   String quantityOfWater, String temperature,String humidity, String ph, String ec) {
        this.programId = programId;
        this.name = name;
        this.startIrrigation = startIrrigation;
        this.startIrrigationTime = startIrrigationTime;
        this.endIrrigation = endIrrigation;
        this.endIrrigationTime = endIrrigationTime;
        this.numberOfDay = numberOfDay;
        this.irrigationCycle = irrigationCycle;
        this.quantityOfWater = quantityOfWater;
        this.temperature = temperature;
        this.humidity = humidity;
        this.ph = ph;
        this.ec = ec;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getProgramId() {
        return programId;
    }

    public void setProgramId(long programId) {
        this.programId = programId;
    }

    public String getStartIrrigation() {
        return startIrrigation;
    }

    public void setStartIrrigation(String startIrrigation) {
        this.startIrrigation = startIrrigation;
    }

    public String getStartIrrigationTime() {
        return startIrrigationTime;
    }

    public void setStartIrrigationTime(String startIrrigationTime) {
        this.startIrrigationTime = startIrrigationTime;
    }

    public String getEndIrrigation() {
        return endIrrigation;
    }

    public void setEndIrrigation(String endIrrigation) {
        this.endIrrigation = endIrrigation;
    }

    public String getEndIrrigationTime() {
        return endIrrigationTime;
    }

    public void setEndIrrigationTime(String endIrrigationTime) {
        this.endIrrigationTime = endIrrigationTime;
    }

    public String getNumberOfDay() {
        return numberOfDay;
    }

    public void setNumberOfDay(String numberOfDay) {
        this.numberOfDay = numberOfDay;
    }

    public String getIrrigationCycle() {
        return irrigationCycle;
    }

    public void setIrrigationCycle(String irrigationCycle) {
        this.irrigationCycle = irrigationCycle;
    }

    public String getQuantityOfWater() {
        return quantityOfWater;
    }

    public void setQuantityOfWater(String quantityOfWater) {
        this.quantityOfWater = quantityOfWater;
    }

    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public String getHumidity() {
        return humidity;
    }

    public void setHumidity(String humidity) {
        this.humidity = humidity;
    }

    public String getPh() {
        return ph;
    }

    public void setPh(String ph) {
        this.ph = ph;
    }

    public String getEc() {
        return ec;
    }

    public void setEc(String ec) {
        this.ec = ec;
    }

}
