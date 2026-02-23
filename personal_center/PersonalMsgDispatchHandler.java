package com.xunmeng.pinduoduo.personal_center;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PersonalMsgDispatchHandler implements com.xunmeng.basiccomponent.titan.push.b {
    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        if (titanPushMessage != null && !TextUtils.isEmpty(titanPushMessage.msgBody)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lC\u0005\u0007%s", "0", titanPushMessage.msgBody);
            try {
                JSONObject a2 = k.a(titanPushMessage.msgBody);
                Message0 message0 = new Message0("app_personal_message_titan_red_dot");
                message0.payload = a2;
                MessageCenter.getInstance().send(message0);
                a(a2);
            } catch (JSONException e) {
                Logger.logI("Personal.MsgDispatchHandler", "JSONException:" + e, "0");
            }
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ll", "0");
        Logger.logI("Personal.MsgDispatchHandler", "titanPushMessage:" + titanPushMessage, "0");
        return false;
    }

    public static void a(final JSONObject jSONObject) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "PersonalMsgDispatchHandler#updateBottomRed", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.PersonalMsgDispatchHandler.1
            @Override // java.lang.Runnable
            public void run() {
                int optInt;
                JSONObject optJSONObject = jSONObject.optJSONObject(CommentInfo.CARD_COMMENT);
                JSONObject optJSONObject2 = jSONObject.optJSONObject("order_un_comment");
                if (optJSONObject2 != null && (optInt = optJSONObject2.optInt("bottom_type")) != 0) {
                    int optInt2 = optJSONObject2.optInt("number");
                    a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("badge_comment");
                    if (g != null) {
                        if (optInt == 1) {
                            g.c(optInt2);
                        } else if (optInt == 2) {
                            g.e();
                        }
                    }
                } else if (optJSONObject != null) {
                    int optInt3 = optJSONObject.optInt("number");
                    int optInt4 = optJSONObject.optInt("type");
                    a.C0390a g2 = com.xunmeng.pinduoduo.app_badge.a.g("badge_comment");
                    if (g2 != null) {
                        if (optInt4 == 7) {
                            g2.c(optInt3);
                        } else if (optInt4 == 0) {
                            g2.c(0);
                        }
                    }
                }
            }
        });
    }
}
