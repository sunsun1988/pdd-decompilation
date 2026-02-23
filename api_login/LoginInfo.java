package com.xunmeng.pinduoduo.api_login;

import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LoginInfo {
    private static final int Login_Type_Server_Mobile = 1;
    private static final int Login_Type_Server_QQ = 4;
    private static final int Login_Type_Server_WeChat = 3;
    private static final int Login_Type_Server_Weibo = 2;
    public static final int cancel = 3;
    public static final int denied = 4;
    public static final int failed = 2;
    public static final int succeed = 1;
    public JSONObject authInfo;
    public LoginType loginType;
    public int result;

    public static int getAppId(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return 0;
                    }
                    return LoginType.QQ.app_id;
                }
                return LoginType.WX.app_id;
            }
            return LoginType.SINA.app_id;
        }
        return LoginType.Phone.app_id;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum LoginType {
        QQ(12),
        WX(4),
        SINA(11),
        Phone(5);
        
        public int app_id;

        LoginType(int i) {
            this.app_id = i;
        }
    }
}
