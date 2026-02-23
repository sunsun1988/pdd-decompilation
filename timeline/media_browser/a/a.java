package com.xunmeng.pinduoduo.timeline.media_browser.a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.common.apm.c;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import com.xunmeng.pinduoduo.timeline.videoalbum.vo.Process;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private final c c = new c();
    private String d;

    public void b() {
        com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.PHOTO_BROWSER.getBizType(), "download_video").i("success", TextUtils.equals(this.d, "success")).i("ab_value", ap.t()).l("cpu_time", this.c.d - this.c.c).l("wall_time", this.c.b - this.c.f21774a).q("MediaBrowserResourceTrack");
    }

    public void a(Process process, String str) {
        if (!ap.u()) {
            return;
        }
        this.d = str;
        if (process == Process.START) {
            this.c.f21774a = SystemClock.elapsedRealtime();
            this.c.c = 0L;
        } else if (process == Process.END) {
            this.c.d = SystemClock.currentThreadTimeMillis();
            this.c.b = SystemClock.elapsedRealtime();
            b();
        }
    }
}
