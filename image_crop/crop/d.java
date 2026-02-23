package com.xunmeng.pinduoduo.image_crop.crop;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.c == this.c && dVar.f == this.f && dVar.d == this.d && dVar.e == this.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public d(int i, float f) {
        this.c = i;
        this.f = f;
        this.b = 3;
    }

    public d(int i, int i2, int i3, int i4) {
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.b = i4;
    }

    public int hashCode() {
        return this.c;
    }
}
