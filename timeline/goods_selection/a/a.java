package com.xunmeng.pinduoduo.timeline.goods_selection.a;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.j;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.timeline.constant.b;
import com.xunmeng.pinduoduo.timeline.entity.MomentsGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public LiveData<c<MomentsGoodsListResponse>> a(Object obj, String str, String str2, final int i, int i2, int i3, final boolean z) {
        final j jVar = new j();
        JSONObject jSONObject = new JSONObject();
        if (i3 == 4) {
            try {
                jSONObject.put("key_words", str);
            } catch (Exception e) {
                PLog.e("Pdd.MomentsCommentGoodsRepository", "requestItemList", e);
            }
        }
        jSONObject.put("chat_group_id", str2);
        jSONObject.put("offset", i);
        jSONObject.put("size", i2);
        jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, i3);
        HttpCall.get().tag(obj).url(b.q()).params(jSONObject.toString()).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsGoodsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.a.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i4, MomentsGoodsListResponse momentsGoodsListResponse) {
                int i5;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075d4", "0");
                j jVar2 = jVar;
                if (z) {
                    i5 = 1;
                } else {
                    i5 = 3;
                }
                jVar2.setValue(new c(momentsGoodsListResponse, i5));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                int i4;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075d5", "0");
                j jVar2 = jVar;
                if (i == 0) {
                    i4 = 2;
                } else {
                    i4 = 4;
                }
                jVar2.setValue(new c(null, i4, -1, com.pushsdk.a.d));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i4, HttpError httpError) {
                int i5;
                int i6;
                String str3 = com.pushsdk.a.d;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075d6", "0");
                j jVar2 = jVar;
                if (i == 0) {
                    i5 = 2;
                } else {
                    i5 = 4;
                }
                if (httpError != null) {
                    i6 = httpError.getError_code();
                } else {
                    i6 = -1;
                }
                if (httpError != null) {
                    str3 = httpError.getError_msg();
                }
                jVar2.setValue(new c(null, i5, i6, str3));
            }
        }).build().execute();
        return jVar;
    }
}
