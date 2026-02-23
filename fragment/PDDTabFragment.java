package com.xunmeng.pinduoduo.fragment;

import android.support.v4.view.ViewPager;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.TextTabBar;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class PDDTabFragment<T> extends PDDFragment implements ViewPager.OnPageChangeListener, TextTabBar.b {
    protected ViewPager ad;
    protected a ae;

    public void h(int i, TextView textView) {
        ViewPager viewPager = this.ad;
        if (viewPager != null) {
            viewPager.setCurrentItem(i);
        }
    }

    public void onPageSelected(int i) {
        a aVar = this.ae;
        if (aVar != null) {
            aVar.y(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void visibilityChangeOnHiddenChange(final boolean z) {
        onBecomeVisible(!z, VisibleType.onHiddenChange);
        a aVar = this.ae;
        if (aVar == null) {
            return;
        }
        PDDTabChildFragment A = aVar.A();
        if (A != null) {
            A.aq(z);
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.PddUI).postDelayed("PddTabFragment#visibilityChangeOnHiddenChange", new Runnable() { // from class: com.xunmeng.pinduoduo.fragment.PDDTabFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    PDDTabChildFragment A2 = PDDTabFragment.this.ae.A();
                    if (A2 != null) {
                        A2.aq(z);
                    }
                }
            }, 50L);
        }
    }

    public void j(int i) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    public void i(int i, TextView textView) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }
}
