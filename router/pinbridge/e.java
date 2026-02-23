package com.xunmeng.pinduoduo.router.pinbridge;

import android.content.Intent;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.interfaces.g;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e implements com.xunmeng.pinduoduo.web.o.a {

    /* renamed from: a  reason: collision with root package name */
    private g f20037a;

    @Override // com.xunmeng.pinduoduo.web.o.a
    public void onResult(int i, int i2, Intent intent) {
        JSONObject jSONObject;
        ICommonCallBack callbackFromKey = this.f20037a.getCallbackFromKey("am_forward");
        if (i2 != -1 || intent == null) {
            return;
        }
        if (intent.hasExtra("login_info") || intent.hasExtra("login_status")) {
            int i3 = 0;
            boolean a2 = j.a(intent, "login_status", false);
            String f = j.f(intent, "login_info");
            if (callbackFromKey != null) {
                if (!a2) {
                    i3 = 60006;
                }
                if (a2) {
                    try {
                        jSONObject = new JSONObject(f);
                    } catch (JSONException e) {
                        Logger.e("LoginPresenter", e);
                        return;
                    } catch (Exception e2) {
                        Logger.e("LoginPresenter", e2);
                        return;
                    }
                } else {
                    jSONObject = null;
                }
                callbackFromKey.invoke(i3, jSONObject);
            }
        }
    }

    public e(g gVar) {
        this.f20037a = gVar;
    }
}
