package com.xunmeng.pinduoduo.app_search_common.g;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterPrice;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7805a;

    public static boolean b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7805a, true, 4076);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str.replaceAll("\\s+", com.pushsdk.a.d));
    }

    public static boolean c(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7805a, true, 4077);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !b(str);
    }

    public static String d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7805a, true, 4078);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.l(str);
    }

    public static String e(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dVar}, null, f7805a, true, 4079);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (dVar instanceof SearchFilterPrice) {
            SearchFilterPrice searchFilterPrice = (SearchFilterPrice) dVar;
            StringBuilder sb = new StringBuilder();
            sb.append(searchFilterPrice.getStart());
            if (searchFilterPrice.getEnd() == -1) {
                sb.append(ImString.getString((int) R.string.app_search_common_search_filter_end_text_default));
            } else {
                sb.append('-');
                sb.append(searchFilterPrice.getEnd());
                sb.append("元");
            }
            return sb.toString();
        }
        return dVar.getDisplayText();
    }

    public static String f(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, null, f7805a, true, 4080);
        if (c.f1422a) {
            return (String) c.b;
        }
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        long j4 = j3 / 60000;
        long j5 = j3 % 60000;
        long j6 = j5 / 1000;
        long j7 = (j5 % 1000) - j6;
        StringBuilder sb = new StringBuilder();
        if (j2 < 10) {
            sb.append(0);
        }
        sb.append(j2);
        sb.append(':');
        if (j4 < 10) {
            sb.append('0');
        }
        sb.append(j4);
        sb.append(':');
        if (j6 < 10) {
            sb.append('0');
        }
        sb.append(j6);
        sb.append('.');
        sb.append(j7 / 100);
        return sb.toString();
    }
}
