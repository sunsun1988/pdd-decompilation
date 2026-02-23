package com.xunmeng.pinduoduo.search.fragment;

import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class BaseResultFragment extends SlidePDDFragment implements com.xunmeng.pinduoduo.fragment_slide.b.a {
    protected View c;

    /* renamed from: a  reason: collision with root package name */
    private int f20173a = 1;
    protected BaseLoadingListAdapter.OnBindListener d = new BaseLoadingListAdapter.OnBindListener() { // from class: com.xunmeng.pinduoduo.search.fragment.BaseResultFragment.1
        @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
        public void onBind(RecyclerView.Adapter adapter, int i) {
            if (BaseResultFragment.this.c == null) {
                return;
            }
            if (i > 20) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(BaseResultFragment.this.c, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(BaseResultFragment.this.c, 8);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void initGoTopPosition(BaseActivity baseActivity, int[] iArr) {
        if (iArr.length >= 2) {
            iArr[0] = 11;
            iArr[1] = 31;
        }
        super.initGoTopPosition(baseActivity, iArr);
    }

    @Override // com.xunmeng.pinduoduo.fragment_slide.b.a
    public Fragment b() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof com.xunmeng.pinduoduo.search.k.f) {
            return ((com.xunmeng.pinduoduo.search.k.f) parentFragment).q();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public ForwardProps getForwardProps() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof BaseFragment) {
            return ((BaseFragment) parentFragment).getForwardProps();
        }
        return super.getForwardProps();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(int i) {
        Fragment parentFragment;
        Fragment parentFragment2 = getParentFragment();
        if (parentFragment2 != null && (parentFragment = parentFragment2.getParentFragment()) != null && (parentFragment instanceof NewSearchFragment) && parentFragment.isAdded()) {
            ((NewSearchFragment) parentFragment).k(i);
        }
    }

    public void i() {
        if (com.xunmeng.pinduoduo.search.s.u.L()) {
            this.pvCount = 0;
        }
    }

    public void j(Map map) {
        if (!isAdded() || !com.xunmeng.pinduoduo.search.s.u.L()) {
            return;
        }
        if (this.pvCount > 0) {
            if (this.epvTracker != null) {
                this.epvTracker.e();
            }
        } else {
            EventTrackSafetyUtils.trackEvent(this, EventTrackSafetyUtils.FragmentType.CURRENT, new EventWrapper(EventStat.Op.PV), map);
        }
        this.pvCount++;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof com.xunmeng.pinduoduo.search.k.f) {
            return !((com.xunmeng.pinduoduo.search.k.f) parentFragment).p();
        }
        return false;
    }

    public void g(int i) {
        this.f20173a = i;
    }

    public boolean e() {
        return false;
    }

    public int f() {
        return this.f20173a;
    }
}
