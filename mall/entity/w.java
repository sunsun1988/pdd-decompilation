package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class w {
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    public int f17618a;
    @SerializedName("weight")
    public String b;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    public String c;
    @SerializedName("color")
    public String d;
    @SerializedName("font")
    public String e;

    public static w f() {
        w wVar = new w();
        wVar.f17618a = 2;
        wVar.c = com.pushsdk.a.d;
        wVar.d = "#FFE4B8";
        wVar.e = "13";
        return wVar;
    }

    public static w g() {
        w wVar = new w();
        wVar.f17618a = 2;
        wVar.c = com.pushsdk.a.d;
        wVar.d = "#FFE4B8";
        wVar.e = "14";
        return wVar;
    }
}
