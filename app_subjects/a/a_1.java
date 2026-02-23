package com.xunmeng.pinduoduo.app_subjects.a;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a_1 implements Parcelable {
    public static final Parcelable.Creator<a_1> CREATOR = new Parcelable.Creator<a_1>() { // from class: com.xunmeng.pinduoduo.app_subjects.a.a_1.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a_1 createFromParcel(Parcel parcel) {
            return new a_1(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a_1[] newArray(int i) {
            return new a_1[i];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public String f7908a;
    public String b;
    public long c;
    public int d;
    public String e;
    public String f;
    public String g;
    public String h;
    public int i;
    public String j;
    public int k;
    public int l;
    public int m;
    public long n;
    public long o;
    public long p;
    public long q;
    public String r;
    public JSONObject s;
    public String t;

    public static a_1 u(JSONObject jSONObject) {
        a_1 a_1Var = new a_1();
        a_1Var.c = jSONObject.optLong("subjects_id", 0L);
        a_1Var.j = jSONObject.optString("spike_url");
        a_1Var.d = jSONObject.optInt("is_push", 0);
        a_1Var.e = jSONObject.optString("trans_info", a.d);
        a_1Var.h = jSONObject.optString("showType", a.d);
        a_1Var.m = jSONObject.optInt("tab_index", -1);
        a_1Var.n = jSONObject.optLong("tab_id", -1L);
        a_1Var.o = jSONObject.optLong("subject_id", -1L);
        a_1Var.f = jSONObject.optString("campaign", a.d);
        a_1Var.g = jSONObject.optString("cid", a.d);
        a_1Var.k = jSONObject.optInt("searchbar", 0);
        a_1Var.t = jSONObject.optString("pr_page_from");
        return a_1Var;
    }

    public static a_1 v(JSONObject jSONObject) {
        a_1 a_1Var = new a_1();
        a_1Var.c = jSONObject.optLong("subjects_id", 0L);
        a_1Var.m = jSONObject.optInt("tab_index", -1);
        a_1Var.n = jSONObject.optLong("tab_id", -1L);
        a_1Var.q = jSONObject.optLong("scene_group", -1L);
        a_1Var.s = jSONObject.optJSONObject("home_params");
        a_1Var.t = jSONObject.optString("pr_page_from");
        return a_1Var;
    }

    public static a_1 w(JSONObject jSONObject) {
        a_1 a_1Var = new a_1();
        a_1Var.r = jSONObject.optString("scene_group_ext", a.d);
        return a_1Var;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f7908a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i);
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        parcel.writeLong(this.n);
        parcel.writeLong(this.o);
        parcel.writeLong(this.p);
    }

    public Map<String, String> x() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_sn", this.b);
        l.I(hashMap, "page_name", this.f7908a);
        l.I(hashMap, "subjects_id", this.c + a.d);
        if (this.q >= 0) {
            l.I(hashMap, "scene_group", this.q + a.d);
        }
        if (this.d != 0) {
            l.I(hashMap, "is_push", this.d + a.d);
        }
        if (!TextUtils.isEmpty(this.e)) {
            l.I(hashMap, "trans_info", this.e);
        }
        if (!TextUtils.isEmpty(this.f)) {
            l.I(hashMap, "campaign", this.f);
        }
        if (!TextUtils.isEmpty(this.g)) {
            l.I(hashMap, "cid", this.g);
        }
        return hashMap;
    }

    public a_1() {
        this.f7908a = "subjects";
        this.b = "10046";
        this.i = 0;
        this.k = 0;
        this.l = 0;
        this.m = -1;
        this.n = -1L;
        this.o = -1L;
        this.p = -1L;
        this.q = -1L;
        this.r = a.d;
    }

    protected a_1(Parcel parcel) {
        this.f7908a = "subjects";
        this.b = "10046";
        this.i = 0;
        this.k = 0;
        this.l = 0;
        this.m = -1;
        this.n = -1L;
        this.o = -1L;
        this.p = -1L;
        this.q = -1L;
        this.r = a.d;
        this.f7908a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readLong();
        this.d = parcel.readInt();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readInt();
        this.j = parcel.readString();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readLong();
        this.o = parcel.readLong();
        this.p = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
