package com.xunmeng.pinduoduo.api_review.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    @SerializedName("reply_id")

    /* renamed from: a  reason: collision with root package name */
    public String f6462a;
    @SerializedName("review_id")
    public String b;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    public String c;
    @SerializedName("time_text")
    public String d;
    @SerializedName("anonymous")
    public int e;
    @SerializedName("reply_type")
    public int f;
    @SerializedName("parent_reply_id")
    public String g;
    @SerializedName("is_merchant")
    public boolean h;
    @SerializedName("user_info")
    public C0353a i;
    @SerializedName("parent_user_info")
    public C0353a j;
    @SerializedName("publish")
    public int k;
    @SerializedName("enable_operate_publish")
    public boolean l;
    @SerializedName("time")
    public long m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.api_review.entity.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0353a {
        @SerializedName("avatar")

        /* renamed from: a  reason: collision with root package name */
        public String f6463a;
        @SerializedName("nick_name")
        public String b;
        @SerializedName("user_type")
        public int c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.f6462a, aVar.f6462a) && TextUtils.equals(this.c, aVar.c);
    }

    public int hashCode() {
        int i;
        String str = this.f6462a;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }
}
