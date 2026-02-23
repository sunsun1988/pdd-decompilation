package com.xunmeng.pinduoduo.classification.k;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.classification.entity.j;
import com.xunmeng.pinduoduo.classification.viewmodel.SearchCategoryViewModel;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<com.xunmeng.pinduoduo.classification.c.d> f13318a;
    public final SearchCategoryViewModel b;
    public boolean c;
    private boolean e;
    private int f = 20;

    private Object g() {
        Object j = com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f13318a).h(e.f13320a).h(f.f13321a).j(null);
        if (j == null) {
            return Integer.valueOf(System.identityHashCode(this));
        }
        return j;
    }

    private Map<String, String> h() {
        HashMap hashMap = new HashMap(16);
        int i = this.f;
        String h = this.b.h();
        String j = this.b.j();
        String k = this.b.k();
        l.I(hashMap, "opt_source", "search_opt_goods");
        if (TextUtils.isEmpty(h)) {
            h = com.pushsdk.a.d;
        }
        l.I(hashMap, "opt_type", h);
        l.I(hashMap, "size", String.valueOf(i));
        l.I(hashMap, "offset", String.valueOf(0));
        l.I(hashMap, "page_sn", "23699");
        if (!TextUtils.isEmpty(j)) {
            l.I(hashMap, "white_ground_pic_goods_id", j);
        }
        if (!TextUtils.isEmpty(k)) {
            l.I(hashMap, "cat_id", k);
        }
        String c = this.b.c();
        String d = this.b.d();
        String e = this.b.e();
        if (!TextUtils.isEmpty(c)) {
            l.I(hashMap, "opt1_id", c);
        }
        if (!TextUtils.isEmpty(d)) {
            l.I(hashMap, "opt2_id", d);
        }
        if (!TextUtils.isEmpty(e)) {
            l.I(hashMap, "opt_id", e);
        }
        return hashMap;
    }

    public d(com.xunmeng.pinduoduo.classification.c.d dVar, SearchCategoryViewModel searchCategoryViewModel) {
        this.f13318a = new WeakReference<>(dVar);
        this.b = searchCategoryViewModel;
        if (!TextUtils.isEmpty(searchCategoryViewModel.l())) {
            this.e = true;
        }
    }

    public void d(final String str) {
        String str2;
        Map<String, String> h = h();
        l.I(h, "back_search", "false");
        l.I(h, "sort_type", SearchSortType.DEFAULT.sort());
        l.I(h, "tab_enable", "1");
        l.I(h, "refer_tab", Uri.encode(this.b.o()));
        String i = this.b.i();
        if (!TextUtils.isEmpty(i)) {
            l.I(h, Consts.PAGE_SOURCE, i);
        }
        String e = this.b.e();
        StringBuilder sb = new StringBuilder();
        boolean isEmpty = TextUtils.isEmpty(e);
        String str3 = com.pushsdk.a.d;
        if (!isEmpty) {
            str2 = e;
        } else {
            str2 = com.pushsdk.a.d;
        }
        sb.append(str2);
        sb.append("_");
        sb.append(str);
        l.I(h, "list_id", sb.toString());
        if (!TextUtils.isEmpty(this.b.l())) {
            str3 = this.b.l();
        }
        if (this.e) {
            l.I(h, "filter", "promotion," + str3);
        }
        final Bundle p = this.b.p();
        HttpCall.Builder callback = HttpCall.get().method("get").tag(g()).url(com.xunmeng.pinduoduo.classification.j.f.b(e, h)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new com.xunmeng.pinduoduo.router.preload.c<com.xunmeng.pinduoduo.classification.entity.b>() { // from class: com.xunmeng.pinduoduo.classification.k.d.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.classification.entity.b bVar) {
                Bundle bundle;
                if (!d.this.c && (bundle = p) != null) {
                    long j = bundle.getLong("router_preload_timestamp", -1L);
                    if (j != -1) {
                        com.xunmeng.pinduoduo.router.preload.e.a("search_catgoods_tab", true, (float) (SystemClock.elapsedRealtime() - j));
                    }
                }
                d.this.c = true;
                if (d.this.f13318a == null) {
                    return;
                }
                com.xunmeng.pinduoduo.classification.c.d dVar = d.this.f13318a.get();
                if (bVar == null) {
                    if (dVar != null) {
                        dVar.b();
                        return;
                    }
                    return;
                }
                List<j> a2 = bVar.a();
                if (a2 != null && !a2.isEmpty()) {
                    if (dVar != null) {
                        dVar.a(new com.xunmeng.pinduoduo.classification.entity.c(bVar, str, bVar.e(), d.this.b.e()), a2);
                    }
                } else if (dVar != null) {
                    dVar.b();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                com.xunmeng.pinduoduo.classification.c.d dVar;
                if (d.this.f13318a != null && (dVar = d.this.f13318a.get()) != null) {
                    dVar.b();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                com.xunmeng.pinduoduo.classification.c.d dVar;
                if (d.this.f13318a != null && (dVar = d.this.f13318a.get()) != null) {
                    dVar.c(i2);
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.router.preload.c, com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public com.xunmeng.pinduoduo.classification.entity.b parseResponseString(String str4) throws Throwable {
                return (com.xunmeng.pinduoduo.classification.entity.b) super.parseResponseString(str4);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                d.this.c = true;
                if (d.this.f13318a == null) {
                }
            }
        });
        if (!this.c && p != null) {
            com.xunmeng.pinduoduo.router.preload.d.b(p, callback);
        } else {
            callback.build().execute();
        }
    }
}
