package com.xunmeng.pinduoduo.almighty.ia1;

import android.util.SparseIntArray;
import com.xunmeng.almighty.isap1.model.JsApiTitanPushListenerRequest;
import com.xunmeng.almighty.isap1.model.JsApiTitanPushListenerResponse;
import com.xunmeng.b.a.a.b;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.log.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends b<JsApiTitanPushListenerRequest, JsApiTitanPushListenerResponse> {
    private static final String q = com.xunmeng.d.a.b.a.a("fHB+anJde3xwVXN4eGhwano=");
    private final SparseIntArray r;

    @Override // com.xunmeng.b.a.a.c
    public void k(com.xunmeng.almighty.sdk.a aVar) {
        for (int i = 0; i < this.r.size(); i++) {
            i.v(this.r.keyAt(i), this.r.valueAt(i));
        }
        this.r.clear();
    }

    public a() {
        super(q);
        this.r = new SparseIntArray();
    }

    @Override // com.xunmeng.b.a.a.b
    /* renamed from: m */
    public JsApiTitanPushListenerResponse h(com.xunmeng.almighty.sdk.a aVar, com.xunmeng.almighty.jsapi.core.b bVar, JsApiTitanPushListenerRequest jsApiTitanPushListenerRequest) {
        JsApiTitanPushListenerRequest.KeyListBean keyList = jsApiTitanPushListenerRequest.getKeyList();
        if (keyList == null) {
            return new JsApiTitanPushListenerResponse(2, "keyList is null");
        }
        int bizType = keyList.getBizType();
        if (this.r.indexOfKey(bizType) < 0) {
            return new JsApiTitanPushListenerResponse(2, "listener don't exist");
        }
        int i = this.r.get(bizType, -1);
        i.v(bizType, i);
        this.r.delete(bizType);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071R3\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(bizType), Integer.valueOf(i));
        return new JsApiTitanPushListenerResponse(0, null);
    }

    @Override // com.xunmeng.b.a.a.b
    /* renamed from: n */
    public JsApiTitanPushListenerResponse i(com.xunmeng.almighty.sdk.a aVar, final com.xunmeng.almighty.jsapi.core.b bVar, JsApiTitanPushListenerRequest jsApiTitanPushListenerRequest) {
        JsApiTitanPushListenerRequest.KeyListBean keyList = jsApiTitanPushListenerRequest.getKeyList();
        if (keyList == null) {
            return new JsApiTitanPushListenerResponse(2, "keyList is null");
        }
        final int bizType = keyList.getBizType();
        if (this.r.indexOfKey(bizType) >= 0) {
            return new JsApiTitanPushListenerResponse(2, "key is exist");
        }
        int o = i.o(bizType, new com.xunmeng.basiccomponent.titan.push.b() { // from class: com.xunmeng.pinduoduo.almighty.ia1.JsApiTitanPushListener$1
            @Override // com.xunmeng.basiccomponent.titan.push.b
            public boolean handleMessage(TitanPushMessage titanPushMessage) {
                if (titanPushMessage == null) {
                    return false;
                }
                Logger.logD(com.pushsdk.a.d, "\u0005\u00071R5\u0005\u0007%s", "0", titanPushMessage);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("bizType", bizType);
                    jSONObject2.put("bizType", titanPushMessage.bizType);
                    jSONObject2.put("subType", titanPushMessage.subBizType);
                    jSONObject2.put("msgId", titanPushMessage.msgId);
                    jSONObject2.put("payload", titanPushMessage.msgBody);
                    a.this.j(jSONObject, jSONObject2, bVar);
                    return true;
                } catch (JSONException e) {
                    Logger.e("Almighty.JsApiTitanPushListener", "onChange: ", e);
                    return false;
                }
            }
        });
        this.r.put(bizType, o);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rm\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(bizType), Integer.valueOf(o));
        return new JsApiTitanPushListenerResponse(0, null);
    }

    @Override // com.xunmeng.b.a.a.c
    /* renamed from: o */
    public JsApiTitanPushListenerResponse l(com.xunmeng.almighty.sdk.a aVar, com.xunmeng.almighty.jsapi.core.b bVar, JsApiTitanPushListenerRequest jsApiTitanPushListenerRequest) {
        JsApiTitanPushListenerResponse g = g(aVar, bVar, jsApiTitanPushListenerRequest, jsApiTitanPushListenerRequest.getType());
        if (g != null) {
            return g;
        }
        return new JsApiTitanPushListenerResponse(2, "invalid type");
    }
}
