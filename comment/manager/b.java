package com.xunmeng.pinduoduo.comment.manager;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.comment.model.CommentCameraPageParams;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.util.x;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void bm(com.xunmeng.pinduoduo.comment.model.c cVar, boolean z);

        void bn();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.manager.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0585b {
        void b(com.xunmeng.pinduoduo.comment.model.h hVar);
    }

    public static void b(final Context context, String str, final InterfaceC0585b interfaceC0585b) {
        Logger.logI("CameraReviewInfoDataSource", "getRecommendEffectInfo.goodsid=" + str, "0");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("sdk_version", com.xunmeng.pdd_av_foundation.chris_api.b.f3546a.getEffectSdkVersion());
            jSONObject2.put("biz_type", 29);
            jSONObject2.put("tab_id", 0);
            jSONObject2.put("page_size", 50);
            jSONObject.put("ext_params", jSONObject2);
            jSONObject.put("goods_id", str);
        } catch (JSONException e) {
            Logger.logI("CameraReviewInfoDataSource", Log.getStackTraceString(e), "0");
        }
        HttpCall.get().url(com.xunmeng.pinduoduo.comment.g.b.d()).params(jSONObject.toString()).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.comment.model.h>() { // from class: com.xunmeng.pinduoduo.comment.manager.b.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public com.xunmeng.pinduoduo.comment.model.h parseResponseString(String str2) throws Throwable {
                Logger.logI("CameraReviewInfoDataSource", "getRecommendEffectInfo.parseResponseString:" + str2, "0");
                return (com.xunmeng.pinduoduo.comment.model.h) super.parseResponseString(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.comment.model.h hVar) {
                if (x.a(context) && hVar != null) {
                    interfaceC0585b.b(hVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ap", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                Logger.logI("CameraReviewInfoDataSource", "getRecommendEffectInfo:onResponseError, code = " + i, "0");
            }
        }).build().execute();
    }

    public static void a(final BaseFragment baseFragment, final a aVar) {
        String str;
        final CommentCameraViewModel a2 = CommentCameraViewModel.a(baseFragment.getActivity());
        CommentCameraPageParams e = a2.b().e();
        String str2 = "0";
        if (!TextUtils.isEmpty(e.goodsId) && !TextUtils.isEmpty(e.orderSn)) {
            if (e.reviewSource != 25) {
                str = "1";
            } else {
                str = "2";
            }
            HashMap<String, String> hashMap = new HashMap<>(5);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goods_id", e.goodsId);
            if (e.isAdditional) {
                str2 = "1";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "is_additional", str2);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "channel", "1");
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.PAGE_SOURCE, str);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "order_sn", e.orderSn);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "page_sn", "53494");
            HttpCall.get().url(com.xunmeng.pinduoduo.comment.g.b.c()).params(hashMap).method("POST").tag(baseFragment.requestTag()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.comment.model.c>() { // from class: com.xunmeng.pinduoduo.comment.manager.b.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public com.xunmeng.pinduoduo.comment.model.c parseResponseString(String str3) throws Throwable {
                    Logger.logI("CameraReviewInfoDataSource", "getCameraReviewInfo.parseResponseString: " + str3, "0");
                    return (com.xunmeng.pinduoduo.comment.model.c) super.parseResponseString(str3);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.comment.model.c cVar) {
                    if (!x.a(BaseFragment.this.getContext())) {
                        return;
                    }
                    a2.b().g(cVar);
                    aVar.bm(cVar, true);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    aVar.bn();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073aq", "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    String str3;
                    super.onResponseError(i, httpError);
                    aVar.bn();
                    if (("getCameraReviewInfo.onResponseError: " + httpError) != null) {
                        str3 = httpError.toString();
                    } else {
                        str3 = com.pushsdk.a.d;
                    }
                    Logger.logI("CameraReviewInfoDataSource", str3, "0");
                }
            }).build().execute();
            return;
        }
        Logger.logI("CameraReviewInfoDataSource", "gooosid = " + e.goodsId + ", ordersn = " + e.orderSn, "0");
    }
}
