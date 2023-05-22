package com.ucasti.plants.Database;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(foreignKeys = {@ForeignKey(entity = Program.class, parentColumns = "programId",
        childColumns = "programID", onUpdate = ForeignKey.CASCADE, onDelete = ForeignKey.CASCADE)})
public class Fertilizer {

    @PrimaryKey(autoGenerate = true)
    long id;
    String name;
    String quantity;

    long programID;


    public Fertilizer(String name, String quantity, long programID) {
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

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
