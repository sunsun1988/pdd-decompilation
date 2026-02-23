package com.xunmeng.pinduoduo.social.common.util;

import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bk {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22134a;

    public static void b(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, null, f22134a, true, 23328).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("module_type", i);
            jSONObject.put("op_type", i2);
        } catch (JSONException e) {
            PLog.e("ModuleOperateUtils", "markModuleOperate", e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        method.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/social/timeline/addition/module/mark/operate").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).build().execute();
    }
}
