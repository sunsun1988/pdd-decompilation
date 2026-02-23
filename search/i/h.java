package com.xunmeng.pinduoduo.search.i;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.view.View;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryEntity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20332a;
    private d h;
    private List<HotQueryEntity> i;
    public MutableLiveData<Boolean> b = new MutableLiveData<>();
    private final MutableLiveData<List<HotQueryEntity>> j = new MutableLiveData<>();

    public void c(View view, b bVar, PDDFragment pDDFragment) {
        if (com.android.efix.d.c(new Object[]{view, bVar, pDDFragment}, this, f20332a, false, 11439).f1422a) {
            return;
        }
        this.h = new d(view, bVar, pDDFragment);
    }

    public void d(String str, List<HotQueryEntity> list) {
        if (com.android.efix.d.c(new Object[]{str, list}, this, f20332a, false, 11443).f1422a) {
            return;
        }
        this.i = list;
        d dVar = this.h;
        if (dVar != null) {
            dVar.b(str, list);
            this.j.postValue(list);
        }
    }

    public void e(LifecycleOwner lifecycleOwner, Observer<List<HotQueryEntity>> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20332a, false, 11446).f1422a) {
            return;
        }
        this.j.observe(lifecycleOwner, observer);
    }

    public boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20332a, false, 11449);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<HotQueryEntity> list = this.i;
        return list == null || list.isEmpty();
    }

    public void g() {
        d dVar;
        if (!com.android.efix.d.c(new Object[0], this, f20332a, false, 11452).f1422a && (dVar = this.h) != null) {
            dVar.c();
        }
    }
}
