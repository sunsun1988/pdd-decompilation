package com.xunmeng.pinduoduo.search.filter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchInnerFilterViewController implements IInnerFilterViewController {
    private PDDFragment fragment;
    private AbstractSearchFilterView mInnerFilterView;

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void addOnWindowVisibilityChangedListener(com.xunmeng.pinduoduo.app_search_common.filter.k kVar) {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null && kVar != null) {
            abstractSearchFilterView.d(kVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void bindData(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null && cVar != null) {
            abstractSearchFilterView.b(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void dismissView() {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null) {
            abstractSearchFilterView.f();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public int getViewVisibility() {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null) {
            return abstractSearchFilterView.getVisibility();
        }
        return 8;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void hideLocalLoading() {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null) {
            abstractSearchFilterView.i();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void initView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null) {
            viewGroup.removeView(abstractSearchFilterView);
        }
        AbstractSearchFilterView abstractSearchFilterView2 = (AbstractSearchFilterView) layoutInflater.inflate(R.layout.pdd_res_0x7f0c04d4, viewGroup, false);
        this.mInnerFilterView = abstractSearchFilterView2;
        abstractSearchFilterView2.setFragment(this.fragment);
        this.mInnerFilterView.setVisibility(8);
        viewGroup.addView(this.mInnerFilterView);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public boolean isLocalLoadingShow() {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null && abstractSearchFilterView.h()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void setConfirmListener(View.OnClickListener onClickListener) {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null && onClickListener != null) {
            abstractSearchFilterView.setConfirmListener(onClickListener);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void setData(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z) {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null && cVar != null) {
            abstractSearchFilterView.c(cVar, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void show() {
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null) {
            abstractSearchFilterView.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public void showAsDropDown(View view) {
        if (view == null) {
            show();
            return;
        }
        int top = view.getTop() + view.getHeight();
        AbstractSearchFilterView abstractSearchFilterView = this.mInnerFilterView;
        if (abstractSearchFilterView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) abstractSearchFilterView.getLayoutParams();
            if (marginLayoutParams.topMargin != top) {
                marginLayoutParams.topMargin = top;
                this.mInnerFilterView.setLayoutParams(marginLayoutParams);
            }
            this.mInnerFilterView.e();
        }
    }

    public void setFragment(PDDFragment pDDFragment) {
        this.fragment = pDDFragment;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.IInnerFilterViewController
    public View getContentView() {
        return this.mInnerFilterView;
    }
}
