package com.xunmeng.pinduoduo.favbase;

import android.arch.lifecycle.ViewModel;
import com.xunmeng.android_ui.swipe.SwipeMenuLayout;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SwipeMenuLayoutViewModel extends ViewModel implements com.xunmeng.android_ui.swipe.b {
    private WeakReference<SwipeMenuLayout> c;

    @Override // com.xunmeng.android_ui.swipe.b
    public SwipeMenuLayout a() {
        WeakReference<SwipeMenuLayout> weakReference = this.c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.xunmeng.android_ui.swipe.b
    public void b(SwipeMenuLayout swipeMenuLayout) {
        this.c = new WeakReference<>(swipeMenuLayout);
    }
}
