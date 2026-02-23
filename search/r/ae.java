package com.xunmeng.pinduoduo.search.r;

import android.graphics.Rect;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.search.r.ab;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ae extends ab.a {
    private Runnable h;
    private an i;

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public void b(final BaseFragment baseFragment, final MainSearchViewModel mainSearchViewModel, com.xunmeng.pinduoduo.search.h.b bVar) {
        if (!this.f20367a && mainSearchViewModel != null && bVar != null) {
            final String value = mainSearchViewModel.u().getValue();
            final TagCloudLayout j = bVar.j();
            if (j != null && j.getVisibility() == 0 && com.xunmeng.pinduoduo.aop_defensor.l.R("goods", value)) {
                if (this.i != null) {
                    ThreadPool.getInstance().removeCallbacksWithView(j, this.i);
                }
                this.h = new Runnable() { // from class: com.xunmeng.pinduoduo.search.r.ae.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f20368a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!com.android.efix.d.c(new Object[0], this, f20368a, false, 11691).f1422a && !ae.this.f20367a && j.getGlobalVisibleRect(new Rect())) {
                            ae.this.f20367a = true;
                            af.f(baseFragment).impr().pageElSn(3255864).append("is_hidden", 1 ^ com.xunmeng.pinduoduo.search.d.a.a().b()).track();
                            c.q(baseFragment, j.getLayoutChildCount(), (com.xunmeng.pinduoduo.search.i.a) j.getAdapter(), value, mainSearchViewModel);
                        }
                    }
                };
                this.i = ThreadPool.getInstance().postDelayTaskWithView(j, ThreadBiz.Search, "SearchInputHotItemTracker#track", this.h, 500L);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public boolean f() {
        this.f20367a = false;
        return true;
    }

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public boolean c() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public boolean d() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.search.r.ab.a
    public boolean e() {
        return true;
    }
}
