package com.xunmeng.pinduoduo.app_album_camera.newcamera.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.av_converter.util.FileUtil;
import com.xunmeng.pdd_av_foundation.playcontrol.control.d;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pdd_av_foundation.playcontrol.data.c;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;
import com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService;
import com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class VideoPreviewServiceImpl implements VideoPreviewService {
    private d mPlayController;

    @Override // com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService
    public void addPlayErrorListener(final int i, int i2, final String str) {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.b(new IPlayErrorListener() { // from class: com.xunmeng.pinduoduo.app_album_camera.newcamera.widget.VideoPreviewServiceImpl.2
                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
                public void onError(int i3, Bundle bundle) {
                    ITracker.error().e(i).d(i3).c(NewBaseApplication.getContext()).f(str).l();
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService
    public void addPlayEventListener(final b bVar) {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.a(new IPlayEventListener() { // from class: com.xunmeng.pinduoduo.app_album_camera.newcamera.widget.VideoPreviewServiceImpl.1
                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
                public void onPlayerEvent(int i, Bundle bundle) {
                    if (i == 1003) {
                        bVar.b();
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService
    public void initController(String str, Context context, ViewGroup viewGroup, int i, String str2, String str3, VideoPreviewService.a aVar) {
        if (this.mPlayController == null) {
            d dVar = new d(context);
            dVar.f(str2, str3);
            this.mPlayController = dVar;
        }
        if (str != null && Build.VERSION.SDK_INT >= 16 && FileUtil.isHdr(str)) {
            Logger.logI("VideoPreviewService", "isHDR", "0");
            if (context instanceof Activity) {
                ActivityToastUtil.showActivityToast((Activity) context, ImString.getString((int) R.string.app_album_camera_preview_error_toast));
            }
            aVar.b();
            return;
        }
        BitStream build = new BitStream.Builder().setPlayUrl(str).setDefaultStream(true).build();
        ArrayList arrayList = new ArrayList();
        arrayList.add(build);
        com.xunmeng.pdd_av_foundation.playcontrol.data.b ak = new b.a().K(1).R(arrayList).ak();
        this.mPlayController.B(1001, new c().c("int32_fill_mode", 1));
        this.mPlayController.g(viewGroup);
        this.mPlayController.q(i);
        this.mPlayController.k(ak);
        this.mPlayController.l();
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService
    public void pauseController() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.m();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService
    public void releaseController() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.o();
            this.mPlayController = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService
    public void startController() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.l();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService
    public void stopController() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.n();
        }
    }
}
