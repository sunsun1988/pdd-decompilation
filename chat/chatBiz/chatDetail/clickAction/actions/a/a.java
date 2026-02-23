package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.a;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.base.c.d;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public void b(ClickAction clickAction, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message, JsonObject jsonObject) {
        if (jsonObject != null && jsonObject.has("trace_info")) {
            JsonObject asJsonObject = jsonObject.getAsJsonObject("trace_info");
            c(clickAction, aVar, d.b(asJsonObject, "AutoAdTrackAction"));
            d(message, asJsonObject);
            return;
        }
        c(clickAction, aVar, null);
    }

    public static void d(Message message, JsonObject jsonObject) {
        l.I(message.getTempExt(), "msg_add_fetch_extra_content", jsonObject.toString());
    }

    public static String e(Message message) {
        Map<String, Object> tempExt = message.getTempExt();
        if (tempExt.containsKey("msg_add_fetch_extra_content")) {
            return (String) l.h(tempExt, "msg_add_fetch_extra_content");
        }
        return null;
    }

    public boolean a(ClickAction clickAction, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        String e = e(message);
        PLog.logI("AutoAdTrackAction", "preFetchAction: cache data is " + e, "0");
        if (!TextUtils.isEmpty(e)) {
            c(clickAction, aVar, d.a(e, "AutoAdTrackAction"));
            return true;
        }
        return false;
    }

    protected void c(ClickAction clickAction, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Map<String, String> map) {
        Map<String, String> a2;
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(aVar.e());
        String value = clickAction.getValue("track_map_info");
        if (!TextUtils.isEmpty(value) && (a2 = d.a(value, "AutoAdTrackAction")) != null && !a2.isEmpty()) {
            with.append(a2);
        }
        if (map != null && !map.isEmpty()) {
            with.append(map);
        }
        PLog.logI("AutoAdTrackAction", "track map is " + JSONFormatUtils.toJson(with.getEventMap()), "0");
        if (l.R("true", clickAction.getValue("is_click"))) {
            with.click().track();
        } else {
            with.impr().track();
        }
    }
}
