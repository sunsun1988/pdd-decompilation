package com.xunmeng.pinduoduo.app_album.album.adapter.interfaces;

import android.content.Context;
import android.view.ViewGroup;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface VideoPreviewService extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void b();
    }

    void addPlayErrorListener(int i, int i2, String str);

    void addPlayEventListener(b bVar);

    void initController(String str, Context context, ViewGroup viewGroup, int i, String str2, String str3, a aVar);

    void pauseController();

    void releaseController();

    void startController();

    void stopController();
}
