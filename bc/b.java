package com.xunmeng.pinduoduo.bc;

import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static b c;
    private a d;

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    public a b() {
        if (this.d != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076cR", "0");
            return this.d;
        }
        synchronized (this) {
            a aVar = this.d;
            if (aVar != null) {
                return aVar;
            }
            try {
                a aVar2 = (a) Class.forName("com.xunmeng.pinduoduo.web.AppWebApiImpl").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                this.d = aVar2;
                return aVar2;
            } catch (Exception e) {
                Logger.e("Uno.AppWebApiManager", "AppWebApi: catch exception", e);
                return new a() { // from class: com.xunmeng.pinduoduo.bc.b.1
                    @Override // com.xunmeng.pinduoduo.bc.a
                    public JSONObject checkInsetPageArgs(JSONObject jSONObject) {
                        return checkInsetPageArgs(jSONObject, false, true, false);
                    }

                    @Override // com.xunmeng.pinduoduo.bc.a
                    public JSONObject checkInsetPageArgs(JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
                        if (jSONObject == null) {
                            return new JSONObject();
                        }
                        return jSONObject;
                    }

                    @Override // com.xunmeng.pinduoduo.bc.a
                    public void addThirdPartyWebParams(ForwardProps forwardProps, String str) {
                    }

                    @Override // com.xunmeng.pinduoduo.bc.a
                    public String getCurrentCoreName() {
                        return null;
                    }

                    @Override // com.xunmeng.pinduoduo.bc.a
                    public String getCurrentCoreVersion() {
                        return null;
                    }

                    @Override // com.xunmeng.pinduoduo.bc.a
                    public Pair<String, String> getCurrentPreRenderStatus() {
                        return null;
                    }

                    @Override // com.xunmeng.pinduoduo.bc.a
                    public String getSystemUserAgent() {
                        return null;
                    }
                };
            }
        }
    }

    private b() {
    }
}
