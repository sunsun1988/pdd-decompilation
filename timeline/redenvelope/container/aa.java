package com.xunmeng.pinduoduo.timeline.redenvelope.container;

import android.app.Activity;
import android.net.Uri;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.timeline.redenvelope.entity.RedEnvelopePageParams;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(x xVar, JSONObject jSONObject) {
        if (xVar != null) {
            xVar.e(jSONObject);
        }
    }

    public static void a(Activity activity, RedEnvelopePageParams redEnvelopePageParams, x xVar) {
        if (!com.xunmeng.pinduoduo.util.a.d(activity) && redEnvelopePageParams != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from_popup_scene", "accept_friend_red_envelope");
                jSONObject2.put("mark_scid", redEnvelopePageParams.getOwnerScid());
                jSONObject.put("red_info", jSONObject2.toString());
                String json = JSONFormatUtils.toJson(redEnvelopePageParams.getInfo());
                if (AbTest.instance().isFlowControl("ab_timeline_encode_open_result_6280", true)) {
                    jSONObject.put("open_result", Uri.encode(json));
                } else {
                    jSONObject.put("open_result", json);
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            b(activity, jSONObject, xVar);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mw", "0");
    }

    public static void b(Activity activity, JSONObject jSONObject, final x xVar) {
        bj.f(activity, Configuration.getInstance().getConfiguration("timeline.red_package_result_popup", "pxq_vendor_red_packet_result_popup.html?lego_type=v8&lego_ssr_api=/api/social_lego_b/get_config/pxq_vendor_red_packet_result_popup&lego_minversion=5.84.0&minversion=5.84.0&lego_cache_enable=1"), "Pdd.RedEnvelopeResultPopupUtils", jSONObject.toString(), true, true, "pxq_vendor_red_packet_result_popup", new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.container.aa.1
            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str) {
                x xVar2 = x.this;
                if (xVar2 != null) {
                    xVar2.c();
                }
            }

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                x xVar2;
                if (popupState2 == PopupState.IMPRN) {
                    x xVar3 = x.this;
                    if (xVar3 != null) {
                        xVar3.b();
                    }
                } else if (popupState2 == PopupState.DISMISSED && (xVar2 = x.this) != null) {
                    xVar2.d();
                }
            }
        }, new com.xunmeng.pinduoduo.popup.highlayer.a.a(xVar) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.container.ab
            private final x b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject2) {
                aa.c(this.b, jSONObject2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = xVar;
            }
        });
    }
}
