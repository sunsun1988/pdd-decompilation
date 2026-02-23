package com.xunmeng.pinduoduo.z.a.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class v implements cc.suitalk.ipcinvoker.tools.b.a {
    private final com.xunmeng.pinduoduo.mmkv.a c;

    @Override // cc.suitalk.ipcinvoker.tools.b.a
    public boolean a(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a aVar = this.c;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073MA\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return false;
        }
        return aVar.putString(str, str2).commit();
    }

    @Override // cc.suitalk.ipcinvoker.tools.b.a
    public String b(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a aVar = this.c;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073MB\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return str2;
        }
        return aVar.getString(str, str2);
    }

    public v() {
        com.xunmeng.pinduoduo.mmkv.a m = MMKVCompat.m(MMKVModuleSource.BS, "ipc-invoker", true);
        this.c = m;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(m != null);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Mz\u0005\u0007%b", "0", objArr);
    }
}
