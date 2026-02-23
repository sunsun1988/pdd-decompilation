package com.xunmeng.pinduoduo.mall.q;

import android.support.v7.widget.StaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.mall.b.bg;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends h {
    protected ITrack j;
    private StaggeredGridLayoutManager k;

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public List<Trackable> getTrackables() {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        BaseFragment baseFragment = this.d.get();
        if (baseFragment == null || !baseFragment.isAdded() || (staggeredGridLayoutManager = this.k) == null || this.j == null) {
            return null;
        }
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int i = i(this.k.v(new int[spanCount]));
        ArrayList arrayList = new ArrayList();
        for (int i2 = this.k.t(new int[spanCount])[0]; i2 <= i; i2++) {
            if (e(this.k.findViewByPosition(i2))) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return this.j.findTrackables(arrayList);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public void track(List<Trackable> list) {
        BaseFragment baseFragment = this.d.get();
        if (baseFragment != null && baseFragment.isAdded() && list != null && !list.isEmpty()) {
            ITrack iTrack = this.j;
            if (iTrack instanceof bg) {
                ((bg) iTrack).track(list);
            }
        }
    }

    public j(WeakReference<BaseFragment> weakReference, StaggeredGridLayoutManager staggeredGridLayoutManager, ITrack iTrack) {
        this.k = staggeredGridLayoutManager;
        this.j = iTrack;
        this.d = weakReference;
    }
}
