package com.xunmeng.pinduoduo.resident_notification.view_parser;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    @SerializedName("height")

    /* renamed from: a  reason: collision with root package name */
    public int f19693a;
    @SerializedName("width")
    public int b;
    @SerializedName("left")
    public int c;
    @SerializedName("top")
    public int d;
    @SerializedName("borderRadius")
    public float e;
    @SerializedName("backgroundColor")
    private String g;

    public String f() {
        return StringUtil.getNonNullString(this.g);
    }
}
