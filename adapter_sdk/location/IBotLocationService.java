package com.xunmeng.pinduoduo.adapter_sdk.location;

import android.app.Activity;
import com.xunmeng.pinduoduo.location_api.e;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IBotLocationService {
    void getLocationId(e eVar, String str);

    String startNavigation(String str, boolean z, int i, int i2, Activity activity, IBotNavigateListener iBotNavigateListener);

    void startNavigation(String str, int i, int i2, Activity activity, IBotNavigateListener iBotNavigateListener);

    void stopNavigation(Activity activity);
}
