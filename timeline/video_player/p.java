package com.xunmeng.pinduoduo.timeline.video_player;

import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {
    public static void a() {
        if (ci.h()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "VideoPlayerReportUtil#videoPlayerStartReport", q.f24932a);
        }
    }

    public static void b() {
        if (ci.h()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "VideoPlayerReportUtil#videoPlayerFailReport", r.f24933a);
        }
    }

    public static void c() {
        if (ci.h()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "VideoPlayerReportUtil#videoPlayerPauseReport", s.f24934a);
        }
    }

    public static void d(final int i) {
        if (ci.g()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "VideoPlayerReportUtil#videoPlayerErrorReport", new Runnable(i) { // from class: com.xunmeng.pinduoduo.timeline.video_player.t

                /* renamed from: a  reason: collision with root package name */
                private final int f24935a;

                @Override // java.lang.Runnable
                public void run() {
                    b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this.f24935a) { // from class: com.xunmeng.pinduoduo.timeline.video_player.u
                        private final int b;

                        @Override // com.xunmeng.pinduoduo.amui.a.c
                        public void a() {
                            com.xunmeng.pinduoduo.timeline.extension.cmt.a.a("video", "video_fail_error").k(Consts.ERRPR_CODE, this.b).o();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = r1;
                        }
                    }).c("VideoPlayerReportUtil");
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24935a = i;
                }
            });
        }
    }
}
