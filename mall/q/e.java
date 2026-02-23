package com.xunmeng.pinduoduo.mall.q;

import android.support.v7.widget.StaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends h {
    private StaggeredGridLayoutManager j;
    private com.xunmeng.pinduoduo.mall.b.c k;

    private List<Trackable> l(ITrack iTrack) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.j;
        if (staggeredGridLayoutManager != null && iTrack != null) {
            int spanCount = staggeredGridLayoutManager.getSpanCount();
            int i = i(this.j.v(new int[spanCount]));
            ArrayList arrayList = new ArrayList();
            for (int i2 = this.j.t(new int[spanCount])[0]; i2 <= i; i2++) {
                if (e(this.j.findViewByPosition(i2))) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            return iTrack.findTrackables(arrayList);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public List<Trackable> getTrackables() {
        BaseFragment baseFragment = this.d.get();
        if (baseFragment != null && baseFragment.isAdded()) {
            ArrayList arrayList = new ArrayList();
            List<Trackable> l = l(this.k);
            if (l != null && !l.isEmpty()) {
                arrayList.addAll(l);
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public void track(List<Trackable> list) {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        BaseFragment baseFragment = this.d.get();
        if (baseFragment != null && baseFragment.isAdded() && list != null && !list.isEmpty() && (cVar = this.k) != null) {
            cVar.track(list);
        }
    }

    public e(WeakReference<BaseFragment> weakReference, StaggeredGridLayoutManager staggeredGridLayoutManager, com.xunmeng.pinduoduo.mall.b.c cVar) {
        this.d = weakReference;
        this.j = staggeredGridLayoutManager;
        this.k = cVar;
    }
}
