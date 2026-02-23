package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    @SerializedName("room_user_id")

    /* renamed from: a  reason: collision with root package name */
    public String f10653a;
    @SerializedName("user_id")
    public String b;
    @SerializedName("avatar")
    public String c;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_NICKNAME)
    public String d;
    @SerializedName("not_in_group")
    public boolean e;
    @SerializedName("on_call")
    public boolean f;
    @SerializedName("suspect")
    public boolean g;
    @SerializedName("host_id")
    public String h;
    @SerializedName("user_type")
    public int i;
    @SerializedName("caller")
    public boolean j;
    public transient boolean k = false;
    public transient boolean l = false;
    public transient boolean m = false;

    public String n() {
        String str;
        if (!TextUtils.isEmpty(this.h) && this.i == 2) {
            str = this.h;
        } else {
            str = this.b;
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return str;
    }
}
