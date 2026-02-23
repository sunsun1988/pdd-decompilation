package com.xunmeng.pinduoduo.mall.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.mall.MallFragment;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private static final Map<String, List<Reference<MallFragment>>> e = new HashMap();

    public static void a(String str, MallFragment mallFragment) {
        if (!TextUtils.isEmpty(str) && mallFragment != null) {
            Map<String, List<Reference<MallFragment>>> map = e;
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
            if (list == null) {
                list = new ArrayList();
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, list);
            }
            list.add(new WeakReference(mallFragment));
        }
    }

    public static void b(String str, MallFragment mallFragment) {
        List list;
        if (TextUtils.isEmpty(str) || mallFragment == null || (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(e, str)) == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MallFragment mallFragment2 = (MallFragment) ((Reference) V.next()).get();
            if (mallFragment2 == null || mallFragment2.isDetached() || mallFragment2 == mallFragment) {
                V.remove();
            }
        }
    }

    public static MallFragment c(String str) {
        List list;
        if (TextUtils.isEmpty(str) || (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(e, str)) == null) {
            return null;
        }
        ListIterator listIterator = list.listIterator(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        while (listIterator.hasPrevious()) {
            MallFragment mallFragment = (MallFragment) ((Reference) listIterator.previous()).get();
            if (mallFragment != null && !mallFragment.isDetached()) {
                return mallFragment;
            }
            listIterator.remove();
        }
        return null;
    }

    public static String d(String str) {
        MallFragment c = c(str);
        if (c == null) {
            return com.pushsdk.a.d;
        }
        return Integer.toString(c.hashCode());
    }
}
