package com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.playcontrol.control.d;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pdd_av_foundation.playcontrol.data.c;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.apollo.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoPlayerWrapper {
    private ViewGroup mContainer;
    private d mPlayController;
    private boolean released = false;
    private boolean newWaySetBizId = a.l().s("ab_chat_video_set_biz_id", true);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface OnPlayEventListener {
        void onPlayerEvent(int i, Bundle bundle);
    }

    public void release() {
        this.released = true;
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.o();
        }
    }

    private void init() {
        if (this.mContainer != null) {
            this.mPlayController = new d(NewBaseApplication.getContext());
            c cVar = new c();
            cVar.c("int32_audio_focus_type", 2);
            this.mPlayController.B(1045, cVar);
            if (!this.newWaySetBizId) {
                this.mPlayController.f("app_chat", "videoPreview");
            }
            this.mPlayController.g(this.mContainer);
            this.released = false;
        }
    }

    public long getCurrentPosition() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            return dVar.w();
        }
        return 0L;
    }

    public long getDuration() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            return dVar.y();
        }
        return 0L;
    }

    public boolean isPlaying() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            return dVar.t();
        }
        return false;
    }

    public void pause() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.m();
        }
    }

    public void prepare(String str, boolean z) {
        if (this.mPlayController != null) {
            BitStream build = new BitStream.Builder().setPlayUrl(str).setDefaultStream(true).build();
            ArrayList arrayList = new ArrayList();
            arrayList.add(build);
            b.a R = new b.a().K(1).R(arrayList);
            if (this.newWaySetBizId) {
                R.O(PlayConstant.BUSINESS_ID.APP_CHAT.value).P(PlayConstant.SUB_BUSINESS_ID.DEFAULT_NONE.value);
            }
            this.mPlayController.k(R.ak());
        }
    }

    public void reInit() {
        if (this.released) {
            init();
        }
    }

    public void seekTo(int i) {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.p(i);
        }
    }

    public void setOnPlayerEventListener(final OnPlayEventListener onPlayEventListener) {
        d dVar;
        if (onPlayEventListener != null && (dVar = this.mPlayController) != null) {
            dVar.b(new IPlayErrorListener() { // from class: com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder.VideoPlayerWrapper.1
                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
                public void onError(int i, Bundle bundle) {
                    onPlayEventListener.onPlayerEvent(10001, bundle);
                }
            });
            this.mPlayController.a(new IPlayEventListener() { // from class: com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder.VideoPlayerWrapper.2
                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
                public void onPlayerEvent(int i, Bundle bundle) {
                    if (i != 1001) {
                        if (i != 1003) {
                            if (i != 1017) {
                                if (i != 1005) {
                                    if (i != 1006) {
                                        if (i != 1011) {
                                            if (i == 1012) {
                                                onPlayEventListener.onPlayerEvent(BotMessageConstants.LOGIN_CODE_FAVORITE, bundle);
                                                return;
                                            }
                                            return;
                                        }
                                        onPlayEventListener.onPlayerEvent(BotMessageConstants.LOGIN_CODE_COUPON, bundle);
                                        return;
                                    }
                                    onPlayEventListener.onPlayerEvent(1004, bundle);
                                    return;
                                }
                                onPlayEventListener.onPlayerEvent(1003, bundle);
                                return;
                            }
                            onPlayEventListener.onPlayerEvent(1017, bundle);
                            return;
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073iG\u0005\u0007%s", "0", bundle);
                        onPlayEventListener.onPlayerEvent(1005, bundle);
                        return;
                    }
                    onPlayEventListener.onPlayerEvent(1001, bundle);
                }
            });
        }
    }

    public void setOption() {
        if (this.mPlayController != null) {
            c cVar = new c();
            cVar.a("bool_set_cache_callback_option", true);
            this.mPlayController.B(1042, cVar);
        }
    }

    public void start() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.l();
        }
    }

    public void stop() {
        d dVar = this.mPlayController;
        if (dVar != null) {
            dVar.n();
        }
    }

    public VideoPlayerWrapper(ViewGroup viewGroup) {
        this.mContainer = viewGroup;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073ib", "0");
        init();
    }
}
