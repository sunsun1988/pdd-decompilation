package com.xunmeng.pinduoduo.adapter_sdk.so;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface BotSoLoadCallBack {
    void onError(String str, boolean z, Map<String, String> map);

    void onLoad(String str, boolean z);

    void onNotReady(String str, boolean z);
}
