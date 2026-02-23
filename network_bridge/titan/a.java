package com.xunmeng.pinduoduo.network_bridge.titan;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.basiccomponent.titan.ITitanMultiConnectStatusListener;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements ITitanMultiConnectStatusListener {

    /* renamed from: a  reason: collision with root package name */
    private ICommonCallBack<JSONObject> f18340a;
    private boolean b = false;
    private boolean c = false;

    @Override // com.xunmeng.basiccomponent.titan.ITitanMultiConnectStatusListener
    public void onMultiConnectStatusChange(int i, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bY\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str);
        boolean z = this.b;
        if (i != 52 && i != 51) {
            this.b = false;
        } else {
            this.b = true;
        }
        if (this.c || z != this.b) {
            this.c = false;
            if (this.f18340a != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("isConnected", this.b);
                    this.f18340a.invoke(0, jSONObject);
                } catch (Exception e) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074co\u0005\u0007%s", "0", l.s(e));
                }
            }
        }
    }

    public a(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.f18340a = iCommonCallBack;
    }
}
