package com.example.app;

import android.os.Parcel;
import android.os.Parcelable;

public class FoodItem implements Parcelable {
    private String name;
    private String quantity;
    private int calories;
    private double protein;

    // Constructor
    public FoodItem(String name, String quantity, int calories, double protein) {
        this.name = name;
        this.quantity = quantity;
        this.calories = calories;
        this.protein = protein;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getQuantity() {
        return quantity;
    }

    public int getCalories() {
        return calories;
    }

    public double getProtein() {
        return protein;
    }

    // Parcelable implementation
    protected FoodItem(Parcel in) {
        name = in.readString();
        quantity = in.readString();
        calories = in.readInt();
        protein = in.readDouble();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(quantity);
        dest.writeInt(calories);
        dest.writeDouble(protein);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<FoodItem> CREATOR = new Creator<FoodItem>() {
        @Override
        public FoodItem createFromParcel(Parcel in) {
            return new FoodItem(in);
        }

        @Override
        public FoodItem[] newArray(int size) {
            return new FoodItem[size];
        }
    };

    // Override toString() to display more information in ListView
    @Override
    public String toString() {
        return name + " - " + quantity + " (" + calories + " kcal, " + protein + "g protein)";
    }
}
