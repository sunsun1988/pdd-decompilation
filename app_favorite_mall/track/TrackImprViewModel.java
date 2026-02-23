package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.arch.lifecycle.ViewModel;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TrackImprViewModel extends ViewModel {
    private WeakReference<a> c;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void d();
    }

    public void a(a aVar) {
        this.c = new WeakReference<>(aVar);
    }

    public void b() {
        a aVar;
        WeakReference<a> weakReference = this.c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.d();
        }
    }
}
