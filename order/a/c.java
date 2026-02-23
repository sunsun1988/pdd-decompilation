package com.xunmeng.pinduoduo.order.a;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.order.OrderCategoryFragment;
import com.xunmeng.pinduoduo.order.OrderFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends com.xunmeng.pinduoduo.fragment.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18672a;
    private final int c;

    public OrderFragment b(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18672a, false, 10170);
        if (c.f1422a) {
            return (OrderFragment) c.b;
        }
        PDDTabChildFragment k = k(i);
        if (k instanceof OrderFragment) {
            return (OrderFragment) k;
        }
        return null;
    }

    @Override // android.support.v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18672a, false, 10169);
        if (c.f1422a) {
            return (Fragment) c.b;
        }
        OrderCategoryFragment orderCategoryFragment = new OrderCategoryFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("order_type", com.xunmeng.pinduoduo.order.utils.a.ae(i));
        bundle.putInt("select_type", this.c);
        orderCategoryFragment.setArguments(bundle);
        return orderCategoryFragment;
    }

    public c(FragmentManager fragmentManager, ViewPager viewPager, int i) {
        super(fragmentManager, viewPager);
        this.c = i;
    }

    @Override // com.xunmeng.pinduoduo.fragment.a, android.support.v4.view.PagerAdapter
    public int getCount() {
        return 6;
    }
}
