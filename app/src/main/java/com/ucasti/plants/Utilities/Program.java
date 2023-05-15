package com.ucasti.plants.Utilities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Program {
    @PrimaryKey(autoGenerate = true)
    int programId;
    String name;
    String startIrrigationAt;
    String endIrrigationAt;
    String numberOfDay;
    String irrigationCycle;
    String quantityOfWater;
    String quantityOfFertilizer;
    String ph;
    String ec;
    String fertilizerType;

    public Program(String name) {
        this.name = name;
    }

    public Program(int programId, String name, String startIrrigationAt, String endIrrigationAt, String numberOfDay, String irrigationCycle, String quantityOfWater,
                   String quantityOfFertilizer, String ph, String ec, String fertilizerType) {
        this.programId = programId;
        this.name = name;
        this.startIrrigationAt = startIrrigationAt;
        this.endIrrigationAt = endIrrigationAt;
        this.numberOfDay = numberOfDay;
        this.irrigationCycle = irrigationCycle;
        this.quantityOfWater = quantityOfWater;
        this.quantityOfFertilizer = quantityOfFertilizer;
        this.ph = ph;
        this.ec = ec;
        this.fertilizerType = fertilizerType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getProgramId() {
        return programId;
    }


    public String getStartIrrigationAt() {
        return startIrrigationAt;
    }

    public void setStartIrrigationAt(String startIrrigationAt) {
        this.startIrrigationAt = startIrrigationAt;
    }

    public String getEndIrrigationAt() {
        return endIrrigationAt;
    }

    public void setEndIrrigationAt(String endIrrigationAt) {
        this.endIrrigationAt = endIrrigationAt;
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

    public String getQuantityOfFertilizer() {
        return quantityOfFertilizer;
    }

    public void setQuantityOfFertilizer(String quantityOfFertilizer) {
        this.quantityOfFertilizer = quantityOfFertilizer;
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

    public String getFertilizerType() {
        return fertilizerType;
    }

    public void setFertilizerType(String fertilizerType) {
        this.fertilizerType = fertilizerType;
    }
}
