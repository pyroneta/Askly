package com.example.askly_prototype;

import android.os.Parcel;
import android.os.Parcelable;

public class Jugador implements Parcelable {
    private int color;
    private String name;
    public double score;  // Cambiado a double

    public Jugador(int color, String name) {
        this.color = color;
        this.name = name;
        this.score = 0.0;
    }

    protected Jugador(Parcel in) {
        color = in.readInt();
        name = in.readString();
        score = in.readDouble();  // Leer double en vez de int
    }

    public static final Creator<Jugador> CREATOR = new Creator<Jugador>() {
        @Override
        public Jugador createFromParcel(Parcel in) {
            return new Jugador(in);
        }

        @Override
        public Jugador[] newArray(int size) {
            return new Jugador[size];
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(color);
        dest.writeString(name);
        dest.writeDouble(score);  // Guardar double en vez de int
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public int getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    public double getScore() {  // Cambiar a double
        return score;
    }

    public void addScore(double points) {  // Cambiar a double
        this.score += points;
    }

    public void resetScore() {
        this.score = 0.0;
    }
}
