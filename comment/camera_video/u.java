package com.xunmeng.pinduoduo.comment.camera_video;

import android.os.SystemClock;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.androidcamera.config.VideoConfig;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.comment.camera_video.bean.VideoCodecConfig;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.comment.utils.c;
import com.xunmeng.pinduoduo.comment.utils.f;
import com.xunmeng.pinduoduo.comment.video.widget.CommentVideoCircleProgressBar;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u implements c.a {
    private long A;
    private long B;
    private boolean C;
    private CommentCameraViewModel D;
    private VideoConfig.Builder F;
    private a H;

    /* renamed from: a  reason: collision with root package name */
    public final BaseCommentCameraFragment f13524a;
    public FlexibleTextView b;
    public int c;
    private String v;
    private final com.xunmeng.pinduoduo.comment.utils.c w;
    private CommentVideoCircleProgressBar x;
    private float y;
    private float z;
    private boolean E = false;
    public final PddHandler d = ThreadPool.getInstance().newMainHandler(ThreadBiz.Comment);
    private final Runnable G = new Runnable() { // from class: com.xunmeng.pinduoduo.comment.camera_video.u.1
        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb;
            String str;
            FlexibleTextView flexibleTextView = u.this.b;
            if (u.this.c <= 9) {
                sb = new StringBuilder();
                str = "00:0";
            } else {
                sb = new StringBuilder();
                str = "00:";
            }
            sb.append(str);
            sb.append(u.this.c);
            flexibleTextView.setText(sb.toString());
            if (u.this.c == 15) {
                u.this.o();
                u.this.c = 0;
            } else if (u.this.c == 14) {
                u.this.d.postDelayed("VideoRecordHandler#mRecordRunnable#task1", this, 700L);
            } else {
                u.this.d.postDelayed("VideoRecordHandler#mRecordRunnable#task2", this, 1000L);
            }
            u.u(u.this);
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void aA();

        void az();
    }

    private void O() {
        this.c = 0;
        this.C = false;
        this.E = false;
    }

    private void I() {
        this.f13524a.aW(null, null, null, null, -1);
    }

    private void J() {
        this.f13524a.aE();
        this.b.setText(com.pushsdk.a.d);
        this.b.setVisibility(8);
    }

    private void K() {
        if (this.C) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000739t", "0");
        } else if (this.f13524a.bj()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000739E", "0");
        } else {
            String c = com.xunmeng.pinduoduo.comment_base.c.e.c();
            this.v = c;
            try {
                this.w.u(c, p().build(), this);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000739F", "0");
                this.b.setVisibility(0);
                this.d.postDelayed("VideoRecordHandler#startMediaRecorder", this.G, 0L);
                this.f13524a.bf(true);
                this.E = false;
                this.C = true;
            } catch (IllegalArgumentException e) {
                com.xunmeng.pinduoduo.comment_base.a.r(-1);
                ActivityToastUtil.showActivityToast(this.f13524a.A, ImString.get(R.string.app_comment_camera_start_record_failed));
                Logger.e("VideoRecordHandler", e);
            }
        }
    }

    private void L() {
        this.w.v(true);
    }

    private boolean M() {
        try {
            this.w.s();
            return true;
        } catch (Exception e) {
            Logger.e("VideoRecordHandler", e);
            return false;
        }
    }

    private void N(int i) {
        Logger.logI("VideoRecordHandler", "handleVideoTimeLessThanMin(" + i + ")", "0");
        ActivityToastUtil.showActivityToast(this.f13524a.A, ImString.format(R.string.app_comment_camera_video_time_guide_text, String.valueOf(i)));
        if (!M()) {
            ActivityToastUtil.showActivityToast(this.f13524a.A, ImString.get(R.string.app_comment_camera_video_error));
            I();
        }
    }

    static /* synthetic */ int u(u uVar) {
        int i = uVar.c;
        uVar.c = i + 1;
        return i;
    }

    @Override // com.xunmeng.pinduoduo.comment.utils.c.a
    public void e() {
        JSONObject jSONObject;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738u", "0");
        try {
            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.comment.utils.a.b());
        } catch (JSONException e) {
            JSONObject jSONObject2 = new JSONObject();
            Logger.e("VideoRecordHandler", e);
            jSONObject = jSONObject2;
        }
        this.w.w(null);
        int optInt = jSONObject.optInt("video_min_seconds");
        if (this.B < optInt * 1000) {
            Logger.logI("VideoRecordHandler", "onFinishMediaMutex.videoGap less 1s: " + this.B, "0");
            N(optInt);
            l();
            this.w.T();
            return;
        }
        if (this.E) {
            this.f13524a.ad(0);
            this.f13524a.aS(this.v, "2", String.valueOf(this.B), false);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738v", "0");
    }

    @Override // com.xunmeng.pinduoduo.comment.utils.c.a
    public void f() {
        Logger.logE(com.pushsdk.a.d, "\u0005\u000738w", "0");
        ActivityToastUtil.showActivityToast(this.f13524a.A, ImString.get(R.string.app_comment_camera_video_error));
        com.xunmeng.pinduoduo.comment_base.a.t().d(302).f("error_record").l();
        this.w.t();
        this.C = false;
        this.E = false;
        l();
        this.f13524a.aT();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            r10 = this;
            java.lang.String r0 = "take_video"
            java.lang.String r1 = ""
            java.lang.String r2 = "\u0005\u000738T"
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logI(r1, r2, r3)
            com.xunmeng.pinduoduo.comment.camera_video.u$a r1 = r10.H
            if (r1 == 0) goto L12
            r1.aA()
        L12:
            long r1 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r4 = r10.v
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r5 = "VideoRecordHandler"
            if (r4 != 0) goto L7f
            r4 = 0
            android.media.MediaMetadataRetriever r6 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            r6.<init>()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.lang.String r7 = r10.v     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L38
            com.xunmeng.pinduoduo.sensitive_api.c.q(r6, r7)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L38
            r7 = 9
            java.lang.String r4 = r6.extractMetadata(r7)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L38
        L31:
            com.xunmeng.pinduoduo.comment_base.c.f.b(r6)
            goto L49
        L35:
            r0 = move-exception
            r4 = r6
            goto L7b
        L38:
            r7 = move-exception
            goto L3e
        L3a:
            r0 = move-exception
            goto L7b
        L3c:
            r7 = move-exception
            r6 = r4
        L3e:
            java.lang.String r7 = android.util.Log.getStackTraceString(r7)     // Catch: java.lang.Throwable -> L35
            com.xunmeng.core.log.Logger.logI(r5, r7, r3)     // Catch: java.lang.Throwable -> L35
            com.xunmeng.pinduoduo.comment_base.a.f(r0)     // Catch: java.lang.Throwable -> L35
            goto L31
        L49:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "onFinishMediaMutex.videoDuration: "
            r6.append(r7)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            com.xunmeng.core.log.Logger.logI(r5, r6, r3)
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 != 0) goto L74
            int r4 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(r4)
            long r6 = (long) r4
            r10.B = r6
            r8 = 1000(0x3e8, double:4.94E-321)
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 >= 0) goto L85
            com.xunmeng.pinduoduo.comment_base.a.h(r6, r0)
            goto L85
        L74:
            long r6 = r10.A
            long r6 = r1 - r6
            r10.B = r6
            goto L85
        L7b:
            com.xunmeng.pinduoduo.comment_base.c.f.b(r4)
            throw r0
        L7f:
            long r6 = r10.A
            long r6 = r1 - r6
            r10.B = r6
        L85:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "videoStart = "
            r0.append(r4)
            long r6 = r10.A
            r0.append(r6)
            java.lang.String r4 = ", nowTime = "
            r0.append(r4)
            r0.append(r1)
            java.lang.String r1 = ", videoGap = "
            r0.append(r1)
            long r1 = r10.B
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.xunmeng.core.log.Logger.logI(r5, r0, r3)
            r10.o()
            com.xunmeng.core.track.api.IEventTrack r0 = com.xunmeng.core.track.ITracker.event()
            com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment r1 = r10.f13524a
            com.xunmeng.core.track.api.IEventTrack$Builder r0 = r0.with(r1)
            r1 = 2622365(0x28039d, float:3.674716E-39)
            com.xunmeng.core.track.api.IEventTrack$Builder r0 = r0.pageElSn(r1)
            r1 = 1
            java.lang.String r2 = "start_end"
            com.xunmeng.core.track.api.IEventTrack$Builder r0 = r0.append(r2, r1)
            com.xunmeng.core.track.api.IEventTrack$Builder r0 = r0.click()
            r0.track()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.comment.camera_video.u.h():void");
    }

    public void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007395", "0");
        a aVar = this.H;
        if (aVar != null) {
            aVar.az();
        }
        this.f13524a.aF();
        this.b.setVisibility(0);
        this.A = SystemClock.elapsedRealtime();
        this.B = 0L;
        K();
    }

    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007396", "0");
        if (this.D.b().d) {
            com.xunmeng.pinduoduo.comment.utils.f.d(this.f13524a.getActivity(), new f.a(this) { // from class: com.xunmeng.pinduoduo.comment.camera_video.w
                private final u b;

                @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                public void a(boolean z) {
                    this.b.s(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        } else {
            com.xunmeng.pinduoduo.comment.utils.f.c(this.f13524a.getActivity(), new f.a(this) { // from class: com.xunmeng.pinduoduo.comment.camera_video.x
                private final u b;

                @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                public void a(boolean z) {
                    this.b.r(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    public void k(boolean z) {
        int i;
        CommentVideoCircleProgressBar commentVideoCircleProgressBar = this.x;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        commentVideoCircleProgressBar.setVisibility(i);
    }

    public void l() {
        this.x.d();
        J();
        O();
    }

    public void m() {
        this.x.d();
        this.w.w(null);
        this.d.removeCallbacksAndMessages(null);
        M();
    }

    public void n() {
        if (this.C && !this.E) {
            M();
            L();
        }
    }

    public void o() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000739G", "0");
        if (!M()) {
            ActivityToastUtil.showActivityToast(this.f13524a.A, ImString.get(R.string.app_comment_camera_video_error));
            I();
            return;
        }
        this.d.removeCallbacks(this.G);
        this.f13524a.bf(false);
        this.E = true;
        if (this.B == 0) {
            this.B = SystemClock.elapsedRealtime() - this.A;
        }
    }

    public VideoConfig.Builder p() {
        if (this.F == null) {
            VideoCodecConfig dynamicConfig = VideoCodecConfig.getDynamicConfig();
            VideoConfig.Builder builder = VideoConfig.builder();
            this.F = builder;
            builder.videoFrameRate(dynamicConfig.frameRate).audioSampleRate(dynamicConfig.audioRate).audioBitRate(dynamicConfig.audioBitRate).audioChannel(dynamicConfig.audioChannel).channelCount(dynamicConfig.channelCount);
            if (dynamicConfig instanceof com.xunmeng.pinduoduo.comment.camera_video.bean.a) {
                com.xunmeng.pinduoduo.comment.camera_video.bean.a aVar = (com.xunmeng.pinduoduo.comment.camera_video.bean.a) dynamicConfig;
                VideoConfig.Builder builder2 = this.F;
                aVar.getClass();
                VideoConfig.Builder useHighMediacodecProfile = builder2.bpp(0.25f).useHighMediacodecProfile(aVar.d());
                aVar.getClass();
                VideoConfig.Builder iFrameInterval = useHighMediacodecProfile.iFrameInterval(1);
                aVar.getClass();
                iFrameInterval.videoBitRate(0);
            } else if (dynamicConfig instanceof com.xunmeng.pinduoduo.comment.camera_video.bean.b) {
                com.xunmeng.pinduoduo.comment.camera_video.bean.b bVar = (com.xunmeng.pinduoduo.comment.camera_video.bean.b) dynamicConfig;
                this.F.codecType(1).swVideoEncLevel(bVar.c).swVideoCRF(bVar.b).swVideoMaxBitRate(bVar.f13507a);
            }
        }
        return this.F;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(boolean z) {
        if (z && !this.f13524a.bj()) {
            this.w.U();
            CommentVideoCircleProgressBar commentVideoCircleProgressBar = this.x;
            if (commentVideoCircleProgressBar != null) {
                commentVideoCircleProgressBar.e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(boolean z) {
        if (z && !this.f13524a.bj()) {
            this.w.U();
            CommentVideoCircleProgressBar commentVideoCircleProgressBar = this.x;
            if (commentVideoCircleProgressBar != null) {
                commentVideoCircleProgressBar.e();
            }
        }
    }

    public u(BaseCommentCameraFragment baseCommentCameraFragment, com.xunmeng.pinduoduo.comment.utils.c cVar) {
        CommentCameraViewModel commentCameraViewModel;
        this.v = com.pushsdk.a.d;
        this.w = cVar;
        this.f13524a = baseCommentCameraFragment;
        this.v = com.xunmeng.pinduoduo.comment_base.c.e.c();
        FragmentActivity activity = baseCommentCameraFragment.getActivity();
        if (activity != null) {
            commentCameraViewModel = CommentCameraViewModel.a(activity);
        } else {
            commentCameraViewModel = new CommentCameraViewModel();
        }
        this.D = commentCameraViewModel;
    }

    public void g(View view) {
        this.b = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0917d8);
        CommentVideoCircleProgressBar commentVideoCircleProgressBar = (CommentVideoCircleProgressBar) view.findViewById(R.id.pdd_res_0x7f090a3c);
        this.x = commentVideoCircleProgressBar;
        commentVideoCircleProgressBar.setOnHandleLongTouchListener(new CommentVideoCircleProgressBar.b(this) { // from class: com.xunmeng.pinduoduo.comment.camera_video.v
            private final u b;

            @Override // com.xunmeng.pinduoduo.comment.video.widget.CommentVideoCircleProgressBar.b
            public void a(float f) {
                this.b.t(f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.x.setOnHandleListener(new CommentVideoCircleProgressBar.a() { // from class: com.xunmeng.pinduoduo.comment.camera_video.u.2
            @Override // com.xunmeng.pinduoduo.comment.video.widget.CommentVideoCircleProgressBar.a
            public void c() {
                u.this.i();
            }

            @Override // com.xunmeng.pinduoduo.comment.video.widget.CommentVideoCircleProgressBar.a
            public void d() {
                u.this.h();
            }

            @Override // com.xunmeng.pinduoduo.comment.video.widget.CommentVideoCircleProgressBar.a
            public void e() {
                u.this.j();
            }

            @Override // com.xunmeng.pinduoduo.comment.video.widget.CommentVideoCircleProgressBar.a
            public void b() {
                ITracker.event().with(u.this.f13524a).pageElSn(2622365).append("start_end", 0).click().track();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(float f) {
        Logger.logI("VideoRecordHandler", String.valueOf(f), "0");
        this.y = this.w.F();
        float G = this.w.G();
        this.z = G;
        this.w.E(G + ((this.y - G) * f));
    }

    public void q(a aVar) {
        this.H = aVar;
    }
}
