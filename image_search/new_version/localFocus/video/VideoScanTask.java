package com.xunmeng.pinduoduo.image_search.new_version.localFocus.video;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResponse;
import com.xunmeng.pinduoduo.image_search.h.o;
import com.xunmeng.pinduoduo.image_search.new_version.ac;
import com.xunmeng.pinduoduo.image_search.new_version.au;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.i;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.VideoScanTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoScanTask {

    /* renamed from: a  reason: collision with root package name */
    com.xunmeng.pinduoduo.image_search.new_version.localFocus.i f16579a;
    FragmentActivity b;
    public String c;
    public String d;
    public String e;
    private com.xunmeng.pinduoduo.chat.api.foundation.c<VideoSearchResult> s;
    private String u;
    private String v;
    private boolean q = false;
    private l r = new l();
    private long t = p.c((Long) m.a.a((JsonObject) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("search.app_image_search_video_cut_duration_config_5840", "{\n    \"duration\": 2000\n}"), JsonObject.class)).g(a.f16580a).g(b.f16581a).c(2000L));

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class VideoSearchResult {
        public ImageSearchResponse response;
        public boolean success;

        public VideoSearchResult(boolean z) {
            this.success = z;
        }
    }

    public synchronized void h(boolean z) {
        final VideoSearchResult videoSearchResult = new VideoSearchResult(z);
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(this.s, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, videoSearchResult) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.e

            /* renamed from: a  reason: collision with root package name */
            private final VideoScanTask f16583a;
            private final VideoScanTask.VideoSearchResult b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f16583a.k(this.b, (com.xunmeng.pinduoduo.chat.api.foundation.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16583a = this;
                this.b = videoSearchResult;
            }
        });
    }

    private void w(int i, Bitmap bitmap) {
        VideoSearchOutput a2;
        if (bitmap == null) {
            return;
        }
        com.xunmeng.almighty.service.ai.c.a c = this.r.c(i, bitmap);
        String b = h.b(c);
        if (!TextUtils.isEmpty(b)) {
            ac.C("video", b);
        }
        if (1 == i && (a2 = h.a(c)) != null && a2.getImages() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(a2.getImages()) > 0) {
            y(a2);
        }
        bitmap.recycle();
    }

    private void x(final com.xunmeng.pinduoduo.app_album_resource.entity.d dVar) {
        this.f16579a.c(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, dVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.d
            private final VideoScanTask b;
            private final com.xunmeng.pinduoduo.app_album_resource.entity.d c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.l(this.c, (i.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = dVar;
            }
        }, this.u);
    }

    public Bitmap f(com.xunmeng.pinduoduo.app_album_resource.entity.d dVar) {
        String str = dVar.path;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            MediaMetadataRetriever q = com.xunmeng.pinduoduo.sensitive_api.c.q(new MediaMetadataRetriever(), str);
            Bitmap frameAtTime = q.getFrameAtTime();
            q.release();
            return frameAtTime;
        } catch (Exception e) {
            Logger.e("PDD.VideoScanTask", e);
            return null;
        }
    }

    public void g(final com.xunmeng.pinduoduo.app_album_resource.entity.d dVar, com.xunmeng.pinduoduo.chat.api.foundation.c<VideoSearchResult> cVar) {
        this.s = cVar;
        if (!this.q) {
            x(dVar);
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Search, "VideoScanTask#videoScan", new Runnable(this, dVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.c

                /* renamed from: a  reason: collision with root package name */
                private final VideoScanTask f16582a;
                private final com.xunmeng.pinduoduo.app_album_resource.entity.d b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16582a.n(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16582a = this;
                    this.b = dVar;
                }
            });
        }
    }

    public void i() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.r, f.f16584a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(final com.xunmeng.pinduoduo.app_album_resource.entity.d dVar, i.a aVar) {
        if (aVar.f16566a) {
            this.r.b(this.u, aVar.b, new com.xunmeng.pinduoduo.arch.foundation.a.a(this, dVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.g
                private final VideoScanTask b;
                private final com.xunmeng.pinduoduo.app_album_resource.entity.d c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.m(this.c, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = dVar;
                }
            });
            return;
        }
        h(false);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073K2\u0005\u0007%s", "0", Integer.valueOf(aVar.b));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(com.xunmeng.pinduoduo.app_album_resource.entity.d dVar, Boolean bool) {
        if (bool != null && p.g(bool)) {
            this.q = true;
            g(dVar, this.s);
            return;
        }
        h(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(com.xunmeng.pinduoduo.app_album_resource.entity.d dVar) {
        int min = (int) (((int) Math.min(dVar.f(), 30000L)) / this.t);
        try {
            MediaMetadataRetriever q = com.xunmeng.pinduoduo.sensitive_api.c.q(new MediaMetadataRetriever(), dVar.path);
            if (min == 0) {
                w(1, q.getFrameAtTime());
            } else {
                for (int i = 1; i <= min; i++) {
                    long j = i;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kl\u0005\u0007%s", "0", Long.valueOf(this.t * j));
                    w((min - i) + 1, q.getFrameAtTime(j * this.t * 1000, 2));
                }
            }
            q.release();
        } catch (Exception e) {
            PLog.logE("PDD.VideoScanTask", Log.getStackTraceString(e), "0");
            h(false);
            com.xunmeng.pinduoduo.app_search_common.g.c.a(546669, "AlbumApi.setDataSource error");
        }
    }

    public VideoScanTask(com.xunmeng.pinduoduo.image_search.new_version.localFocus.i iVar, FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5) {
        this.f16579a = iVar;
        this.b = fragmentActivity;
        this.u = str;
        this.c = str2;
        this.v = str3;
        this.d = str4;
        this.e = str5;
    }

    private void y(VideoSearchOutput videoSearchOutput) {
        String str = StringUtil.get36UUID();
        String c = o.a().c("video");
        String str2 = this.v;
        if (str2 != null && !str2.isEmpty()) {
            c = this.v + "_video";
        }
        final String str3 = c;
        com.xunmeng.pinduoduo.image_search.controller.b.a().e(str, this.c, str3, this.d, this.e, videoSearchOutput, new au() { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.VideoScanTask.1
            @Override // com.xunmeng.pinduoduo.image_search.new_version.au
            public void a(String str4, com.xunmeng.pinduoduo.image_search.entity.f fVar) {
                if (!VideoScanTask.this.b.isFinishing() && !VideoScanTask.this.b.isDestroyed()) {
                    ForwardProps forwardProps = new ForwardProps("sjs_search_img.html");
                    forwardProps.setType("pdd_image_search_new_result");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("search_met", str3);
                        jSONObject.put("image_upload_id", str4);
                        jSONObject.put(Consts.PAGE_SOURCE, VideoScanTask.this.c);
                        jSONObject.put("ext", VideoScanTask.this.d);
                        jSONObject.put("scene_id", VideoScanTask.this.e);
                        jSONObject.put("search_scene", 1);
                        jSONObject.put("can_swipe_top_to_bottom", com.xunmeng.pinduoduo.image_search.h.d.c());
                        jSONObject.put("activity_style_", 2);
                    } catch (JSONException e) {
                        PLog.e("PDD.VideoScanTask", e);
                    }
                    forwardProps.setProps(jSONObject.toString());
                    com.xunmeng.pinduoduo.router.e.a(VideoScanTask.this.b, forwardProps, null);
                    VideoScanTask.this.h(true);
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073JV", "0");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(VideoSearchResult videoSearchResult, com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
        cVar.accept(videoSearchResult);
        this.s = null;
    }
}
