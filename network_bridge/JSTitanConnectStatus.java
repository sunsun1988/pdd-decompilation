package com.xunmeng.pinduoduo.network_bridge;

import android.util.SparseArray;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSTitanConnectStatus extends c {
    private SparseArray<ArrayList<Integer>> b = new SparseArray<>();

    @Override // com.aimi.android.hybrid.f.c, com.aimi.android.hybrid.f.a
    public void onDestroy() {
        SparseArray<ArrayList<Integer>> sparseArray = this.b;
        if (sparseArray != null && sparseArray.size() > 0) {
            for (int i = 0; i < this.b.size(); i++) {
                int keyAt = this.b.keyAt(i);
                ArrayList<Integer> valueAt = this.b.valueAt(i);
                if (valueAt != null && l.v(valueAt) > 0) {
                    for (int i2 = 0; i2 < l.v(valueAt); i2++) {
                        Integer num = (Integer) l.z(valueAt, i2);
                        if (num != null) {
                            i.q(keyAt, p.b(num));
                        }
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074cA\u0005\u0007%d", "0", Integer.valueOf(keyAt));
                }
            }
        }
    }

    @JsInterface
    public void register(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (iCommonCallBack == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074bK", "0");
            return;
        }
        ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("receiver");
        if (optBridgeCallback == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074c3", "0");
            return;
        }
        int optInt = bridgeRequest.optInt("linkType", -1);
        int p = i.p(optInt, new com.xunmeng.pinduoduo.network_bridge.titan.a(optBridgeCallback));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074c4\u0005\u0007%d", "0", Integer.valueOf(optInt));
        ArrayList<Integer> arrayList = this.b.get(optInt);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.b.put(optInt, arrayList);
        }
        arrayList.add(Integer.valueOf(p));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("receiverId", p);
        } catch (Exception e) {
            PLog.logE("JSTitanConnectStatus", "e:%s", "0", l.s(e));
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void unregister(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (iCommonCallBack == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074cf", "0");
            return;
        }
        int optInt = bridgeRequest.optInt("linkType");
        int optInt2 = bridgeRequest.optInt("receiverId", -1);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074cz\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(optInt), Integer.valueOf(optInt2));
        i.q(optInt, optInt2);
        ArrayList<Integer> arrayList = this.b.get(optInt);
        if (arrayList != null) {
            arrayList.remove(Integer.valueOf(optInt2));
        }
        iCommonCallBack.invoke(0, null);
    }
}
