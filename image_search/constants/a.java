package com.xunmeng.pinduoduo.image_search.constants;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_search_common.g.c;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static void a(int i, String str) {
        String format;
        if (i != 1) {
            format = null;
        } else {
            format = ImString.format(R.string.app_image_search_history_exception_file_not_found, str);
        }
        if (format != null) {
            b(i, format);
        }
    }

    public static void b(int i, String str) {
        PLog.logE("DecryptException", str, "0");
        c.a(i, str);
    }
}
