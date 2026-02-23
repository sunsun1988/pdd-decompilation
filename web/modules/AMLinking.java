package com.xunmeng.pinduoduo.web.modules;

import android.content.Intent;
import android.net.Uri;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMLinking {
    private Page page;

    @JsInterface(threadMode = JsThreadMode.UI)
    public void openURL(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        int optInt = bridgeRequest.optInt("type");
        String optString = bridgeRequest.optString(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
        if (optInt == 0) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(optString));
                if (AbTest.isTrue("ab_web_open_url_with_new_task_654", true)) {
                    intent.addFlags(268435456);
                }
                com.xunmeng.pinduoduo.sa.aop.b.a(bridgeRequest.getJsCore().getContext(), intent, "com.xunmeng.pinduoduo.web.modules.AMLinking#openURL");
            } catch (Exception unused) {
                iCommonCallBack.invoke(60101, null);
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075WS\u0005\u0007%s", "0", optString);
                return;
            }
        }
        iCommonCallBack.invoke(0, null);
    }

    public AMLinking(Page page) {
        this.page = page;
    }

    public AMLinking() {
    }
}
