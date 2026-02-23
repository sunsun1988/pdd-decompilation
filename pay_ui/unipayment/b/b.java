package com.xunmeng.pinduoduo.pay_ui.unipayment.b;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album.album.adapter.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18924a;
    private static final Pattern h = Pattern.compile("\\$\\{.*\\}");
    private static final Pattern i = Pattern.compile("\\$\\{SS\\.S*\\}");

    public static List<StyleTextEntity> b(PayChannel payChannel) {
        e c = d.c(new Object[]{payChannel}, null, f18924a, true, 22554);
        if (c.f1422a) {
            return (List) c.b;
        }
        PayChannel.Additional additional = payChannel.additional;
        if (additional == null) {
            return null;
        }
        return c(JSONFormatUtils.fromJson2List(additional.paySubRichContent, PayChannel.IconContentVO.class));
    }

    public static List<StyleTextEntity> c(List<PayChannel.IconContentVO> list) {
        e c = d.c(new Object[]{list}, null, f18924a, true, 22557);
        if (c.f1422a) {
            return (List) c.b;
        }
        return g(list, false);
    }

    public static List<StyleTextEntity> d(List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list, long j) {
        e c = d.c(new Object[]{list, new Long(j)}, null, f18924a, true, 22562);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.pay_core.entity.pay.a aVar = (com.xunmeng.pinduoduo.pay_core.entity.pay.a) V.next();
            if (aVar != null) {
                if (aVar.f18901a != 1 && aVar.f18901a != 3) {
                    if (aVar.f18901a == 2) {
                        PayChannel.IconContentVO iconContentVO = new PayChannel.IconContentVO();
                        iconContentVO.type = PayChannel.IconContentVO.TYPE_ICON;
                        iconContentVO.icon = aVar.f;
                        iconContentVO.cssVO = new PayChannel.a();
                        iconContentVO.cssVO.c = aVar.h;
                        iconContentVO.cssVO.d = aVar.g;
                        iconContentVO.cssVO.e = aVar.i;
                        arrayList.add(iconContentVO);
                    }
                } else {
                    PayChannel.IconContentVO iconContentVO2 = new PayChannel.IconContentVO();
                    iconContentVO2.cssVO = new PayChannel.a();
                    iconContentVO2.cssVO.b = aVar.c;
                    iconContentVO2.cssVO.f18900a = aVar.d;
                    iconContentVO2.type = PayChannel.IconContentVO.TYPE_TEXT;
                    if (aVar.f18901a == 3) {
                        iconContentVO2.content = f(Math.max((aVar.e * 1000) - j, 0L), aVar.b);
                    } else {
                        iconContentVO2.content = aVar.b;
                    }
                    arrayList.add(iconContentVO2);
                }
            }
        }
        return c(arrayList);
    }

    public static a e(List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list) {
        e c = d.c(new Object[]{list}, null, f18924a, true, 22565);
        if (c.f1422a) {
            return (a) c.b;
        }
        a aVar = new a();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.pay_core.entity.pay.a aVar2 = (com.xunmeng.pinduoduo.pay_core.entity.pay.a) V.next();
                if (aVar2 != null && aVar2.f18901a == 3 && !TextUtils.isEmpty(aVar2.b)) {
                    aVar.b = Math.max(aVar.b, aVar2.e);
                    aVar.f18923a = true;
                    Matcher matcher = i.matcher(aVar2.b);
                    int i2 = 0;
                    while (matcher.find()) {
                        i2 = Math.max(i2, (matcher.end() - matcher.start()) - 6);
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                aVar.c = 1000;
                            } else {
                                aVar.c = 1;
                            }
                        } else {
                            aVar.c = 10;
                        }
                    } else {
                        aVar.c = 100;
                    }
                }
            }
        }
        return aVar;
    }

    public static String f(long j, String str) {
        e c = d.c(new Object[]{new Long(j), str}, null, f18924a, true, 22567);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long j2 = j / 1000;
        long j3 = j2 % 60;
        float f = (((float) j) / 1000.0f) % 60.0f;
        long j4 = j2 / 60;
        String replace = str.replace("${SS}", j(j3)).replace("${MM}", j(j4 % 60)).replace("${HH}", j(j4 / 60));
        Matcher matcher = i.matcher(replace);
        while (matcher.find()) {
            String h2 = h.h("%." + Math.max(0, (matcher.end() - matcher.start()) - 6) + f.j, Float.valueOf(f));
            if (f < 10.0f) {
                h2 = "0" + h2;
            }
            replace = replace.replace(matcher.group(), h2);
        }
        return h.matcher(replace).replaceAll(com.pushsdk.a.d);
    }

    private static String j(long j) {
        e c = d.c(new Object[]{new Long(j)}, null, f18924a, true, 22568);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (j < 10) {
            return "0" + j;
        }
        return String.valueOf(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.xunmeng.pinduoduo.entity.StyleTextEntity> g(java.util.List<com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel.IconContentVO> r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.pay_ui.unipayment.b.b.g(java.util.List, boolean):java.util.List");
    }
}
