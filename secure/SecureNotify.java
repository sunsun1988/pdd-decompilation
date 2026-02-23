package com.xunmeng.pinduoduo.secure;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.number.api.PhoneNumberReportService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
@TitanHandler(biztypes = {10061, 10098, 40}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = false)
/* loaded from: classes.dex */
public class SecureNotify implements com.xunmeng.basiccomponent.titan.push.b, MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    private Boolean f20509a = false;

    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        String str;
        Map<String, String> map;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074M6\u0005\u0007%s\u0005\u0007%s", "0", titanPushMessage, Boolean.valueOf(b()));
        if (titanPushMessage != null && !TextUtils.isEmpty(titanPushMessage.msgBody) && (titanPushMessage.bizType == 10061 || titanPushMessage.bizType == 10098 || titanPushMessage.bizType == 40)) {
            if (AbTest.instance().isFlowControl("ab_limit_check_notify_5830", false) && !b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074M7", "0");
                return false;
            } else if (titanPushMessage.bizType == 40) {
                c(titanPushMessage.msgBody);
                return true;
            } else {
                String str2 = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/phantom/gbdbpdv/extra";
                String str3 = null;
                if (titanPushMessage.bizType == 10061) {
                    map = n.c("6", null);
                    str = "notifyType6Config";
                } else {
                    Map<String, String> c = n.c("7", null);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(c, "notify_body", titanPushMessage.msgBody);
                    str = "notifyType7Config";
                    map = c;
                }
                String b = ak.b(NewBaseApplication.getContext(), map);
                if (!TextUtils.isEmpty(b)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("encryptInfo", b);
                        str3 = jSONObject.toString();
                    } catch (JSONException unused) {
                    }
                    ak.e(str2, str3, str);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Mv", "0");
                }
            }
        }
        return false;
    }

    private boolean b() {
        if (this.f20509a == null) {
            this.f20509a = Boolean.valueOf(AppUtils.a(NewBaseApplication.getContext()));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.f20509a);
    }

    private void c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("instruction");
            final String string = jSONObject.getString("ticket");
            if (i == 1) {
                ((PhoneNumberReportService) Router.build("PhoneNumberReportService").getModuleService(PhoneNumberReportService.class)).report(string, new android.support.v4.util.c<String>() { // from class: com.xunmeng.pinduoduo.secure.SecureNotify.1
                    @Override // android.support.v4.util.c
                    /* renamed from: c */
                    public void accept(String str2) {
                        ak.e("/api/market/jurassic/auth_data/v2", new com.xunmeng.pinduoduo.cdn_test.a.a(string, str2).toString(), "auth_data");
                    }
                });
            }
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074MF", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -2008640565) {
            if (i == -844089281 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074N9", "0");
                this.f20509a = false;
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074MY", "0");
        this.f20509a = true;
    }

    public SecureNotify() {
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
    }
}
