package com.xunmeng.pinduoduo.classification.d;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.g;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static List<AppShareChannel> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_PDD_CIRCLE);
        arrayList.add(AppShareChannel.T_QQ);
        arrayList.add(AppShareChannel.T_QQ_ZONE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        return arrayList;
    }

    private static ai d() {
        ai A = new ai.b().A();
        if (com.xunmeng.pinduoduo.classification.j.a.l()) {
            A.z = e();
        }
        A.n = ImString.get(R.string.app_classification_all_category_title);
        A.q = "classification.html";
        A.o = ImString.get(R.string.app_base_category_share_desc);
        A.p = ImString.get(R.string.app_base_category_share_logo_url);
        return A;
    }

    private static String e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", ImString.get(R.string.app_classification_all_category_title));
            jSONObject.put("type", 4);
            jSONObject.put("thumb_url", ImString.get(R.string.app_base_category_share_logo_url));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("link_url", "classification.html");
            jSONObject.put("extra", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("show_create_group", true);
            jSONObject3.put("type", 8);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("msg_type", "page_share");
            jSONObject4.put("path", "classification.html");
            jSONObject4.put("title", ImString.get(R.string.app_classification_all_category_title));
            jSONObject4.put("thumb_url", ImString.get(R.string.app_base_category_share_logo_url));
            jSONObject4.put("link_url", "classification.html");
            jSONObject3.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject4);
            jSONObject.put("pxq_friends_info", jSONObject3);
        } catch (Exception e) {
            Logger.e("ClassificationShareHelper", e);
        }
        return jSONObject.toString();
    }

    private static void c(Context context) {
        ShareService.getInstance().showSharePopup(context, d(), b(), new g() { // from class: com.xunmeng.pinduoduo.classification.d.c.1
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, ai aiVar, v vVar) {
                super.d(appShareChannel, aiVar, vVar);
                if (appShareChannel == AppShareChannel.T_QQ || appShareChannel == AppShareChannel.T_QQ_ZONE) {
                    aiVar.q += "?_wv=1";
                    if (appShareChannel == AppShareChannel.T_QQ_ZONE) {
                        aiVar.p += "!share_v2";
                    }
                }
                vVar.f();
            }
        }, null);
    }

    public static void a(Context context) {
        c(context);
    }
}
