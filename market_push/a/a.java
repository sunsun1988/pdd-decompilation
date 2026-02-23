package com.xunmeng.pinduoduo.market_push.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pisces.entity.Selection;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("titan_msg_id")

    /* renamed from: a  reason: collision with root package name */
    public String f18112a;
    @SerializedName("market_msg_id")
    public String b;
    @SerializedName("timestamp")
    public long c;
    @SerializedName(Selection.KEY_TOPIC)
    public String e;
    @SerializedName("handler_id")
    public String f;
    @SerializedName("body")
    public String g;
    @SerializedName("msg_type")
    public int d = -1;
    @SerializedName("retry")
    public int h = 0;
}
