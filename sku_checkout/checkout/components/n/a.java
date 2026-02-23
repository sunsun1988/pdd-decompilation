package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21369a;
    private InterfaceC0867a b;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0867a {
        void a(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void multiChoose(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        InterfaceC0867a interfaceC0867a;
        if (!com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, f21369a, false, 12908).f1422a && (interfaceC0867a = this.b) != null) {
            interfaceC0867a.a(bridgeRequest, iCommonCallBack);
        }
    }

    public a(InterfaceC0867a interfaceC0867a) {
        this.b = interfaceC0867a;
    }
}
