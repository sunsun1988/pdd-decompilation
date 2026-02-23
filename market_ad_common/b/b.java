package com.xunmeng.pinduoduo.market_ad_common.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static com.xunmeng.pinduoduo.mmkv.a c = null;
    private static String d = "MRS.MarketCommonRecord";
    private static String e = "market_common_record_mmkv";
    private static String f = "offline_titan_type";

    public static void a(int i) {
        String str = d;
        Logger.logI(str, "[SOTT]" + i, "0");
        g().putInt(f, i);
    }

    private static com.xunmeng.pinduoduo.mmkv.a g() {
        com.xunmeng.pinduoduo.mmkv.a aVar = c;
        if (aVar == null) {
            com.xunmeng.pinduoduo.mmkv.a f2 = new MMKVCompat.a(MMKVModuleSource.CS, e).a(MMKVCompat.ProcessMode.multiProcess).f();
            c = f2;
            return f2;
        }
        return aVar;
    }

    public static int b() {
        return g().getInt(f, 0);
    }
}
