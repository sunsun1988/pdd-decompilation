package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q {
    @SerializedName("font_size")

    /* renamed from: a  reason: collision with root package name */
    public int f15076a;
    @SerializedName("display_type")
    public int b;
    @SerializedName("img_url")
    public String c;
    @SerializedName("img_width")
    public int d;
    @SerializedName("img_height")
    public int e;
    @SerializedName("bg_color")
    private String h;
    @SerializedName("font_color")
    private String i;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String j;

    public String f() {
        if (this.i == null) {
            this.i = com.pushsdk.a.d;
        }
        return this.i;
    }

    public String g() {
        if (this.j == null) {
            this.j = com.pushsdk.a.d;
        }
        return this.j;
    }
}
