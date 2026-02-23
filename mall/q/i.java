package com.xunmeng.pinduoduo.mall.q;

import android.support.v7.widget.LinearLayoutManager;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends h {
    private LinearLayoutManager j;
    private ITrack k;

    private List<Trackable> l(ITrack iTrack) {
        LinearLayoutManager linearLayoutManager = this.j;
        if (linearLayoutManager != null && iTrack != null) {
            int findLastVisibleItemPosition = this.j.findLastVisibleItemPosition();
            ArrayList arrayList = new ArrayList();
            for (int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
                if (e(this.j.findViewByPosition(findFirstVisibleItemPosition))) {
                    arrayList.add(Integer.valueOf(findFirstVisibleItemPosition));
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
        ITrack iTrack;
        BaseFragment baseFragment = this.d.get();
        if (baseFragment != null && baseFragment.isAdded() && list != null && !list.isEmpty() && (iTrack = this.k) != null) {
            iTrack.track(list);
        }
    }

    public i(WeakReference<BaseFragment> weakReference, LinearLayoutManager linearLayoutManager, ITrack iTrack) {
        this.d = weakReference;
        this.j = linearLayoutManager;
        this.k = iTrack;
    }
}
