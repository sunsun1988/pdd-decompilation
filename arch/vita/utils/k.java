package com.xunmeng.pinduoduo.arch.vita.utils;

import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {
    private static boolean c;
    private static volatile List<String> d = new ArrayList();

    private static List<String> e() {
        if (!c) {
            f();
            com.xunmeng.pinduoduo.arch.vita.b.a.h().e("component.vita_gc_black_list_comp", false, l.b);
            c = true;
        }
        return new ArrayList(d);
    }

    public static boolean a(String str) {
        List<String> e;
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str) || (e = e()) == null) {
            return false;
        }
        return e.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        List list = (List) o.c(com.xunmeng.pinduoduo.arch.vita.b.a.h().b("component.vita_gc_black_list_comp", "[]"), new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.arch.vita.utils.e_0$1
        }.getType());
        if (list == null) {
            d = new ArrayList();
        } else {
            d = new ArrayList(list);
        }
    }
}
