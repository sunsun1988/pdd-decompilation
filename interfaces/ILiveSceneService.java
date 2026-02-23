package com.xunmeng.pinduoduo.interfaces;

import android.content.Context;
import android.os.Bundle;
import com.google.gson.JsonElement;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ILiveSceneService extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum LiveWidgetType {
        WINDOW,
        BANNER,
        UNKNOWN
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
    }

    void closeLiveWindow(Bundle bundle);

    void destoryLiveComponent(String str);

    void enterLiveRoom();

    boolean getLiveSettingsValue(String str);

    int getLiveWindowState();

    void hideLiveComponent(String str, Bundle bundle);

    @Deprecated
    void hideLiveWindow(Bundle bundle);

    void hideWindow(Context context);

    boolean isHaveLive();

    void preloadLiveWindow(Context context, Bundle bundle);

    void reShowWindowIfSaved(Context context);

    void readyToShowWindow(Context context);

    void registerActionCallback(int i, a aVar);

    boolean showLiveComponent(String str, Context context, Bundle bundle, LiveWidgetType liveWidgetType, b bVar);

    void showLiveWindow(Context context, Bundle bundle);

    void showLiveWindowWithData(Context context, JsonElement jsonElement);

    void switchTo(String str, Context context, Bundle bundle, LiveWidgetType liveWidgetType);

    void unRegisterActionCallback(a aVar);
}
