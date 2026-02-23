package com.xunmeng.pinduoduo.settings.impl;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.interfaces.ISettingService;
import com.xunmeng.pinduoduo.settings.a.a;
import com.xunmeng.pinduoduo.settings.a.b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SettingServiceImpl implements ISettingService {
    @Override // com.xunmeng.pinduoduo.interfaces.ISettingService
    public void bindWx(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        new a().i().f(new b.a() { // from class: com.xunmeng.pinduoduo.settings.impl.SettingServiceImpl.1
            @Override // com.xunmeng.pinduoduo.settings.a.b.a
            public void b(boolean z, boolean z2, String str) {
                int i;
                if (iCommonCallBack != null) {
                    JSONObject jSONObject = new JSONObject();
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    try {
                        jSONObject.put(Consts.ERRPR_CODE, i);
                        jSONObject.put(Consts.ERROR_MSG, str);
                    } catch (JSONException e) {
                        Logger.e("SettingServiceImpl", e);
                    }
                    iCommonCallBack.invoke(0, jSONObject);
                    Logger.logI("SettingServiceImpl", "bindWx.result" + jSONObject.toString(), "0");
                }
            }
        }).h(bridgeRequest.getContext());
    }
}
