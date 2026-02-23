package com.xunmeng.pinduoduo.mall.search;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.mall.entity.MallSearchHotWords;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    public aa f17863a;

    public void c(BaseFragment baseFragment, String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pdduid", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mallid", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msn", str3);
        HttpCall.get().method("GET").tag(baseFragment.requestTag()).url(ah.e(hashMap)).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<MallSearchHotWords>() { // from class: com.xunmeng.pinduoduo.mall.search.v.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, MallSearchHotWords mallSearchHotWords) {
                v.this.f17863a.F(mallSearchHotWords);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
            }
        }).build().execute();
    }

    public void b(aa aaVar) {
        this.f17863a = aaVar;
    }
}
