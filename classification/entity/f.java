package com.xunmeng.pinduoduo.classification.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    @SerializedName("name")
    private String i;
    @SerializedName("value")
    private String j;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    private a k;
    @SerializedName("style")
    private int l;
    @SerializedName("state")
    private int m;
    @SerializedName("id")
    private String n;
    private transient int o = -1;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.l != fVar.l || !TextUtils.equals(this.n, fVar.n)) {
            return false;
        }
        String str = this.i;
        if (str == null ? fVar.i != null : !l.R(str, fVar.i)) {
            return false;
        }
        String str2 = this.j;
        String str3 = fVar.j;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.i;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.j;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (((i4 + i2) * 31) + this.l) * 31;
        String str3 = this.n;
        if (str3 != null) {
            i3 = l.i(str3);
        }
        return i5 + i3;
    }

    public void g(int i) {
        this.o = i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("not_selected")
        private String c;
        @SerializedName("selected")
        private String d;

        public String a() {
            return this.c;
        }

        public String b() {
            return this.d;
        }
    }

    public int a() {
        return this.l;
    }

    public int b() {
        return this.m;
    }

    public String c() {
        return this.n;
    }

    public String d() {
        return this.j;
    }

    public String e() {
        return this.i;
    }

    public a f() {
        return this.k;
    }

    public int h() {
        return this.o;
    }
}
