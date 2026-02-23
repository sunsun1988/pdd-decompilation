package com.xunmeng.pinduoduo.express.view;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.express.entry.NewShipping;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.meepo.core.base.d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14819a = false;
    private double c;
    private double d;
    private NewShipping e;
    private String f;

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d6 A[Catch: JSONException -> 0x0107, TryCatch #0 {JSONException -> 0x0107, blocks: (B:5:0x0034, B:8:0x0041, B:10:0x0067, B:12:0x0098, B:14:0x00a0, B:16:0x00a8, B:18:0x00af, B:21:0x00b7, B:24:0x00c2, B:26:0x00cd, B:28:0x00d6, B:29:0x00e8, B:9:0x0058), top: B:39:0x0034 }] */
    @Override // com.xunmeng.pinduoduo.meepo.core.base.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.xunmeng.pinduoduo.meepo.core.base.Page r7, com.aimi.android.hybrid.bridge.BridgeRequest r8, com.aimi.android.common.callback.ICommonCallBack<org.json.JSONObject> r9) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.express.view.a.b(com.xunmeng.pinduoduo.meepo.core.base.Page, com.aimi.android.hybrid.bridge.BridgeRequest, com.aimi.android.common.callback.ICommonCallBack):void");
    }

    public a(BaseFragment baseFragment, ExpressMapWebView expressMapWebView, NewShipping newShipping, double d, double d2) {
        this.e = newShipping;
        this.c = d;
        this.d = d2;
        expressMapWebView.a(baseFragment, this);
    }

    public a(BaseFragment baseFragment, ExpressMapWebView expressMapWebView, NewShipping newShipping, String str, double d, double d2) {
        this.e = newShipping;
        this.c = d;
        this.f = str;
        this.d = d2;
        expressMapWebView.a(baseFragment, this);
    }
}
