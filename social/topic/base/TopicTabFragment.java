package com.xunmeng.pinduoduo.social.topic.base;

import android.support.v4.view.ViewPager;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.TextTabBar;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class TopicTabFragment extends PDDFragment implements ViewPager.OnPageChangeListener, TextTabBar.b {
    protected ViewPager x;
    protected com.xunmeng.pinduoduo.social.topic.a.l y;

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void h(int i, TextView textView) {
        ViewPager viewPager = this.x;
        if (viewPager != null) {
            viewPager.setCurrentItem(i);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        com.xunmeng.pinduoduo.social.topic.a.l lVar = this.y;
        if (lVar != null) {
            lVar.e(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void visibilityChangeOnHiddenChange(final boolean z) {
        onBecomeVisible(!z, VisibleType.onHiddenChange);
        com.xunmeng.pinduoduo.social.topic.a.l lVar = this.y;
        if (lVar != null) {
            com.xunmeng.pinduoduo.social.topic.interfaces.b g = lVar.g();
            if (g != null) {
                g.g(z);
            } else {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "TopicTabFragment#visibilityChangeOnHiddenChange", new Runnable() { // from class: com.xunmeng.pinduoduo.social.topic.base.TopicTabFragment.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.social.topic.interfaces.b g2;
                        if (TopicTabFragment.this.y != null && (g2 = TopicTabFragment.this.y.g()) != null) {
                            g2.g(z);
                        }
                    }
                }, 50L);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void i(int i, TextView textView) {
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void j(int i) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }
}
