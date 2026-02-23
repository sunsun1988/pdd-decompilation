package com.xunmeng.pinduoduo.social.common.q.c;

import android.util.Log;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import com.xunmeng.pinduoduo.timeline.extension.cmt.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static a.C0904a b() {
        return com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TIMELINE.getBizType(), "obsolete_code").n("stack_trace", Log.getStackTraceString(new Throwable()));
    }

    public static void a(String str) {
        if (!ci.M()) {
            return;
        }
        b().m(BaseFragment.EXTRA_KEY_SCENE, str).o();
    }
}
