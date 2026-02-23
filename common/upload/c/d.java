package com.xunmeng.pinduoduo.common.upload.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    public static String a(Set<Integer> set) {
        if (set != null && set.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (Integer num : set) {
                sb.append(num);
                sb.append("-");
            }
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }

    public static Set<Integer> b(String str) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        if (TextUtils.isEmpty(str)) {
            return copyOnWriteArraySet;
        }
        for (String str2 : com.xunmeng.pinduoduo.aop_defensor.l.k(str, "-")) {
            copyOnWriteArraySet.add(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.h.c(str2)));
        }
        return copyOnWriteArraySet;
    }

    public static String c(com.xunmeng.pinduoduo.common.upload.entity.h hVar) {
        String m;
        if (hVar == null) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        sb.append("is_parallel");
        sb.append("=");
        sb.append(hVar.e());
        sb.append(",");
        sb.append("part_num");
        sb.append("=");
        sb.append(hVar.i());
        sb.append(",");
        sb.append("part_set");
        sb.append("=");
        sb.append(a(hVar.h()));
        sb.append(",");
        sb.append("sign_id");
        sb.append("=");
        sb.append(hVar.k());
        sb.append(",");
        sb.append("upload_host");
        sb.append("=");
        if (TextUtils.isEmpty(hVar.m())) {
            m = com.pushsdk.a.d;
        } else {
            m = hVar.m();
        }
        sb.append(m);
        sb.append(",");
        sb.append("file_size");
        sb.append("=");
        sb.append(hVar.o());
        sb.append(",");
        sb.append("last_modified");
        sb.append("=");
        sb.append(hVar.c());
        sb.append(",");
        sb.append("sign_time");
        sb.append("=");
        sb.append(hVar.a());
        sb.append(",");
        sb.append("}");
        String sb2 = sb.toString();
        Logger.logI("Galerie.Upload.BreakPointInfoParseUtil", "parse info2str end: " + sb2, "0");
        return sb2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "part_set") != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xunmeng.pinduoduo.common.upload.entity.h d(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.c.d.d(java.lang.String):com.xunmeng.pinduoduo.common.upload.entity.h");
    }
}
