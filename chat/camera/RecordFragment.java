package com.xunmeng.pinduoduo.chat.camera;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.VideoView;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.androidcamera.config.VideoConfig;
import com.xunmeng.pdd_av_foundation.androidcamera.j.a;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.app_base_ui.widget.VideoCircleProgressBar;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.io.File;
import java.util.Formatter;
import java.util.Locale;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecordFragment extends AbsChatCameraFragment implements a.InterfaceC0211a {
    private VideoCircleProgressBar ai;
    private VideoView aj;
    private int ak;
    private StringBuilder am;
    private Formatter an;
    long c;
    private int al = 15;
    private int ao = -1;
    private int ap = 0;
    private Runnable aq = new Runnable() { // from class: com.xunmeng.pinduoduo.chat.camera.RecordFragment.1
        @Override // java.lang.Runnable
        public void run() {
            if (RecordFragment.this.ak < RecordFragment.this.al) {
                TextView textView = RecordFragment.this.f;
                RecordFragment recordFragment = RecordFragment.this;
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, recordFragment.av(RecordFragment.ad(recordFragment)));
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("recordFragment#timeRunnable", RecordFragment.this.aq, 1000L);
                return;
            }
            RecordFragment.this.at();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void as() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Tx\u0005\u0007%s", "0", this.g);
        System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.g) && this.i) {
            this.ap = 1;
            this.k = true;
            VideoConfig build = VideoConfig.builder().videoFrameRate(com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_frame_rate", "30"))).bpp(com.xunmeng.pinduoduo.aop_defensor.h.e(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_bpp", "0.25"))).iFrameInterval(com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_frame_i", "1"))).videoBitRate(com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_bit_rate", "0"))).audioSampleRate(com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_audio_rate", "44100"))).audioBitRate(com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_audio_bit_rate", "64000"))).audioChannel(com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_audio_channel", "16"))).channelCount(com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.apollo.a.l().y("video.record_channel_count", "1"))).build();
            try {
                A(false);
                this.f.setVisibility(0);
                this.f.setText(com.pushsdk.a.d);
                this.ak = 0;
                this.h.q(this.g, build, this, true);
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("recordFragment#startRecord", this.aq);
            } catch (Exception e) {
                PLog.e("chat_camera_RecordFragment", "record error: ", e);
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_camera_error_toast));
                C("start record", Log.getStackTraceString(e));
                finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(MediaPlayer mediaPlayer) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072UK\u0005\u0007%b", "0", Integer.valueOf(this.ao));
        this.aj.start();
        int i = this.ao;
        if (i != -1) {
            this.aj.seekTo(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected void w() {
        this.ap = 0;
        this.ao = -1;
        this.h.p(0);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("recordFragment restartToPreview", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.camera.ae

            /* renamed from: a  reason: collision with root package name */
            private final RecordFragment f9731a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9731a.aa();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9731a = this;
            }
        }, 300L);
        this.ai.reset();
        this.ai.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, com.pushsdk.a.d);
    }

    static /* synthetic */ int ad(RecordFragment recordFragment) {
        int i = recordFragment.ak;
        recordFragment.ak = i + 1;
        return i;
    }

    private void ar() {
        this.aj.setOnPreparedListener(new MediaPlayer.OnPreparedListener(this) { // from class: com.xunmeng.pinduoduo.chat.camera.af

            /* renamed from: a  reason: collision with root package name */
            private final RecordFragment f9732a;

            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                this.f9732a.Z(mediaPlayer);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9732a = this;
            }
        });
        this.aj.setOnCompletionListener(new MediaPlayer.OnCompletionListener(this) { // from class: com.xunmeng.pinduoduo.chat.camera.ag

            /* renamed from: a  reason: collision with root package name */
            private final RecordFragment f9733a;

            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                this.f9733a.Y(mediaPlayer);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9733a = this;
            }
        });
        this.aj.setOnInfoListener(new MediaPlayer.OnInfoListener(this) { // from class: com.xunmeng.pinduoduo.chat.camera.ah

            /* renamed from: a  reason: collision with root package name */
            private final RecordFragment f9734a;

            @Override // android.media.MediaPlayer.OnInfoListener
            public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                return this.f9734a.W(mediaPlayer, i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9734a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void at() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072TD", "0");
        if (this.h.s()) {
            this.h.r();
        }
        au();
        this.f.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String av(int i) {
        Formatter format;
        int i2 = i % 60;
        int i3 = (i / 60) % 60;
        int i4 = i / BotDateUtil.HOUR;
        this.am.setLength(0);
        if (i4 > 0) {
            format = this.an.format("%d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2));
        } else {
            format = this.an.format("%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        return format.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean W(MediaPlayer mediaPlayer, int i, int i2) {
        PLog.logI("chat_camera_RecordFragment", "onInfo what:" + i, "0");
        if (i == 3 && this.ao == -1 && this.ap == 2) {
            this.ao = 0;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072UC", "0");
            if (this.aj.getVisibility() != 0) {
                this.aj.setVisibility(0);
            }
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("recordFragment#initVideoPlayer", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.camera.ai

                /* renamed from: a  reason: collision with root package name */
                private final RecordFragment f9735a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9735a.X();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9735a = this;
                }
            }, 300L);
            this.ai.setVisibility(8);
            z(true);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void X() {
        if (this.ap == 2) {
            this.h.p(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y(MediaPlayer mediaPlayer) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072UJ", "0");
        this.aj.seekTo(0);
        this.aj.start();
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.j.a.InterfaceC0211a
    public void a() {
        Uri a2;
        if (!TextUtils.isEmpty(this.g) && isAdded()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072U4", "0");
            this.ap = 2;
            this.j = true;
            if (this.aj.getVisibility() != 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072U5", "0");
                this.aj.setVisibility(0);
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_file_uri_6130", true)) {
                a2 = Uri.fromFile(new File(this.g));
            } else {
                a2 = com.xunmeng.pinduoduo.permission.fileprovider.a.a(getContext(), new File(this.g));
            }
            this.aj.setVideoURI(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa() {
        this.aj.pause();
        this.aj.setVisibility(4);
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.j.a.InterfaceC0211a
    public void b() {
        PLog.logW(com.pushsdk.a.d, "\u0005\u00072Ub", "0");
        C("record video fail", null);
        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_video_record_error_toast));
        this.h.u();
        finish();
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected void x(String str) {
        StorageApi.l(StorageApi.Params.p().q(new File(str)).z(SceneType.CHAT).x(true).u(StorageApi.Params.FileType.VIDEO).v(System.currentTimeMillis() + ".mp4").y(false).A(), new com.xunmeng.pinduoduo.sensitive_api.storage.e() { // from class: com.xunmeng.pinduoduo.chat.camera.RecordFragment.3
            @Override // com.xunmeng.pinduoduo.sensitive_api.storage.e
            public void a(int i) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Tw\u0005\u0007%d", "0", Integer.valueOf(i));
            }
        });
    }

    private void au() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.aq);
    }

    protected boolean d() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.c;
        if (0 < j && j < 1000) {
            return true;
        }
        this.c = currentTimeMillis;
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090bc0) {
            if (!d()) {
                if (this.h.s() && this.ak < 2) {
                    return;
                }
                this.ai.onClick(view);
            }
        } else if (!com.xunmeng.pinduoduo.util.aa.a()) {
            super.onClick(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.aj.isPlaying()) {
            this.ao = this.aj.getCurrentPosition();
            if (this.aj.canPause()) {
                this.aj.pause();
            }
        }
        at();
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.aj = (VideoView) view.findViewById(R.id.pdd_res_0x7f091e5d);
        VideoCircleProgressBar videoCircleProgressBar = (VideoCircleProgressBar) view.findViewById(R.id.pdd_res_0x7f090bc0);
        this.ai = videoCircleProgressBar;
        videoCircleProgressBar.setOnClickListener(this);
        this.ai.setOnHandleListener(new VideoCircleProgressBar.OnHandleListener() { // from class: com.xunmeng.pinduoduo.chat.camera.RecordFragment.2
            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.VideoCircleProgressBar.OnHandleListener
            public void onEnd() {
                RecordFragment.this.at();
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.VideoCircleProgressBar.OnHandleListener
            public void onTransAnimStart() {
                RecordFragment.this.as();
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.VideoCircleProgressBar.OnHandleListener
            public void onStart() {
            }
        });
        this.ai.setMaxRecordTime(this.al);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.format(R.string.app_chat_camera_record_limit, Integer.valueOf(this.al)));
        ar();
        this.am = new StringBuilder();
        this.an = new Formatter(this.am, Locale.getDefault());
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected int n() {
        return R.layout.pdd_res_0x7f0c074c;
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected int y() {
        return 1;
    }
}
