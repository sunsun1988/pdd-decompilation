package com.xunmeng.pinduoduo.share.utils;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static <E> void a(List<E> list, E e) {
        if (list != null && !list.isEmpty() && e != null) {
            while (list.contains(e)) {
                list.remove(e);
            }
        }
    }
}
