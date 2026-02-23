package com.xunmeng.pinduoduo.pddmap;

import android.os.Build;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LngLat {
    public double latitude;
    public double longitude;

    public LngLat() {
        this(0.0d, 0.0d);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LngLat)) {
            return false;
        }
        LngLat lngLat = (LngLat) obj;
        if (this.longitude != lngLat.longitude || this.latitude != lngLat.latitude) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        if (Build.VERSION.SDK_INT >= 19) {
            return Arrays.hashCode(new Object[]{Double.valueOf(this.longitude), Double.valueOf(this.latitude)});
        }
        long doubleToLongBits = Double.doubleToLongBits(this.longitude);
        long doubleToLongBits2 = Double.doubleToLongBits(this.latitude);
        return ((527 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public LngLat set(double d, double d2) {
        this.longitude = d;
        this.latitude = d2;
        return this;
    }

    public LngLat set(LngLat lngLat) {
        set(lngLat.longitude, lngLat.latitude);
        return this;
    }

    public String toString() {
        return "LngLat{longitude=" + this.longitude + ", latitude=" + this.latitude + '}';
    }

    public LngLat(double d, double d2) {
        set(d, d2);
    }

    public LngLat(LngLat lngLat) {
        set(lngLat);
    }
}
