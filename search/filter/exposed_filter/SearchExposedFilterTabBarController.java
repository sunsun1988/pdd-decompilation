package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.sort.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchExposedFilterTabBarController implements IExposedFilterTabBarController {
    private i mFilterTabBar;
    private MallExposedFilterBar mMallExposedFilterBar;
    private x mallFilterClickListener;
    private int sourceType = 0;

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public View getContentView() {
        if (this.sourceType == 0) {
            return (View) this.mFilterTabBar;
        }
        return this.mMallExposedFilterBar;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public int getMeasuredHeight() {
        if (this.sourceType == 2) {
            return ScreenUtil.dip2px(40.0f);
        }
        return this.mFilterTabBar.getMeasuredHeight();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public ViewParent getParent() {
        if (this.sourceType == 0) {
            return this.mFilterTabBar.getParent();
        }
        return this.mMallExposedFilterBar.getParent();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public int getVisibility() {
        if (this.sourceType == 2) {
            return this.mMallExposedFilterBar.getVisibility();
        }
        return this.mFilterTabBar.getVisibility();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public void initTabBar(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, com.xunmeng.pinduoduo.app_search_common.filter.j jVar, boolean z) {
        if (cVar == null) {
            return;
        }
        int i = this.sourceType;
        if (i == 0) {
            this.mFilterTabBar.b(cVar, jVar);
        } else if (i == 2) {
            this.mMallExposedFilterBar.b(cVar, this.mallFilterClickListener);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public void initView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = this.sourceType;
        if (i == 0) {
            i iVar = (i) layoutInflater.inflate(R.layout.pdd_res_0x7f0c0490, viewGroup, false);
            this.mFilterTabBar = iVar;
            iVar.setVisibility(8);
            viewGroup.addView((View) this.mFilterTabBar);
        } else if (i == 2) {
            MallExposedFilterBar mallExposedFilterBar = (MallExposedFilterBar) layoutInflater.inflate(R.layout.pdd_res_0x7f0c04b6, viewGroup, false);
            this.mMallExposedFilterBar = mallExposedFilterBar;
            mallExposedFilterBar.setVisibility(8);
            viewGroup.addView(this.mMallExposedFilterBar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public void invalidateCurSelectedTabBarUI(boolean z) {
        if (this.sourceType == 0) {
            this.mFilterTabBar.e(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public boolean isDirectClickFilter(int i) {
        return this.mFilterTabBar.d(i);
    }

    public void resetScrollState() {
        i iVar = this.mFilterTabBar;
        if (iVar instanceof SearchExposedFilterTabBarNew) {
            ((SearchExposedFilterTabBarNew) iVar).f();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public void setExposedViewVisible(boolean z) {
        if (this.sourceType == 0) {
            this.mFilterTabBar.setExposedViewVisible(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public void setLoadingData(boolean z) {
        if (this.sourceType == 0) {
            this.mFilterTabBar.setLoadingData(z);
        }
    }

    public void setOnCollapseExposedFilterListener(com.xunmeng.pinduoduo.app_search_common.filter.g gVar) {
        i iVar = this.mFilterTabBar;
        if (iVar instanceof SearchExposedFilterTabBarNew) {
            ((SearchExposedFilterTabBarNew) iVar).setOnCollapseExposedFilterListener(gVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public void setVisibility(int i) {
        int i2 = this.sourceType;
        if (i2 == 0) {
            this.mFilterTabBar.setVisibility(i);
        } else if (i2 == 2) {
            this.mMallExposedFilterBar.setVisibility(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.IExposedFilterTabBarController
    public void syncViewState() {
        this.mFilterTabBar.c();
    }

    public void setMallFilterClickListener(x xVar) {
        this.mallFilterClickListener = xVar;
    }

    public void setSourceType(int i) {
        this.sourceType = i;
    }
}
