package com.xunmeng.pinduoduo.network_bridge.titan;

import com.aimi.android.common.callback.ICommonCallBack;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.push.d;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements d {
    private ICommonCallBack<JSONObject> c;

    @Override // com.xunmeng.basiccomponent.titan.push.d
    public boolean a(String str) {
        if (this.c == null) {
            return false;
        }
        PLog.logD("WebTitanUnicastHandler", "handleAction : " + str, "0");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("payload", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", jSONObject);
            this.c.invoke(0, jSONObject2);
            return true;
        } catch (Exception e) {
            PLog.i("WebTitanUnicastHandler", e);
            return false;
        }
    }

    public void b(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.c = iCommonCallBack;
    }
}
