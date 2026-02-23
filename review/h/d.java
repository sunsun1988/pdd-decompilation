package com.xunmeng.pinduoduo.review.h;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public String d;
    public boolean e;
    public String f;
    public String g;

    /* renamed from: a  reason: collision with root package name */
    public String f19870a = com.pushsdk.a.d;
    public String b = com.pushsdk.a.d;
    private String q = com.pushsdk.a.d;
    public String c = com.pushsdk.a.d;
    private String r = com.pushsdk.a.d;
    private HashMap<String, String> s = new HashMap<>();
    private boolean t = false;
    public String h = com.pushsdk.a.d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(boolean z);
    }

    public void i(Object obj, final boolean z, boolean z2, final a aVar) {
        String j;
        String str;
        HashMap hashMap = new HashMap(4);
        l.I(hashMap, "goods_id", this.b);
        l.I(hashMap, "review_id", this.f19870a);
        l.I(hashMap, "pgc_id", this.d);
        if (!z) {
            j = com.xunmeng.pinduoduo.review.constants.a.i(z2, hashMap);
        } else {
            j = com.xunmeng.pinduoduo.review.constants.a.j(z2, hashMap);
        }
        if (z2 && com.xunmeng.pinduoduo.review.c.a.j()) {
            str = "POST";
        } else {
            str = "GET";
        }
        if (!z2) {
            j = com.xunmeng.pinduoduo.review.constants.a.q(j, this.h);
        }
        HttpCall.get().url(j).method(str).header(com.xunmeng.pinduoduo.aj.c.b()).tag(obj).callback(new CMTCallback<com.xunmeng.pinduoduo.review.entity.f>() { // from class: com.xunmeng.pinduoduo.review.h.d.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.review.entity.f fVar) {
                a aVar2;
                if (fVar == null) {
                    return;
                }
                if (fVar.f19778a == 0 && (aVar2 = aVar) != null) {
                    aVar2.a(!z);
                    return;
                }
                ToastUtil.showCustomToast(fVar.c);
                Logger.logE("ReplyModel", fVar.b, "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ToastUtil.showCustomToast(ImString.get(R.string.app_review_default_fav_toast));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ToastUtil.showCustomToast(ImString.get(R.string.app_review_default_fav_toast));
            }
        }).build().execute();
    }

    public void j(String str, String str2) {
        this.f19870a = str;
        this.b = str2;
    }

    public void k(String str, String str2, String str3) {
        this.f19870a = str;
        this.b = str2;
        this.d = str3;
    }

    public String m() {
        if (TextUtils.isEmpty(this.c)) {
            return this.q;
        }
        if (this.s.containsKey(this.c)) {
            return (String) l.L(this.s, this.c);
        }
        return com.pushsdk.a.d;
    }

    public void n(String str) {
        if (TextUtils.isEmpty(this.c)) {
            this.q = str;
        } else {
            l.K(this.s, this.c, str);
        }
    }

    public String o() {
        if (TextUtils.isEmpty(this.c)) {
            return com.pushsdk.a.d;
        }
        return this.r;
    }

    public d() {
    }

    public d(boolean z) {
        this.e = z;
    }

    public void l(String str) {
        this.f = str;
    }

    public boolean p() {
        return this.t;
    }
}
