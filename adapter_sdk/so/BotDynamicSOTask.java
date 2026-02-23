package com.xunmeng.pinduoduo.adapter_sdk.so;

import com.xunmeng.pinduoduo.dynamic_so.d;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotDynamicSOTask {
    public static void checkAndFetchSo(List<String> list, final BotDynamicSoCallback botDynamicSoCallback) {
        d.h(list, new d.a() { // from class: com.xunmeng.pinduoduo.adapter_sdk.so.BotDynamicSOTask.1
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onFailed(str, str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z, List<String> list2) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onLocalSoCheckEnd(z, list2);
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onReady(str);
                }
            }
        });
    }

    public static void checkAndFetchSo(List<String> list, final BotDynamicSoCallback botDynamicSoCallback, String str, boolean z) {
        d.j(list, new d.a() { // from class: com.xunmeng.pinduoduo.adapter_sdk.so.BotDynamicSOTask.3
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str2, String str3) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onFailed(str2, str3);
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z2, List<String> list2) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onLocalSoCheckEnd(z2, list2);
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str2) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onReady(str2);
                }
            }
        }, str, z);
    }

    public static void checkAndFetchSo(List<String> list, final BotDynamicSoCallback botDynamicSoCallback, boolean z) {
        d.i(list, new d.a() { // from class: com.xunmeng.pinduoduo.adapter_sdk.so.BotDynamicSOTask.2
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onFailed(str, str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z2, List<String> list2) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onLocalSoCheckEnd(z2, list2);
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                BotDynamicSoCallback botDynamicSoCallback2 = BotDynamicSoCallback.this;
                if (botDynamicSoCallback2 != null) {
                    botDynamicSoCallback2.onReady(str);
                }
            }
        }, z);
    }

    public static String getMd5(String str) {
        return d.n(str);
    }

    public static void checkMainSoComponent() {
        d.c();
    }
}
