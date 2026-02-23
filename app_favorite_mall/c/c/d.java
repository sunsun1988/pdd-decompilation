package com.xunmeng.pinduoduo.app_favorite_mall.c.c;

import android.support.constraint.ConstraintLayout;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.android_ui.tablayout.g;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChildRecyclerView;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.u;
import com.xunmeng.pinduoduo.app_favorite_mall.b.c;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.TabsInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.f.o;
import com.xunmeng.pinduoduo.app_favorite_mall.f.p;
import com.xunmeng.pinduoduo.app_favorite_mall.k;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public TabLayout f7356a;
    public ViewPager b;
    public com.xunmeng.pinduoduo.app_favorite_mall.tabs.a c;
    public u d;
    public View e;
    public WeakReference<PDDFragment> f;
    public List<TabsInfo> g;
    private ConstraintLayout j;
    private PDDFragment k;

    private void l(ProductListView productListView, List<TabsInfo> list, List<FavoriteMallInfo> list2, com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar, c.a aVar2) {
        if (!this.d.X() && this.f7356a != null && this.b != null) {
            this.d.Y(true);
            this.f7356a.setVisibility(0);
            this.g = list;
            if (l.u(list) > 4) {
                this.f7356a.setTabMode(0);
                this.f7356a.setTabGravity(1);
            } else {
                this.f7356a.setTabGravity(0);
                this.f7356a.setTabMode(1);
            }
            this.b.setVisibility(0);
            com.xunmeng.pinduoduo.app_favorite_mall.tabs.a aVar3 = new com.xunmeng.pinduoduo.app_favorite_mall.tabs.a(this.k.getFragmentManager(), this.b);
            this.c = aVar3;
            this.b.setAdapter(aVar3);
            for (int i = 0; i < l.u(list); i++) {
                TabsInfo tabsInfo = (TabsInfo) l.y(list, i);
                tabsInfo.setIdx(i);
                TabLayout.d newTab = this.f7356a.newTab();
                newTab.o(tabsInfo.getTitle());
                if (tabsInfo.isSelected()) {
                    newTab.p();
                }
                this.f7356a.addTab(newTab, i, tabsInfo.isSelected());
                newTab.d(tabsInfo);
            }
            this.c.b(productListView, this.d, list, aVar, list2, aVar2);
            Iterator V = l.V(list);
            while (V.hasNext()) {
                TabsInfo tabsInfo2 = (TabsInfo) V.next();
                o.b(this.itemView.getContext()).pageElSn(6754455).appendSafely("tab_idx", (Object) Integer.valueOf(tabsInfo2.getIdx())).appendSafely("tab_type", (Object) Integer.valueOf(tabsInfo2.getType())).impr().track();
            }
        }
    }

    public void i(PDDFragment pDDFragment, WeakReference<PDDFragment> weakReference, u uVar, ProductListView productListView, List<TabsInfo> list, com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar, List<FavoriteMallInfo> list2, c.a aVar2) {
        this.f = weakReference;
        this.k = pDDFragment;
        this.d = uVar;
        l(productListView, list, list2, aVar, aVar2);
    }

    public d(final View view) {
        super(view);
        this.g = new ArrayList();
        this.f7356a = (TabLayout) a.a(view, R.id.pdd_res_0x7f090648);
        this.b = (ViewPager) a.a(view, R.id.pdd_res_0x7f090646);
        this.j = (ConstraintLayout) a.a(view, R.id.pdd_res_0x7f091e35);
        this.e = a.a(view, R.id.pdd_res_0x7f09160c);
        ViewPager viewPager = this.b;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(1);
        }
        TabLayout tabLayout = this.f7356a;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(this.b);
            this.f7356a.setIndicatorWidthWrapContent(true);
            this.f7356a.addOnTabSelectedListener(new TabLayout.b() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.c.d.1
                @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
                public void onTabSelected(TabLayout.d dVar, boolean z, boolean z2) {
                    ViewGroup viewGroup;
                    if (dVar.j() >= 0 && d.this.f7356a != null && d.this.b != null) {
                        PLog.logI("TabsViewHolder", "onTabSelected=" + dVar.j(), "0");
                        ViewGroup viewGroup2 = (ViewGroup) d.this.f7356a.getChildAt(0);
                        if (viewGroup2 != null && (viewGroup = (ViewGroup) viewGroup2.getChildAt(dVar.j())) != null) {
                            View childAt = viewGroup.getChildAt(1);
                            if (childAt instanceof TextView) {
                                ((TextView) childAt).getPaint().setFakeBoldText(true);
                            }
                        }
                        if (!p.u() && !z2) {
                            return;
                        }
                        d.this.b.setCurrentItem(dVar.j());
                        PDDTabChildFragment c = d.this.c.c(dVar.j());
                        PLog.logI("TabsViewHolder", "create new fragment " + c, "0");
                        if (c != null) {
                            c.E_();
                        }
                        if (dVar.j() == 3) {
                            l.T(d.this.e, 8);
                        } else {
                            l.T(d.this.e, 0);
                        }
                        ((TabsInfo) l.y(d.this.g, dVar.j())).setSelected(true);
                        d.this.d.setCurrentChildRecyclerView((ChildRecyclerView) d.this.c.d(dVar.j()));
                        d.this.d.O(c);
                        if (d.this.f != null) {
                            PDDFragment pDDFragment = d.this.f.get();
                            if (pDDFragment instanceof k) {
                                ((k) pDDFragment).L(dVar.j());
                            }
                        }
                        o.b(view.getContext()).click().pageElSn(6754455).append("tab_idx", dVar.j()).append("tab_type", ((TabsInfo) l.y(d.this.g, dVar.j())).getType()).track();
                    }
                }

                @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
                public void onTabUnselected(TabLayout.d dVar) {
                    b R;
                    ViewGroup viewGroup;
                    if (dVar.j() >= 0 && d.this.f7356a != null && d.this.b != null) {
                        PLog.logI("TabsViewHolder", "onTabSelected=" + dVar.j(), "0");
                        ViewGroup viewGroup2 = (ViewGroup) d.this.f7356a.getChildAt(0);
                        if (viewGroup2 != null && (viewGroup = (ViewGroup) viewGroup2.getChildAt(dVar.j())) != null) {
                            View childAt = viewGroup.getChildAt(1);
                            if (childAt instanceof TextView) {
                                ((TextView) childAt).getPaint().setFakeBoldText(false);
                            }
                        }
                        ((TabsInfo) l.y(d.this.g, dVar.j())).setSelected(false);
                        PDDTabChildFragment c = d.this.c.c(dVar.j());
                        ProductListView d = d.this.c.d(dVar.j());
                        if (d != null) {
                            RecyclerView.Adapter adapter = d.getAdapter();
                            if ((adapter instanceof u) && (R = ((u) adapter).R()) != null) {
                                R.a();
                            }
                        }
                        PLog.logI("TabsViewHolder", "leave fragment " + c, "0");
                        if (c != null) {
                            c.y_();
                        }
                    }
                }

                @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
                public void onTabReselected(TabLayout.d dVar) {
                }

                @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
                public void onTabSelected(TabLayout.d dVar) {
                    g.a(this, dVar);
                }
            });
        }
    }

    public static d h(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment, WeakReference<PDDFragment> weakReference, u uVar) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0242, viewGroup, false));
    }
}
