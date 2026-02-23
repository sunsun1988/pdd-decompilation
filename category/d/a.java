package com.xunmeng.pinduoduo.category.d;

import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.category.e.f;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aq;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static String d = "CategoryPresenter";

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.category.b.a f8935a;
    private TagFactory e;
    private String f;

    public void c() {
        this.f8935a = null;
        this.e = null;
    }

    private Object g() {
        TagFactory tagFactory = this.e;
        if (tagFactory != null) {
            return tagFactory.requestTag();
        }
        return Integer.valueOf(System.identityHashCode(this));
    }

    public a(com.xunmeng.pinduoduo.category.b.a aVar, TagFactory tagFactory) {
        this.e = tagFactory;
        this.f8935a = aVar;
    }

    public void b(int i, int i2, int i3, int i4) {
        this.f = f.a();
        HashMap hashMap = new HashMap(8);
        l.I(hashMap, "opt_type", String.valueOf(i2));
        l.I(hashMap, "offset", "0");
        l.I(hashMap, "list_id", i + "_" + this.f);
        l.I(hashMap, "opt_id", String.valueOf(i));
        l.I(hashMap, "page_sn", "10028");
        l.I(hashMap, "count", "1");
        l.I(hashMap, "support_types", "0");
        if (i4 != 0) {
            l.I(hashMap, "selected_category_id", String.valueOf(i4));
        }
        l.I(hashMap, "content_goods_num", "4");
        if (i3 >= 0) {
            l.I(hashMap, "req_action_type", String.valueOf(i3));
            com.xunmeng.pinduoduo.category.e.b.b(hashMap, "req_list_action_type", String.valueOf(i3));
        }
        String str = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/caterham/query/subfenlei_gyl_label?" + aq.a(hashMap);
        com.xunmeng.pinduoduo.category.b.a aVar = this.f8935a;
        if (aVar != null && aVar.r()) {
            this.f8935a.s(ImString.get(R.string.app_category_loading_text));
        }
        HttpCall.get().method("get").tag(g()).url(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new com.xunmeng.pinduoduo.router.preload.c<com.xunmeng.pinduoduo.category.entity.a>() { // from class: com.xunmeng.pinduoduo.category.d.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i5, com.xunmeng.pinduoduo.category.entity.a aVar2) {
                if (aVar2 == null) {
                    if (a.this.f8935a != null && a.this.f8935a.r()) {
                        a.this.f8935a.u(null);
                    }
                } else if (a.this.f8935a != null && a.this.f8935a.r()) {
                    a.this.f8935a.t(i5, aVar2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.f8935a != null && a.this.f8935a.r()) {
                    a.this.f8935a.u(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i5, HttpError httpError) {
                if (a.this.f8935a != null && a.this.f8935a.r()) {
                    a.this.f8935a.v(i5, httpError);
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.router.preload.c, com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public com.xunmeng.pinduoduo.category.entity.a parseResponseString(String str2) throws Throwable {
                com.xunmeng.pinduoduo.category.entity.a aVar2 = (com.xunmeng.pinduoduo.category.entity.a) super.parseResponseString(str2);
                if (aVar2 != null) {
                    aVar2.j();
                }
                return aVar2;
            }
        }).build().execute();
    }
}
