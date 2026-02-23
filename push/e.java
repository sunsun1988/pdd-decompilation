package com.xunmeng.pinduoduo.push;

import android.content.Context;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface e {
    void clearMiPushNotify(Context context);

    void clearMiPushNotifyId(int i);

    void initPush(Context context);

    void reportMiPushMessageClick(String str);

    void retryInitPush(Context context);

    void setHwPushTag(String str, String str2);
}
