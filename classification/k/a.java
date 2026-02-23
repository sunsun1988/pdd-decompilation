package com.xunmeng.pinduoduo.classification.k;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.d.i;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.classification.entity.BackSearchEntity;
import com.xunmeng.pinduoduo.classification.viewmodel.SearchCategoryViewModel;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<com.xunmeng.pinduoduo.classification.c.b> f13314a;
    public String b;
    public String c;
    private final SearchCategoryViewModel j;
    private int k;
    private boolean l;
    private String m;
    public AtomicLong d = new AtomicLong(0);
    private int n = 20;
    private boolean o = true;

    public void f(final boolean z, final BackSearchEntity backSearchEntity, String str, String str2, com.xunmeng.pinduoduo.classification.e.b bVar, final i iVar) {
        long j;
        String str3;
        this.o = false;
        int g = g();
        this.k = g;
        if (z) {
            this.k = 1;
        } else {
            this.k = g + 1;
        }
        if (z) {
            this.c = null;
            if (TextUtils.isEmpty(str)) {
                this.b = com.xunmeng.pinduoduo.t.a.u();
            } else {
                this.b = str;
            }
        }
        Map<String, String> t = t();
        s(t, backSearchEntity);
        r(t, str2);
        q(t, bVar);
        AtomicLong atomicLong = this.d;
        if (z) {
            j = atomicLong.incrementAndGet();
        } else {
            j = atomicLong.get();
        }
        final long j2 = j;
        if (TextUtils.isEmpty(this.m)) {
            str3 = this.j.e();
        } else {
            str3 = this.m;
        }
        HttpCall.get().method("get").tag(p()).url(com.xunmeng.pinduoduo.classification.j.f.b(str3, t)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.classification.entity.b>() { // from class: com.xunmeng.pinduoduo.classification.k.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.classification.entity.b bVar2) {
                boolean z2;
                if (j2 != a.this.d.get() || a.this.f13314a == null) {
                    return;
                }
                com.xunmeng.pinduoduo.classification.c.b bVar3 = a.this.f13314a.get();
                if (bVar2 == null) {
                    if (bVar3 != null && (z2 = z)) {
                        bVar3.e(z2, null, iVar);
                        return;
                    }
                    return;
                }
                a.this.c = bVar2.e();
                if (bVar3 != null) {
                    bVar3.d(z, backSearchEntity, a.this.b, i, bVar2, iVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                com.xunmeng.pinduoduo.classification.c.b bVar2;
                if (j2 == a.this.d.get() && a.this.f13314a != null && (bVar2 = a.this.f13314a.get()) != null) {
                    bVar2.e(z, exc, iVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                com.xunmeng.pinduoduo.classification.c.b bVar2;
                if (j2 == a.this.d.get() && a.this.f13314a != null && (bVar2 = a.this.f13314a.get()) != null) {
                    bVar2.f(z, i, httpError, iVar);
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public com.xunmeng.pinduoduo.classification.entity.b parseResponseString(String str4) throws Throwable {
                return (com.xunmeng.pinduoduo.classification.entity.b) super.parseResponseString(str4);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                com.xunmeng.pinduoduo.classification.c.b bVar2;
                super.onEndCall();
                if (a.this.f13314a != null && (bVar2 = a.this.f13314a.get()) != null) {
                    bVar2.g();
                }
            }
        }).build().execute();
    }

    public void h(int i) {
        if (i <= 1) {
            i = 1;
        }
        this.k = i;
    }

    private Object p() {
        Object j = com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f13314a).h(b.f13316a).h(c.f13317a).j(null);
        if (j == null) {
            return Integer.valueOf(System.identityHashCode(this));
        }
        return j;
    }

    private void q(Map<String, String> map, com.xunmeng.pinduoduo.classification.e.b bVar) {
        String l;
        if (bVar != null && bVar.M()) {
            l.I(map, "filter", bVar.L());
        }
        if (TextUtils.isEmpty(this.j.l())) {
            l = com.pushsdk.a.d;
        } else {
            l = this.j.l();
        }
        if (this.l) {
            String str = (String) l.h(map, "filter");
            if (!TextUtils.isEmpty(str)) {
                if (!str.contains("promotion")) {
                    l.I(map, "filter", str + ";promotion," + l);
                    return;
                }
                return;
            }
            l.I(map, "filter", "promotion," + l);
        }
    }

    private void r(Map<String, String> map, String str) {
        l.I(map, "sort_type", str);
    }

    private void s(Map<String, String> map, BackSearchEntity backSearchEntity) {
        boolean z;
        if (backSearchEntity != null) {
            z = true;
        } else {
            z = false;
        }
        l.I(map, "back_search", String.valueOf(z));
        if (backSearchEntity != null) {
            l.I(map, "exposure_idx", String.valueOf(backSearchEntity.getExposureIdx()));
            l.I(map, "click_goods_id", String.valueOf(backSearchEntity.getClickGoodsId()));
            l.I(map, "discard_flag", String.valueOf(backSearchEntity.isDiscardFlag()));
        }
    }

    private Map<String, String> t() {
        String e;
        HashMap hashMap = new HashMap(16);
        int i = this.n;
        int i2 = (this.k - 1) * i;
        String h = this.j.h();
        String j = this.j.j();
        String k = this.j.k();
        String e2 = this.j.e();
        l.I(hashMap, "opt_source", "search_opt_goods");
        if (TextUtils.isEmpty(h)) {
            h = com.pushsdk.a.d;
        }
        l.I(hashMap, "opt_type", h);
        l.I(hashMap, "size", String.valueOf(i));
        l.I(hashMap, "offset", String.valueOf(i2));
        l.I(hashMap, "page_sn", "23699");
        if (!TextUtils.isEmpty(j)) {
            l.I(hashMap, "white_ground_pic_goods_id", j);
        }
        if (!TextUtils.isEmpty(k)) {
            l.I(hashMap, "cat_id", k);
        }
        if (!TextUtils.isEmpty(this.c)) {
            l.I(hashMap, "flip", Uri.encode(this.c));
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(e2)) {
            e2 = com.pushsdk.a.d;
        }
        sb.append(e2);
        sb.append("_");
        sb.append(this.b);
        l.I(hashMap, "list_id", sb.toString());
        l.I(hashMap, "tab_enable", "0");
        l.I(hashMap, "refer_tab", Uri.encode(this.j.o()));
        String c = this.j.c();
        String d = this.j.d();
        if (!TextUtils.isEmpty(this.m)) {
            e = this.m;
        } else {
            e = this.j.e();
        }
        if (!TextUtils.isEmpty(c)) {
            l.I(hashMap, "opt1_id", c);
        }
        if (!TextUtils.isEmpty(d)) {
            l.I(hashMap, "opt2_id", d);
        }
        if (!TextUtils.isEmpty(e)) {
            l.I(hashMap, "opt_id", e);
        }
        String i3 = this.j.i();
        if (!TextUtils.isEmpty(i3)) {
            l.I(hashMap, Consts.PAGE_SOURCE, i3);
        }
        return hashMap;
    }

    public int g() {
        if (this.k <= 1) {
            this.k = 1;
        }
        return this.k;
    }

    public a(com.xunmeng.pinduoduo.classification.c.b bVar, SearchCategoryViewModel searchCategoryViewModel, String str) {
        this.f13314a = new WeakReference<>(bVar);
        this.j = searchCategoryViewModel;
        this.m = str;
        if (!TextUtils.isEmpty(searchCategoryViewModel.l())) {
            this.l = true;
        }
    }

    public void i(com.xunmeng.pinduoduo.classification.entity.c cVar) {
        com.xunmeng.pinduoduo.classification.entity.b a2 = cVar.a();
        if (this.f13314a != null && a2 != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000734T", "0");
            this.b = cVar.b();
            this.k = 1;
            this.c = cVar.c();
            this.o = false;
            com.xunmeng.pinduoduo.classification.c.b bVar = this.f13314a.get();
            if (bVar != null) {
                bVar.d(true, null, this.b, CommandConfig.VIDEO_DUMP, a2, null);
            }
        }
    }

    public boolean e() {
        return this.o;
    }
}
