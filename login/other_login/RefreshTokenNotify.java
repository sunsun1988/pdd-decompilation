package com.xunmeng.pinduoduo.login.other_login;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;
import org.json.JSONException;

/* compiled from: Pdd */
@TitanHandler(biztypes = {10142}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = true)
/* loaded from: classes.dex */
public class RefreshTokenNotify implements com.xunmeng.basiccomponent.titan.push.b {
    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        if (titanPushMessage != null && !TextUtils.isEmpty(titanPushMessage.msgBody) && titanPushMessage.bizType == 10142) {
            Logger.logI("Pdd.LoginRefreshTokenNotify", "receive refresh token notify:" + titanPushMessage, "0");
            try {
                if (!TextUtils.equals(k.a(titanPushMessage.msgBody).optString(GroupMemberFTSPO.UID), com.aimi.android.common.auth.b.g())) {
                    return false;
                }
            } catch (JSONException e) {
                Logger.e("Pdd.LoginRefreshTokenNotify", e);
            }
            if (com.xunmeng.pinduoduo.login.a.a.ah()) {
                com.xunmeng.pinduoduo.api_login.b.a.a().b().e(true, "titan");
            }
        }
        return false;
    }
}
