package com.xunmeng.pinduoduo.address.lbs.location;

import android.location.Location;
import android.os.Build;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {
    @SerializedName("mProvider")

    /* renamed from: a  reason: collision with root package name */
    public String f6160a;
    @SerializedName("mLatitude")
    public double b = 0.0d;
    @SerializedName("mLongitude")
    public double c = 0.0d;
    @SerializedName("mAltitude")
    public double d = 0.0d;
    @SerializedName("mTime")
    public long e = 0;
    @SerializedName("mSpeed")
    public float f = 0.0f;
    @SerializedName("mVerticalAccuracyMeters")
    public float g = 0.0f;
    @SerializedName("mHorizontalAccuracyMeters")
    public float h = 0.0f;
    @SerializedName("mBearing")
    public float i = 0.0f;

    public static l p(Location location) {
        if (location != null) {
            l lVar = new l();
            lVar.h = location.getAccuracy();
            lVar.f6160a = location.getProvider();
            lVar.b = location.getLatitude();
            lVar.c = location.getLongitude();
            lVar.e = location.getTime();
            if (Build.VERSION.SDK_INT >= 26) {
                lVar.g = location.getVerticalAccuracyMeters();
            }
            return lVar;
        }
        return null;
    }

    public static Location q(l lVar) {
        if (lVar != null) {
            Location location = new Location(lVar.k());
            location.setAccuracy(lVar.j());
            location.setLatitude(lVar.l());
            location.setLongitude(lVar.m());
            location.setTime(lVar.n());
            if (Build.VERSION.SDK_INT >= 26) {
                location.setVerticalAccuracyMeters(lVar.o());
            }
            return location;
        }
        return null;
    }

    public float j() {
        return this.h;
    }

    public String k() {
        return this.f6160a;
    }

    public double l() {
        return this.b;
    }

    public double m() {
        return this.c;
    }

    public long n() {
        return this.e;
    }

    public float o() {
        return this.g;
    }
}
