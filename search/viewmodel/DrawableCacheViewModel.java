package com.xunmeng.pinduoduo.search.viewmodel;

import android.arch.lifecycle.ViewModel;
import android.graphics.drawable.Drawable;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DrawableCacheViewModel extends ViewModel {
    private Map<String, Drawable> c = new HashMap(2);

    public Drawable a(String str) {
        return (Drawable) l.h(this.c, str);
    }

    public void b(String str, Drawable drawable) {
        l.I(this.c, str, drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.c.clear();
    }
}
