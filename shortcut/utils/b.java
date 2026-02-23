package com.xunmeng.pinduoduo.shortcut.utils;

import com.xunmeng.pinduoduo.shortcut.utils.DynamicShortcutUtils;
import java.util.Comparator;

/* loaded from: classes5.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f20837a = new b();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int v;
        v = DynamicShortcutUtils.v((DynamicShortcutUtils.Shortcut) obj, (DynamicShortcutUtils.Shortcut) obj2);
        return v;
    }

    private b() {
    }
}
