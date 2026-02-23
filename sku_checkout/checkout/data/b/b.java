package com.xunmeng.pinduoduo.sku_checkout.checkout.data.b;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("success")

    /* renamed from: a  reason: collision with root package name */
    public boolean f21478a;
    @SerializedName("result")
    public a b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("verify_auth_token")

        /* renamed from: a  reason: collision with root package name */
        public String f21479a;
        @SerializedName("ticket")
        public String b;
        @SerializedName(Consts.ERRPR_CODE)
        public String c;
        @SerializedName("process_id")
        public String d;
    }
}
