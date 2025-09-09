package com.example.askly_prototype;

import android.graphics.PointF;

public class Pin {
    private PointF point;
    private String owner;
    private String target;
    private Integer idPregunta;
    private int ownerColor;
    private int targetColor;

    public Pin(String owner, PointF point, String target, Integer idPregunta, int targetColor, int ownerColor) {
        this.point = point;
        this.owner = owner;
        this.target = target;
        this.idPregunta = idPregunta;
        this.ownerColor = ownerColor;
        this.targetColor = targetColor;
    }

    public PointF getPoint() {
        return point;
    }

    public int getOwnerColor() {
        return ownerColor;
    }

    public int getTargetColor() {
        return targetColor;
    }

    public String getOwner() {
        return owner;
    }

    public String getTarget() {
        return target;
    }

    public Integer getIdPregunta() {
        return idPregunta;
    }
}
