package com.xunmeng.pinduoduo.apm.leak;

import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.p;
import android.arch.lifecycle.q;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ViewModelWatcher extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, ViewModel> f6650a;

    public ViewModelWatcher(q qVar) {
        HashMap hashMap = new HashMap();
        this.f6650a = hashMap;
        try {
            Field declaredField = p.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(qVar.getViewModelStore());
            com.xunmeng.pinduoduo.apm.common.b.d("Leak.ViewModelWatcher", "mMap == " + map);
            if (map != null) {
                hashMap.clear();
                hashMap.putAll(map);
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.d("Leak.ViewModelWatcher", e + com.pushsdk.a.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        com.xunmeng.pinduoduo.apm.common.b.d("Leak.ViewModelWatcher", "will watch viewModel == " + this.f6650a);
        for (ViewModel viewModel : this.f6650a.values()) {
            h.t().x(viewModel);
        }
    }
}
