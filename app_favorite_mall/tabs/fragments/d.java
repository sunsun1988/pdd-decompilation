package com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.tabs.BestGoodsResponse;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.tabs.BestGoodsResult;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public c f7437a;
    public boolean b;
    private String f;
    private int g = 1;
    private int h = 0;
    private int i;
    private CMTCallback j;
    private CMTCallback k;

    private String l(int i) {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = null;
                } else {
                    str = "/api/light/feeds/rec/find_malls";
                }
            } else {
                str = "/api/light/feeds/rec/best_goods";
            }
        } else {
            str = "/api/light/feeds/rec/new_goods";
        }
        String str2 = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + str;
        this.f = str2;
        return str2;
    }

    public void d(Object obj, String str, boolean z) {
        if (this.b) {
            return;
        }
        this.b = true;
        this.g = 1;
        this.h = 0;
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "list_id", str);
        l.K(hashMap, "page_no", String.valueOf(this.g));
        l.K(hashMap, "page_size", String.valueOf(10));
        if (z) {
            this.f = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/light/feeds/rec/find_malls";
        } else {
            this.f = l(this.i);
        }
        HttpCall.get().method("POST").tag(obj).url(this.f).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(this.j).build().execute();
    }

    public void e(Object obj, String str, boolean z) {
        if (this.b) {
            return;
        }
        this.g++;
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "list_id", str);
        l.K(hashMap, "page_no", String.valueOf(this.g));
        l.K(hashMap, "page_size", String.valueOf(10));
        if (z) {
            int i = this.h + 1;
            this.h = i;
            l.K(hashMap, "page_no", String.valueOf(i));
            this.f = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/light/feeds/rec/find_malls";
        } else {
            this.f = l(this.i);
        }
        HttpCall.get().method("POST").tag(obj).url(this.f).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(this.k).build().execute();
    }

    public d(c cVar, final int i) {
        this.f7437a = cVar;
        this.f = l(i);
        this.i = i;
        this.j = new CMTCallback<BestGoodsResponse>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.d.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, BestGoodsResponse bestGoodsResponse) {
                d.this.b = false;
                if (bestGoodsResponse != null && d.this.f7437a != null) {
                    BestGoodsResult result = bestGoodsResponse.getResult();
                    if (result != null) {
                        result.setFavType(i);
                        d.this.f7437a.c(result);
                        return;
                    }
                    d.this.f7437a.e(-1);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                d.this.b = false;
                if (d.this.f7437a != null) {
                    d.this.f7437a.e(-1);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                d.this.b = false;
                if (d.this.f7437a != null) {
                    d.this.f7437a.e(i2);
                }
            }
        };
        this.k = new CMTCallback<BestGoodsResponse>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.d.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, BestGoodsResponse bestGoodsResponse) {
                BestGoodsResult result;
                if (bestGoodsResponse != null && d.this.f7437a != null && (result = bestGoodsResponse.getResult()) != null) {
                    result.setFavType(i);
                    d.this.f7437a.d(result);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (d.this.f7437a != null) {
                    d.this.f7437a.f(-1);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                if (d.this.f7437a != null) {
                    d.this.f7437a.f(i2);
                }
            }
        };
    }

    public boolean c() {
        return this.b;
    }
}
