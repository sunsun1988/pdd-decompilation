package com.xunmeng.pinduoduo.app_mall_video.video_h5;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.app_mall_video.view.PddH5NativeVideoLayout;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface d {
    void a(int i);

    void ah(boolean z);

    boolean aq();

    void aw();

    boolean az();

    boolean b();

    void c(int i);

    void d();

    ImageView getCoverImageView();

    int getDuration();

    Object getLayoutParams();

    Bitmap getSnapshot();

    e getVideoCoreManager();

    PddH5NativeVideoLayout getVideoEventContainer();

    View getView();

    void o(boolean z, boolean z2);

    void p(boolean z, String str);

    boolean q();

    void r();

    boolean s();

    void setAutoPlay(boolean z);

    void setIsScreenChange(boolean z);

    void setLoop(boolean z);

    void setMuted(boolean z);

    void setOnProgressChangeListener(com.xunmeng.pinduoduo.app_mall_video.videoview.e eVar);

    void setOnStateChangeListener(com.xunmeng.pinduoduo.app_mall_video.videoview.f fVar);

    void setPreparedListener(com.xunmeng.pinduoduo.app_mall_video.f.a aVar);

    void setShowControl(boolean z);

    void setStatusIsPrepareWhenInvokePlay(boolean z);

    void setUsedCacheUrl(boolean z);

    void setVideoPath(String str);

    boolean t();
}
