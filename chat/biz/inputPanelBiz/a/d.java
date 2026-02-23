package com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a;

import android.app.Activity;
import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.h;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.j;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.d$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.popup.highlayer.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f9210a;

        AnonymousClass1(h hVar) {
            this.f9210a = hVar;
        }

        @Override // com.xunmeng.pinduoduo.popup.highlayer.e
        public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
            super.e(aVar, popupState, popupState2);
            if (popupState2 != null && popupState2.getState() == PopupState.IMPRN.getState()) {
                final HashMap hashMap = new HashMap();
                l.I(hashMap, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, "show");
                m.a(this.f9210a, new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.e

                    /* renamed from: a  reason: collision with root package name */
                    private final Map f9211a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((h) obj).a(false, this.f9211a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9211a = hashMap;
                    }
                });
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.d$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.popup.highlayer.a.a {
        final /* synthetic */ h b;

        AnonymousClass2(h hVar) {
            this.b = hVar;
        }

        @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
        public void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                final HashMap hashMap = new HashMap();
                l.I(hashMap, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, "click");
                if (jSONObject.optBoolean("success")) {
                    m.a(this.b, new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.f

                        /* renamed from: a  reason: collision with root package name */
                        private final Map f9212a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((h) obj).a(true, this.f9212a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9212a = hashMap;
                        }
                    });
                } else {
                    m.a(this.b, new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.g

                        /* renamed from: a  reason: collision with root package name */
                        private final Map f9213a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((h) obj).a(false, this.f9213a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9213a = hashMap;
                        }
                    });
                }
            }
        }
    }

    public static void a(String str, Context context, h<Boolean> hVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", str);
        } catch (JSONException e) {
            PLog.logE("ShowCouponHelper", "requestCoupon " + e.getMessage(), "0");
        }
        j.w().b(com.xunmeng.pinduoduo.apollo.a.l().y("lego.goods_favor_coupon_list", "legofe_goods_favor_coupon_list.html?lego_type=v8&lego_minversion=5.64.0&lego_ssr_api=%2Fapi%2Fgoods_favor_coupon_list%2Fget_config")).e(jSONObject).c("goods_favor_coupon_list_popup").r(new AnonymousClass2(hVar)).s(new AnonymousClass1(hVar)).o(500).A((Activity) context);
    }
}
