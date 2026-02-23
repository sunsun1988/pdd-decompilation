package com.xunmeng.pinduoduo.clipboard.manager;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.nio.charset.Charset;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.mmkv.a f13354a = new MMKVCompat.a(MMKVModuleSource.HX, "clipboard").a(MMKVCompat.ProcessMode.multiProcess).f();

    public static String b(String str) {
        return f13354a.getString(str, com.pushsdk.a.d);
    }

    public static void c(String str) {
        f13354a.remove(str);
    }

    public static String d() {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735o", "0");
        String string = f13354a.getString("last_clip_data_entity_json_encrypt", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(string)) {
            String y = com.xunmeng.pinduoduo.secure_interface.d.a().y(1);
            byte[] d = com.xunmeng.pinduoduo.secure_interface.d.a().d(com.xunmeng.pinduoduo.clipboard.manager.a.c.b(string), y.getBytes(Charset.forName("UTF-8")));
            if (d != null && d.length != 0) {
                str = new String(d, Charset.forName("UTF-8"));
                Logger.logI(com.pushsdk.a.d, "\u0005\u000735U", "0");
                return str;
            }
        }
        str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735U", "0");
        return str;
    }

    public static void e(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735V", "0");
            com.xunmeng.pinduoduo.mmkv.a aVar = f13354a;
            aVar.putString("last_clip_data_entity_json_encrypt", com.pushsdk.a.d);
            aVar.remove("last_clip_data_entity_json");
            return;
        }
        byte[] e = com.xunmeng.pinduoduo.secure_interface.d.a().e(str.getBytes(Charset.forName("UTF-8")), com.xunmeng.pinduoduo.secure_interface.d.a().y(1).getBytes(Charset.forName("UTF-8")));
        if (e != null && e.length != 0) {
            str2 = com.xunmeng.pinduoduo.clipboard.manager.a.c.a(e);
        } else {
            str2 = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735V", "0");
        com.xunmeng.pinduoduo.mmkv.a aVar2 = f13354a;
        aVar2.putString("last_clip_data_entity_json_encrypt", str2);
        aVar2.remove("last_clip_data_entity_json");
    }
}
