package com.xunmeng.pinduoduo.shortcut;

import android.content.pm.ShortcutInfo;
import java.util.function.Function;

/* loaded from: classes5.dex */
public final /* synthetic */ class d implements Function {

    /* renamed from: a  reason: collision with root package name */
    static final Function f20835a = new d();

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        return ((ShortcutInfo) obj).getId();
    }

    private d() {
    }
}
