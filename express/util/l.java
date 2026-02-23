package com.xunmeng.pinduoduo.express.util;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    public static void a(Context context, Map<String, String> map, boolean z) {
        if (context == null) {
            return;
        }
        b(context, map, z);
    }

    public static void b(Context context, Map<String, String> map, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 8);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("title", com.xunmeng.pinduoduo.aop_defensor.l.h(map, "title"));
            jSONObject3.put("description", com.xunmeng.pinduoduo.aop_defensor.l.h(map, "desc"));
            jSONObject3.put("link_url", com.xunmeng.pinduoduo.aop_defensor.l.h(map, "shareUrl"));
            jSONObject3.put("thumb_url", com.xunmeng.pinduoduo.aop_defensor.l.h(map, "thumbUrl"));
            if (AbTest.instance().isFlowControl("ab_express_share_new_6200", true)) {
                String str = "psnl_goods_express_share.html";
                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "shareUrl");
                if (!TextUtils.isEmpty(str2)) {
                    String a2 = com.xunmeng.pinduoduo.net_base.hera.a.f.a(str2);
                    if (a2.startsWith("/")) {
                        a2 = "psnl_goods_express_share.html".replace("/", com.pushsdk.a.d);
                    }
                    if (!TextUtils.isEmpty(a2)) {
                        str = a2;
                    }
                }
                Logger.logI("ShippingShareUtil", "path=%s", "0", str);
                jSONObject3.put("msg_type", "page_share");
                jSONObject3.put("path", str);
            }
            jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("select_type", 2);
            jSONObject4.put("chat_show_type", 2);
            jSONObject4.put(BaseFragment.EXTRA_KEY_SCENE, "pdd_express");
            jSONObject4.put("multi_title", "选择聊天");
            jSONObject4.put("single_title", "选择聊天");
            jSONObject4.put("trans_type", 0);
            jSONObject4.put("can_select_none", false);
            jSONObject.put("share_type", 1);
            jSONObject.put("share_content_info", jSONObject2);
            jSONObject.put("selector_info", jSONObject4);
            Logger.logI("ShippingShareUtil", "shareData=" + jSONObject, "0");
            ai.b i = new ai.b().f((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "title")).g((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "desc")).h((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "thumbUrl")).v(new SpannableString(ImString.get(R.string.app_express_allow_friend_look_shipping))).i((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "shareUrl"));
            i.r(jSONObject.toString());
            ShareService.getInstance().showSharePopup(context, i.A(), c(z));
        } catch (Exception e) {
            PLog.i("ShippingShareUtil", e);
        }
    }

    private static List<AppShareChannel> c(boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        if (z) {
            arrayList.add(AppShareChannel.T_PXQ_CHAT);
        }
        return arrayList;
    }
}
