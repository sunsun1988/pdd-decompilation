package com.xunmeng.pinduoduo.pddmap;

import android.os.Build;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CameraPosition {
    public double latitude;
    public double longitude;
    public float rotation;
    public float tilt;
    public float zoom;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return Double.compare(cameraPosition.longitude, this.longitude) == 0 && Double.compare(cameraPosition.latitude, this.latitude) == 0 && Float.compare(cameraPosition.zoom, this.zoom) == 0 && Float.compare(cameraPosition.rotation, this.rotation) == 0 && Float.compare(cameraPosition.tilt, this.tilt) == 0;
    }

    public LngLat getPosition() {
        return getPosition(new LngLat());
    }

    public LngLat getPosition(LngLat lngLat) {
        lngLat.set(this.longitude, this.latitude);
        return lngLat;
    }

    public int hashCode() {
        if (Build.VERSION.SDK_INT >= 19) {
            return Arrays.hashCode(new Object[]{Double.valueOf(this.longitude), Double.valueOf(this.latitude), Float.valueOf(this.zoom), Float.valueOf(this.rotation), Float.valueOf(this.tilt)});
        }
        long doubleToLongBits = Double.doubleToLongBits(this.longitude);
        long doubleToLongBits2 = Double.doubleToLongBits(this.latitude);
        return ((((((((527 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.zoom)) * 31) + Float.floatToIntBits(this.rotation)) * 31) + Float.floatToIntBits(this.tilt);
    }

    public void set(CameraPosition cameraPosition) {
        this.longitude = cameraPosition.longitude;
        this.latitude = cameraPosition.latitude;
        this.zoom = cameraPosition.zoom;
        this.rotation = cameraPosition.rotation;
        this.tilt = cameraPosition.tilt;
    }

    public float getRotation() {
        return this.rotation;
    }

    public float getTilt() {
        return this.tilt;
    }

    public float getZoom() {
        return this.zoom;
    }
}
