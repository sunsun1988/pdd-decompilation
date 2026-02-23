package com.xunmeng.pinduoduo.goods.util;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f16196a = 100;
    public static int b = 60501;
    public static int c = 60700;

    public static void d(int i, String str, String str2) {
        if (!com.xunmeng.pinduoduo.goods.a.b.c()) {
            return;
        }
        ErrorReportParams.a p = new ErrorReportParams.a().i(NewBaseApplication.getContext()).q(30015).o(i).p(str);
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "additional", str2);
            p.A(hashMap);
        }
        ITracker.PMMReport().errorReport(p.F());
    }
}
