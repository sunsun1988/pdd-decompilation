package com.xunmeng.pinduoduo.popup.container;

import android.graphics.Rect;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    private static String b = "UniPopup.PopLayerUtils";

    public static JSONObject a(b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", bVar.a());
            jSONObject.put("display_type", bVar.d());
            Rect b2 = bVar.b();
            com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
            aVar.c(LivePlayUrlEntity.PLUS_SIGN, b2.left);
            aVar.c("y", b2.top);
            aVar.c("width", b2.right);
            aVar.c("height", b2.bottom);
            jSONObject.put("frame", aVar.f());
            return jSONObject;
        } catch (Exception e) {
            Logger.e(b, "exception when build json object", e);
            return null;
        }
    }
}
