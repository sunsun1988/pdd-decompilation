package com.xunmeng.pinduoduo.longlink;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i implements com.xunmeng.basiccomponent.titan.c {
    public static i c;
    private static String e;
    private static String f;

    @Override // com.xunmeng.basiccomponent.titan.c
    public void b(int i, String str) {
        String str2;
        String str3;
        Map map;
        if (i == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Sm\u0005\u0007%s\u0005\u0007%s", "0", str, e);
            if (!TextUtils.isEmpty(str)) {
                String str4 = e;
                if ((str4 == null || !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, str)) && (map = (Map) JSONFormatUtils.c(str, new TypeToken<HashMap<String, String>>() { // from class: com.xunmeng.pinduoduo.longlink.g_0$1
                })) != null && !map.isEmpty()) {
                    Message0 message0 = new Message0("messsage_center_key_for_extension_info_config_from_titan");
                    for (Map.Entry entry : map.entrySet()) {
                        message0.put((String) entry.getKey(), entry.getValue());
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073SV\u0005\u0007%s\u0005\u0007%s", "0", entry.getKey(), entry.getValue());
                    }
                    MessageCenter.getInstance().send(message0, true);
                    e = str;
                }
            }
        } else if (i == 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ts\u0005\u0007%s\u0005\u0007%s", "0", str, f);
            if (TextUtils.equals(f, str)) {
                return;
            }
            com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("MMKV_MODULE_FOR_TITAN_CLITENTINFO_DETAIL", true, "Network");
            if (str == null) {
                str2 = com.pushsdk.a.d;
            } else {
                str2 = str;
            }
            d.putString("MMKV_KEY_FOR_TITAN_CLIENTINFO", str2).apply();
            Message0 message02 = new Message0("messsage_center_key_for_extension_info_config_from_titan_for_clientinfo");
            if (str == null) {
                str3 = com.pushsdk.a.d;
            } else {
                str3 = str;
            }
            message02.put("clientInfo", str3);
            MessageCenter.getInstance().send(message02, true);
            f = str;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Tt", "0");
        }
    }

    public static i d() {
        if (c == null) {
            synchronized (i.class) {
                if (c == null) {
                    c = new i();
                }
            }
        }
        return c;
    }

    private i() {
    }
}
