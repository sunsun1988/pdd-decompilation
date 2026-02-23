package com.xunmeng.pinduoduo.resident_notification.view_parser;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String c;
    @SerializedName("attributes")
    private a d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    class a {
        @SerializedName("color")

        /* renamed from: a  reason: collision with root package name */
        public String f19694a;
        @SerializedName("style")
        public String b;
    }

    public String a() {
        return StringUtil.getNonNullString(this.c);
    }

    i() {
    }

    public a b() {
        return this.d;
    }
}
