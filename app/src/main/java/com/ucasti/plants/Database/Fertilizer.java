package com.ucasti.plants.Database;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(foreignKeys = {@ForeignKey(entity = Program.class, parentColumns = "programId",
        childColumns = "programID", onUpdate = ForeignKey.CASCADE, onDelete = ForeignKey.CASCADE)})
public class Fertilizer {

    @PrimaryKey(autoGenerate = true)
    int id;
    String name;
    String quantity;

    int programID;

    public Fertilizer(String name, String quantity, int programID) {
        this.name = name;
        this.quantity = quantity;
        this.programID = programID;
    }

    public Fertilizer(String name, String quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public Fertilizer() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public int getProgramID() {
        return programID;
    }

    public void setProgramID(int programID) {
        this.programID = programID;
    }
}
