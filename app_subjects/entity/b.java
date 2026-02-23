package com.xunmeng.pinduoduo.app_subjects.entity;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public long f7916a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public String g;
    public String h;
    public int i;
    public int j;
    public String k;
    public String l;
    public boolean m;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return (TextUtils.isEmpty(this.k) && TextUtils.isEmpty(this.l)) ? this.f7916a == bVar.f7916a : com.xunmeng.pinduoduo.app_subjects.a.i(this.k, bVar.k) && com.xunmeng.pinduoduo.app_subjects.a.i(this.l, bVar.l);
    }

    public int hashCode() {
        return (int) this.f7916a;
    }
}
