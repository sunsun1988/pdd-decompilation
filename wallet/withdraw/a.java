package com.xunmeng.pinduoduo.wallet.withdraw;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    @SerializedName("has_promotion_record")

    /* renamed from: a  reason: collision with root package name */
    public boolean f25917a;
    @SerializedName("withdrawal_completion_promotion_message")
    public c b;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.withdraw.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0943a {
        @SerializedName("name")

        /* renamed from: a  reason: collision with root package name */
        public String f25918a;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String b;
        @SerializedName("jump_type")
        public int c;

        public boolean d() {
            return !TextUtils.isEmpty(this.f25918a);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)

        /* renamed from: a  reason: collision with root package name */
        public String f25919a;
        @SerializedName("color")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class c {
        @SerializedName("button")

        /* renamed from: a  reason: collision with root package name */
        public C0943a f25920a;
        @SerializedName("promotion_message")
        public List<b> b;
        @SerializedName("promotion_message_icon_url")
        public String c;

        public boolean d() {
            List<b> list;
            C0943a c0943a = this.f25920a;
            if (c0943a != null && c0943a.d() && (list = this.b) != null && !list.isEmpty() && !TextUtils.isEmpty(this.c)) {
                return true;
            }
            return false;
        }
    }

    public boolean c() {
        c cVar = this.b;
        if (cVar != null && cVar.d()) {
            return true;
        }
        return false;
    }

    a() {
    }
}
