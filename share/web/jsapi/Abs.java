package com.xunmeng.pinduoduo.share.web.jsapi;

import android.content.Context;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.Bridge;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.share.web.WebShare;
import com.xunmeng.pinduoduo.share.web.r;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
abstract class Abs extends com.xunmeng.pinduoduo.meepo.core.base.a {
    final BaseFragment mFragment;
    final WebShare mWebShare;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebShare.a wrapDataProvider(final BridgeRequest bridgeRequest) {
        return new WebShare.a() { // from class: com.xunmeng.pinduoduo.share.web.jsapi.Abs.1
            @Override // com.xunmeng.pinduoduo.share.web.WebShare.a
            public r<JSONObject> d(JSONObject jSONObject, String str) {
                ICommonCallBack<JSONObject> l;
                try {
                    Bridge g = bridgeRequest.getHybrid().g();
                    if (g != null && (l = com.aimi.android.hybrid.c.a.l(g, jSONObject, str)) != null) {
                        l.getClass();
                        return c.b(l);
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            }

            @Override // com.xunmeng.pinduoduo.share.web.WebShare.a
            public Context a() {
                return Abs.this.mFragment.getContext();
            }

            @Override // com.xunmeng.pinduoduo.share.web.WebShare.a
            public String b() {
                return PreRenderUtil.v(Abs.this.page);
            }

            @Override // com.xunmeng.pinduoduo.share.web.WebShare.a
            public r<JSONObject> c(String str) {
                ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback(str);
                if (optBridgeCallback == null) {
                    return null;
                }
                optBridgeCallback.getClass();
                return b.b(optBridgeCallback);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Abs(Page page) {
        setPage(page);
        this.mFragment = (BaseFragment) page.l();
        this.mWebShare = new WebShare();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
