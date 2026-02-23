package com.xunmeng.pinduoduo.video_service;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface IBrowseVideoHelper extends ModuleService {
    boolean initVideoSource(String str, String str2, View.OnClickListener onClickListener, Pair<String, String> pair);

    View initVideoView(ViewGroup viewGroup, Context context);

    boolean isVideoPrepared();

    void pause(boolean z);

    void release();

    void startPlay();
}
