package com.xunmeng.pinduoduo.api.order.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    @SerializedName("comment_tips")

    /* renamed from: a  reason: collision with root package name */
    public String f6441a;
    @SerializedName("share_code")
    public String b;
    @SerializedName("type")
    public int c;
    @SerializedName(ErrorPayload.STYLE_TOAST)
    public String d;
    @SerializedName("comment_url")
    public String e;
    @SerializedName("pop_windows_map")
    public C0350b f;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("like_toast_gray")

        /* renamed from: a  reason: collision with root package name */
        public boolean f6442a;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.api.order.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0350b {
        @SerializedName("exists_time_sec")

        /* renamed from: a  reason: collision with root package name */
        public long f6443a;
        @SerializedName("refuse_text")
        public String b;
        @SerializedName("receipt_text")
        public String c;
        @SerializedName("rank_url")
        public String d;
        @SerializedName("shot_url")
        public String e;
        @SerializedName("sub_text")
        public String f;
        @SerializedName("main_text")
        public String g;
        @SerializedName("feature")
        public a h;
    }
}
