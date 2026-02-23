package com.xunmeng.pinduoduo.image_search.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    @SerializedName("type")
    private String g;
    @SerializedName("biz_name")
    private String h;
    @SerializedName("status")
    private int i;
    @SerializedName(ErrorPayload.STYLE_ALERT)
    private a j;
    @SerializedName("landing_url")
    private String k;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String d;
        @SerializedName("buttons")
        private List<C0686a> e;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.image_search.entity.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0686a {
            @SerializedName("type")
            private int e;
            @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
            private String f;
            @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
            private String g;

            public boolean a() {
                if (this.e == 1) {
                    return true;
                }
                return false;
            }

            public boolean b() {
                if (this.e == 2) {
                    return true;
                }
                return false;
            }

            public String c() {
                return this.f;
            }

            public String d() {
                return this.g;
            }
        }

        public C0686a a() {
            List<C0686a> list = this.e;
            if (list == null) {
                return null;
            }
            Iterator V = l.V(list);
            while (V.hasNext()) {
                C0686a c0686a = (C0686a) V.next();
                if (c0686a.a()) {
                    return c0686a;
                }
            }
            return null;
        }

        public C0686a b() {
            List<C0686a> list = this.e;
            if (list == null) {
                return null;
            }
            Iterator V = l.V(list);
            while (V.hasNext()) {
                C0686a c0686a = (C0686a) V.next();
                if (c0686a.b()) {
                    return c0686a;
                }
            }
            return null;
        }

        public String c() {
            return this.d;
        }
    }

    public boolean d() {
        if (l.R(ErrorPayload.STYLE_ALERT, this.g) && this.j != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (l.R(BaseFragment.EXTRA_KEY_PUSH_URL, this.g) && !TextUtils.isEmpty(this.k)) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.i >= 0) {
            return true;
        }
        return false;
    }

    public String a() {
        return this.h;
    }

    public a b() {
        return this.j;
    }

    public String c() {
        return this.k;
    }
}
