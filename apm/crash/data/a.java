package com.xunmeng.pinduoduo.apm.crash.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    @SerializedName("processName")

    /* renamed from: a  reason: collision with root package name */
    public String f6597a;
    @SerializedName("appVersion")
    public String b;
    @SerializedName("osVersion")
    public String c;
    @SerializedName("type")
    public String d;
    @SerializedName("note")
    public String e = FloatingData.BIZ_TYPE_NORMAL;

    public a(String str, String str2, String str3, String str4) {
        this.f6597a = str;
        this.d = str2;
        this.b = str3;
        this.c = str4;
    }
}
