package com.xunmeng.pinduoduo.permission.scene_manager;

import android.text.TextUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {
    public static String a(String str, String str2, String[] strArr, String str3) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            String l = q.a().l(str, str2);
            if (!TextUtils.isEmpty(l)) {
                return l;
            }
        } else if (strArr == null || strArr.length == 0 || str3 == null) {
            return null;
        } else {
            List<String> r = q.a().r(strArr, str3);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(r) == 3 && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 2))) {
                return (String) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 2);
            }
        }
        return null;
    }
}
