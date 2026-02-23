package com.xunmeng.pinduoduo.wallet.common.card;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import java.lang.ref.SoftReference;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class m {
    protected String mWebBindBizId;
    protected String mWebBindLink;

    protected abstract String TAG();

    protected abstract boolean hitWebBindPage(String str);

    private boolean sendPageRemoveMessage(PageStack pageStack) {
        String str;
        String TAG = TAG();
        StringBuilder sb = new StringBuilder();
        sb.append("[sendPageRemoveMessage] page url = ");
        if (pageStack != null) {
            str = pageStack.getPageUrl();
        } else {
            str = "page null";
        }
        sb.append(str);
        Logger.logI(TAG, sb.toString(), "0");
        if (pageStack != null && hitWebBindPage(pageStack.page_url)) {
            Logger.logI(TAG(), "\u0005\u00075Et", "0");
            Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
            message0.put("page_hash", Integer.valueOf(pageStack.page_hash));
            MessageCenter.getInstance().send(message0);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void removeTopWebBindPage() {
        List<SoftReference<Activity>> j = com.xunmeng.pinduoduo.util.a.f().j();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(j);
        Logger.logI(TAG(), "[removeTopFastBindPageNew] called with stack size: " + u, "0");
        if (u > 0) {
            for (int i = u - 1; i >= 0; i--) {
                SoftReference softReference = (SoftReference) com.xunmeng.pinduoduo.aop_defensor.l.y(j, i);
                if (softReference != null) {
                    Activity activity = (Activity) softReference.get();
                    if ((activity instanceof BaseActivity) && sendPageRemoveMessage(((BaseActivity) activity).getPageStack())) {
                        Logger.logI(TAG(), "[removeTopFastBindPageNew] exec: " + i, "0");
                        return;
                    }
                }
            }
            return;
        }
        Logger.logW(TAG(), "\u0005\u00075Ek", "0");
    }
}
