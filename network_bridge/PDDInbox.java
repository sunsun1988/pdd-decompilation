package com.xunmeng.pinduoduo.network_bridge;

import android.os.SystemClock;
import android.util.SparseArray;
import com.aimi.android.common.build.b;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDInbox extends c {
    private SparseArray<com.xunmeng.pinduoduo.common.b.a> b;

    @Override // com.aimi.android.hybrid.f.c, com.aimi.android.hybrid.f.a
    public void onDestroy() {
        if (this.b != null && AbTest.instance().isFlowControl("ab_web_unregister_inbox_4400", true)) {
            for (int i = 0; i < this.b.size(); i++) {
                int keyAt = this.b.keyAt(i);
                b(keyAt, this.b.get(keyAt));
                PLog.logD(com.pushsdk.a.d, "\u0005\u00074bI\u0005\u0007%s", "0", Integer.valueOf(keyAt));
            }
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void register(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("receiver");
        int optInt = bridgeRequest.optInt("type", -1);
        if (this.b == null) {
            this.b = new SparseArray<>();
        }
        PDDTitanPush.monitorRegisterType("PDDInbox", optInt, optInt);
        com.xunmeng.pinduoduo.common.b.a aVar = this.b.get(optInt);
        if (aVar == null) {
            aVar = new com.xunmeng.pinduoduo.common.b.a(SystemClock.elapsedRealtime());
            this.b.put(optInt, aVar);
        }
        aVar.b(optBridgeCallback);
        a(optInt, aVar);
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void unregister(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        int optInt = bridgeRequest.optInt("type", -1);
        if (this.b == null) {
            this.b = new SparseArray<>();
        }
        com.xunmeng.pinduoduo.common.b.a aVar = this.b.get(optInt);
        if (aVar != null) {
            b(optInt, aVar);
            this.b.remove(optInt);
        }
        iCommonCallBack.invoke(0, null);
    }

    private void a(int i, com.xunmeng.pinduoduo.common.b.a aVar) {
        if (b.i()) {
            com.xunmeng.basiccomponent.titan.inbox.b.d(i, aVar);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074c6", "0");
        }
    }

    private void b(int i, com.xunmeng.pinduoduo.common.b.a aVar) {
        if (b.i()) {
            com.xunmeng.basiccomponent.titan.inbox.b.e(i, aVar);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074c6", "0");
        }
    }
}
