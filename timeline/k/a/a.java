package com.xunmeng.pinduoduo.timeline.k.a;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.timeline.extension.cmt.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a(String str, String str2, int i, String str3) {
        a.C0904a a2 = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a("timeline", "momentdelete");
        if (TextUtils.isEmpty(str)) {
            str = EBizType.UNKNOWN_BIZCODE;
        }
        a2.h("page", str).h(Consts.ERRPR_CODE, String.valueOf(i)).j("broadcast_sn", str2).j(Consts.ERROR_MSG, str3).o();
    }
}
