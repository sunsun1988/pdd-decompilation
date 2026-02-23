package com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class VerifyAuthTokenProcessor {
    private static String TAG = "VerifyAuthTokenProcessor";
    private static final int kVerifyAuthToken = 54001;
    private static long lastRecvTokenTime;
    private static String verifyAuthToken;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class VerifyAuthTokenModel {
        public int error_code;
        public String verify_auth_token;
    }

    public static String getToken() {
        synchronized (VerifyAuthTokenProcessor.class) {
            long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("risk_control.verify_auth_token_expire_sec", "1800"), 1800L) * 1000;
            if (lastRecvTokenTime > 0 && System.currentTimeMillis() - lastRecvTokenTime < f) {
                return verifyAuthToken;
            }
            return null;
        }
    }

    public static String parseVerifyAuthTokenFromRespStr(String str, String str2) {
        TextUtils.isEmpty(str2);
        String str3 = null;
        try {
            VerifyAuthTokenModel verifyAuthTokenModel = (VerifyAuthTokenModel) new Gson().fromJson(str2, (Class<Object>) VerifyAuthTokenModel.class);
            if (verifyAuthTokenModel != null && verifyAuthTokenModel.error_code == kVerifyAuthToken) {
                String str4 = TAG;
                Object[] objArr = new Object[2];
                if (str == null) {
                    str = "null";
                }
                objArr[0] = str;
                objArr[1] = str2;
                Logger.logW(str4, "\u0005\u00074a3\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                if (!TextUtils.isEmpty(verifyAuthTokenModel.verify_auth_token)) {
                    str3 = verifyAuthTokenModel.verify_auth_token;
                } else {
                    Logger.logE(TAG, "\u0005\u00074a4", "0");
                }
            }
        } catch (Exception e) {
            Logger.logE(TAG, "\u0005\u00074ap\u0005\u0007%s", "0", l.s(e));
        }
        return str3;
    }

    public static void setToken(String str) {
        synchronized (VerifyAuthTokenProcessor.class) {
            verifyAuthToken = str;
            lastRecvTokenTime = System.currentTimeMillis();
        }
        Logger.logI(TAG, "\u0005\u000749R\u0005\u0007%s", "0", str);
    }

    public static boolean onApiSuccess(String str, String str2) {
        String parseVerifyAuthTokenFromRespStr = parseVerifyAuthTokenFromRespStr(str, str2);
        if (!TextUtils.isEmpty(parseVerifyAuthTokenFromRespStr)) {
            setToken(parseVerifyAuthTokenFromRespStr);
            b.a().notifyToVerifyAuthToken(parseVerifyAuthTokenFromRespStr);
            return true;
        }
        return false;
    }
}
