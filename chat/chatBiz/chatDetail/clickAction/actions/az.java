package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class az extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        JsonObject params = getParams();
        if (params == null) {
            return;
        }
        String j = com.xunmeng.pinduoduo.basekit.util.l.j(params, "lego_template_name");
        if (TextUtils.isEmpty(j)) {
            return;
        }
        String j2 = com.xunmeng.pinduoduo.basekit.util.l.j(params, "lego_user_info");
        String j3 = com.xunmeng.pinduoduo.basekit.util.l.j(params, "lego_param");
        String j4 = com.xunmeng.pinduoduo.basekit.util.l.j(params, "lego_data");
        String j5 = com.xunmeng.pinduoduo.basekit.util.l.j(params, "page_info");
        int q = com.xunmeng.pinduoduo.basekit.util.l.q(params, "activity_style");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activity_style_", q);
            jSONObject.put("lego_template_name", j);
            jSONObject.put("lego_user_info", j2);
            jSONObject.put("lego_param", j3);
            jSONObject.put("lego_data", j4);
            jSONObject.put("page_info", j5);
            RouterService.getInstance().builder(aVar.e(), "message_box_menu_alert.html").s(jSONObject).r();
        } catch (Exception e) {
            PLog.i("AccountFillClickAction", e);
        }
    }
}
