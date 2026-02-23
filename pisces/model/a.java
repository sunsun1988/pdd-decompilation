package com.xunmeng.pinduoduo.pisces.model;

import android.os.Build;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f19302a = {"_data", "_display_name", "date_modified", "mime_type", "_size", "_id"};
    public static final String c;
    public static final String[] b = {"_data", "_display_name", "date_modified", "mime_type", "_size", "width", "height", "_id"};
    public static final String[] d = {"image/jpeg", "image/png", "image/jpg"};

    static {
        String[] strArr;
        c = strArr[4] + ">0 AND " + strArr[3] + "=? OR " + strArr[3] + "=? OR " + strArr[3] + "=? ";
    }

    public static String[] e() {
        if (AbTest.instance().isFlowControl("app_pisces_enable_query_width_5780", true)) {
            if (Build.VERSION.SDK_INT >= 16) {
                return b;
            }
            return f19302a;
        }
        return f19302a;
    }
}
