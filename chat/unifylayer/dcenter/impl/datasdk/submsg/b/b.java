package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.av_converter.controller.VideoMaker;
import com.xunmeng.pdd_av_foundation.av_converter.controller.VideoMakerBuilder;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.upload_base.entity.VideoUploadEntity;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    static final /* synthetic */ boolean b = true;
    private static volatile boolean v;

    /* renamed from: a  reason: collision with root package name */
    public a.InterfaceC0564a f13053a;
    private String p;
    private String q;
    private long r;
    private String s;
    private String t;
    private VideoMakerBuilder u;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g f13055a;

        AnonymousClass3(com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            this.f13055a = gVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c
        public void onFailed(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.b bVar, final String str, String str2) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f13055a, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.r

                /* renamed from: a  reason: collision with root package name */
                private final String f13071a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.g) obj).b(this.f13071a, null);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13071a = str;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c
        public void onSuccess(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.b bVar, final String str) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f13055a, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.s

                /* renamed from: a  reason: collision with root package name */
                private final String f13072a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.g) obj).a(this.f13072a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13072a = str;
                }
            });
        }
    }

    public static void e() {
        if (!v && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fetch_video_so_6190", false)) {
            v = b;
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "UploadVideoModel#initVideoCovertSo", h.f13061a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(com.xunmeng.pinduoduo.upload_base.a.a aVar, float f) {
        if (aVar != null) {
            aVar.e(f);
        }
    }

    public void c() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.u, c.f13056a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x019e, code lost:
        if (android.text.TextUtils.isEmpty(r3.getDownloadUrl()) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01dd, code lost:
        if (android.text.TextUtils.isEmpty(r3.getDownloadUrl()) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01df, code lost:
        com.xunmeng.pinduoduo.chat.api.foundation.t.d(25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01e3, code lost:
        com.xunmeng.pinduoduo.chat.api.foundation.t.d(26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01e6, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.xunmeng.pinduoduo.chat.api.foundation.g<com.xunmeng.pinduoduo.upload_base.entity.VideoUploadEntity> r17) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b.d(com.xunmeng.pinduoduo.chat.api.foundation.g):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(VideoUploadEntity videoUploadEntity, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
        try {
            String str = this.q;
            if (TextUtils.isEmpty(str)) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_transcode_video_6340", b)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u0007354\u0005\u0007%s", "0", videoUploadEntity.getLocalPath());
                    mediaMetadataRetriever.setDataSource(videoUploadEntity.getLocalPath());
                } else {
                    mediaMetadataRetriever.setDataSource(this.p);
                }
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
                if (frameAtTime == null) {
                    frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                }
                mediaMetadataRetriever.release();
                str = a.b(frameAtTime, com.xunmeng.pinduoduo.chat.unifylayer.util.a.a());
            }
            new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.d(str, this.t, this.r, false, null).m(new AnonymousClass3(gVar));
        } catch (Exception e) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_parse_video_failed));
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007359\u0005\u0007%s\u0005\u0007%s", "0", this.p, Log.getStackTraceString(e));
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(gVar, i.f13062a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(float f) {
        a.InterfaceC0564a interfaceC0564a = this.f13053a;
        if (interfaceC0564a != null) {
            interfaceC0564a.a(f * 0.5f * 0.01f);
        }
    }

    public b(long j, String str, String str2, String str3, a.InterfaceC0564a interfaceC0564a) {
        this.r = j;
        this.p = str;
        this.s = str2;
        this.t = str3;
        this.f13053a = interfaceC0564a;
    }

    public b(long j, String str, String str2, String str3, String str4, a.InterfaceC0564a interfaceC0564a) {
        this.r = j;
        this.p = str;
        this.s = str3;
        this.t = str4;
        this.f13053a = interfaceC0564a;
        this.q = str2;
    }

    private void w(final com.xunmeng.pinduoduo.chat.api.foundation.g<String> gVar, final VideoUploadEntity videoUploadEntity) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "UploadVideoModel#uploadCover", new Runnable(this, videoUploadEntity, gVar) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.f

            /* renamed from: a  reason: collision with root package name */
            private final b f13059a;
            private final VideoUploadEntity b;
            private final com.xunmeng.pinduoduo.chat.api.foundation.g c;

            @Override // java.lang.Runnable
            public void run() {
                this.f13059a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13059a = this;
                this.b = videoUploadEntity;
                this.c = gVar;
            }
        });
    }

    private Pair<Boolean, String> x(String str, VideoUploadEntity videoUploadEntity, final com.xunmeng.pinduoduo.upload_base.a.a aVar) {
        String localPath = videoUploadEntity.getLocalPath();
        String b2 = com.xunmeng.pinduoduo.chat.unifylayer.util.a.b(localPath);
        this.u = VideoMakerBuilder.createDefaultBuilder(NewBaseApplication.b, str).setProgressListener(new VideoMaker.VideoMakerProgressListener(aVar) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.g

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.upload_base.a.a f13060a;

            @Override // com.xunmeng.pdd_av_foundation.av_converter.controller.VideoMaker.VideoMakerProgressListener
            public void onProgress(float f) {
                b.g(this.f13060a, f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13060a = aVar;
            }
        });
        com.xunmeng.pinduoduo.apollo.a l = com.xunmeng.pinduoduo.apollo.a.l();
        Boolean valueOf = Boolean.valueOf((boolean) b);
        if (l.s("ab_chat_set_compress_bitrate_6340", b)) {
            this.u.setCompressSize(720, 1280).forceCompress(b).setCompressBitrate(y());
        } else {
            this.u.setCompressBitrate(y());
        }
        String makeVideo = this.u.makeVideo(localPath, b2);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000734B\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", localPath, b2, makeVideo);
        if (!TextUtils.isEmpty(makeVideo)) {
            return new Pair<>(valueOf, makeVideo);
        }
        if (AbTest.isTrue("ab_chat_enable_send_origin_video_when_compress_failed_6740", false)) {
            if (aVar != null) {
                aVar.e(100.0f);
            }
            return new Pair<>(valueOf, localPath);
        }
        return new Pair<>(false, com.pushsdk.a.d);
    }

    private int y() {
        int q = com.xunmeng.pinduoduo.basekit.util.l.q((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.apollo.a.l().y("chat.compress_bit_rate", "{}"), JsonObject.class), Build.MODEL);
        if (q <= 0) {
            q = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("chat.video_compress_bitrate", "2500000"));
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000734G\u0005\u0007%s", "0", Integer.valueOf(q));
        return q;
    }
}
