package com.xunmeng.pinduoduo.app_pay.core.b.a.j;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.titan.inbox.InboxMessage;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.xunmeng.basiccomponent.titan.inbox.a {
    public h b;
    private String f;

    public void d() {
        com.xunmeng.basiccomponent.titan.inbox.b.e(3, this);
    }

    private void g(final JSONObject jSONObject) {
        com.xunmeng.pinduoduo.app_pay.f.a("WechatPapPayInbox#dispatchToMainThread", new Runnable() { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.j.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.b.g(jSONObject, 1);
            }
        });
    }

    private JSONObject h(InboxMessage inboxMessage) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cv", "0");
        if (inboxMessage != null && !TextUtils.isEmpty(inboxMessage.getContent())) {
            try {
                JSONObject a2 = k.a(inboxMessage.getContent());
                if (!TextUtils.equals(com.xunmeng.pinduoduo.pay_core.f.e("WechatPapPayInbox", a2, "order_sn"), this.f)) {
                    return null;
                }
                return a2;
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return null;
    }

    public void c() {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072c4", "0");
        com.xunmeng.basiccomponent.titan.inbox.b.d(3, this);
    }

    public c(String str) {
        this.f = str;
    }

    @Override // com.xunmeng.basiccomponent.titan.inbox.a
    public boolean a(InboxMessage inboxMessage) {
        JSONObject h = h(inboxMessage);
        if (h != null && this.b != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bQ\u0005\u0007%s", "0", String.valueOf(h));
            g(h);
            return true;
        }
        return false;
    }

    public void e() {
        if (com.xunmeng.pinduoduo.app_pay.a.g()) {
            d();
        }
    }
}
