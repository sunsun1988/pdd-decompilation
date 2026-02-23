package com.xunmeng.pinduoduo.order.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ad {
    public static JSONObject a() {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            String str = "1";
            if (AppUtils.h(NewBaseApplication.getContext(), "com.tencent.mobileqq")) {
                obj = "1";
            } else {
                obj = "0";
            }
            jSONObject.put("is_install_qq", obj);
            if (!AppUtils.h(NewBaseApplication.getContext(), "com.unionpay")) {
                str = "0";
            }
            jSONObject.put("is_install_unionpay", str);
        } catch (JSONException e) {
            Logger.e("PayExtendHelper", e);
        }
        return jSONObject;
    }
}
