package com.xunmeng.pinduoduo.wallet.thirdpartyweb;

import android.text.TextUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.android.uno_api.IThirdPartyWebPlugin;
import com.android.uno_api.b;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletThirdPartyPlugin implements IThirdPartyWebPlugin {
    private a bankHostSubTitleRegistry;

    private a getBankHostSubTitleRegistry() {
        if (this.bankHostSubTitleRegistry == null) {
            this.bankHostSubTitleRegistry = new a();
        }
        return this.bankHostSubTitleRegistry;
    }

    @Override // com.android.uno_api.IThirdPartyWebPlugin
    public Map<Object, String[]> getGlobalJsApiModuleObject() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, AMNotification.get(), new String[]{"JSNotification"});
        return hashMap;
    }

    @Override // com.android.uno_api.IThirdPartyWebPlugin
    public Map<String, String> getJsApiMap() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "JSNetwork", "com.xunmeng.pinduoduo.network_bridge.AMNetwork");
        l.I(hashMap, "JSNavigation", "com.xunmeng.pinduoduo.router.pinbridge.AMNavigator");
        l.I(hashMap, "JSDuoduoWallet", "com.xunmeng.pinduoduo.wallet.PDDWalletPayApi");
        l.I(hashMap, "AMDevice.deviceInfo", "com.xunmeng.pinduoduo.base_pinbridge.AMDevice");
        l.I(hashMap, "AMDevice.vibrateShort", "com.xunmeng.pinduoduo.base_pinbridge.AMDevice");
        l.I(hashMap, "AMApplication.check", "com.xunmeng.pinduoduo.base_pinbridge.AMApplication");
        l.I(hashMap, "JSKeyboard", "com.xunmeng.pinduoduo.base_pinbridge.JSKeyboard");
        l.I(hashMap, "JSFaceDetect", "com.xunmeng.pinduoduo.wallet.JSFaceDetectApi");
        l.I(hashMap, "WebScene", "com.xunmeng.pinduoduo.web.modules.WebScene");
        l.I(hashMap, "JSDuoduoWallet.authorizePassword", "com.xunmeng.pinduoduo.wallet.jsapi.JSWalletApi");
        l.I(hashMap, "JSDuoduoWallet.ocrExecuteRecogTask", "com.xunmeng.pinduoduo.wallet.jsapi.JSWalletApi");
        l.I(hashMap, "JSDuoduoWallet.biometryContract", "com.xunmeng.pinduoduo.wallet.jsapi.JSWalletApi");
        return hashMap;
    }

    @Override // com.android.uno_api.IThirdPartyWebPlugin
    public Map getJavaScriptInterfaces(Page page) {
        return b.a(this, page);
    }

    @Override // com.android.uno_api.IThirdPartyWebPlugin
    public Map getJsApiModuleObject() {
        return b.c(this);
    }

    @Override // com.android.uno_api.IThirdPartyWebPlugin
    public String getSubTitleForUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075NQ\u0005\u0007%s", "0", str);
            return null;
        }
        return getBankHostSubTitleRegistry().a(str);
    }

    @Override // com.android.uno_api.IThirdPartyWebPlugin
    public boolean shouldOverrideUrlLoading(String str, Page page) {
        return b.b(this, str, page);
    }
}
