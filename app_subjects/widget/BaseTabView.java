package com.xunmeng.pinduoduo.app_subjects.widget;

import android.content.Context;
import android.os.Message;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BaseTabView extends RecyclerView implements ViewPager.OnPageChangeListener, c {
    protected a b;
    protected ViewPager c;
    protected LinearLayoutManager d;
    private boolean j;
    private int k;
    private int l;
    private PddHandler m;

    private void o(int i) {
        if (i == -1) {
            return;
        }
        d dVar = new d(getContext());
        dVar.u(i);
        this.d.startSmoothScroll(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(int i) {
        if (i < 0) {
            return;
        }
        int findFirstCompletelyVisibleItemPosition = this.d.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = this.d.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition != -1 && findLastCompletelyVisibleItemPosition != -1) {
            this.l = -1;
            if (i <= findFirstCompletelyVisibleItemPosition) {
                int i2 = i - 1;
                if (i2 < 0) {
                    i2 = 0;
                }
                o(i2);
                return;
            } else if (i >= findLastCompletelyVisibleItemPosition) {
                int itemCount = this.b.getItemCount();
                int i3 = i + 1;
                if (i3 >= itemCount) {
                    i3 = itemCount - 1;
                }
                o(i3);
                return;
            } else {
                return;
            }
        }
        this.l = i;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.widget.c
    public void a(int i, Object obj, int i2, Object obj2) {
        if (this.k > 0) {
            this.m.removeMessages(1000);
            this.j = true;
            this.m.sendEmptyMessageDelayed("BaseTabView#onTabClicked", 1000, this.k);
        }
        this.c.setCurrentItem(i);
    }

    public void e(c cVar) {
        this.b.w(cVar);
    }

    public void f(ViewPager viewPager) {
        this.c = viewPager;
        viewPager.addOnPageChangeListener(this);
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (!this.j) {
            this.b.x(i);
            n(i);
        }
    }

    public void setSelectedTab(int i) {
        if (i >= 0 && i < this.b.getItemCount()) {
            this.c.setCurrentItem(i);
            n(i);
        }
    }

    public BaseTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = false;
        this.k = 0;
        this.l = -1;
        this.m = ThreadPool.getInstance().newMainHandler(ThreadBiz.Subjects, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_subjects.widget.BaseTabView.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (message.what == 1000) {
                    BaseTabView.this.j = false;
                    BaseTabView baseTabView = BaseTabView.this;
                    baseTabView.onPageSelected(baseTabView.c.getCurrentItem());
                }
            }
        });
    }

    public BaseTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = false;
        this.k = 0;
        this.l = -1;
        this.m = ThreadPool.getInstance().newMainHandler(ThreadBiz.Subjects, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_subjects.widget.BaseTabView.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (message.what == 1000) {
                    BaseTabView.this.j = false;
                    BaseTabView baseTabView = BaseTabView.this;
                    baseTabView.onPageSelected(baseTabView.c.getCurrentItem());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m.removeMessages(1000);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.l >= 0) {
            post(new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.widget.BaseTabView.2
                @Override // java.lang.Runnable
                public void run() {
                    BaseTabView baseTabView = BaseTabView.this;
                    baseTabView.n(baseTabView.l);
                }
            });
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
        a aVar = (a) adapter;
        this.b = aVar;
        aVar.w(this);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        super.setLayoutManager(layoutManager);
        this.d = (LinearLayoutManager) layoutManager;
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    public void setDelayScrollTimeMills(int i) {
        this.k = i;
    }

    public int getDelayScrollTimeMills() {
        return this.k;
    }
}
