package com.xunmeng.pinduoduo.push;

import android.content.Context;
import android.net.Uri;
import com.xunmeng.router.GlobalService;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface IPushUtils extends e, f, GlobalService {
    void clearNotification();

    void onReceiveNewPush(Uri uri, String str);

    @Deprecated
    void showNotification(Context context, PushEntity pushEntity, int i);

    void showNotification(Context context, PushEntity pushEntity, int i, com.xunmeng.pinduoduo.push.refactor.a.b bVar);

    void showPushNotification(Context context, String str, String str2);

    void showPushNotification(Context context, String str, String str2, int i, c cVar);

    void showPushNotification(Context context, String str, String str2, int i, Map<String, String> map, c cVar);

    void showPushNotification(Context context, String str, String str2, c cVar);

    void showUnifyNotification(String str, int i, c cVar);

    void showUnifyNotification(String str, c cVar);
}
