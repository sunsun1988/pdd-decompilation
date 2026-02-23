package com.xunmeng.pinduoduo.timeline.panelview;

import android.net.Uri;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {
    public static String a(String str, int i) {
        String queryParameter;
        try {
            Uri parse = Uri.parse(str);
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            for (String str2 : queryParameterNames) {
                if (TextUtils.equals(str2, Consts.PAGE_SOURCE)) {
                    queryParameter = String.valueOf(i);
                } else {
                    queryParameter = parse.getQueryParameter(str2);
                }
                clearQuery.appendQueryParameter(str2, queryParameter);
            }
            return clearQuery.build().toString();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            PLog.e("Pdd.SendMomentsPanelUtils", "getRealJumpUrl", e);
            return str;
        }
    }
}
