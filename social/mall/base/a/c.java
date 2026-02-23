package com.xunmeng.pinduoduo.social.mall.base.a;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class c extends a implements com.xunmeng.pinduoduo.social.mall.a.e.b, ITrack {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f22299a = com.xunmeng.pinduoduo.social.mall.c.a.i();
    protected final com.xunmeng.pinduoduo.social.mall.a.a.a.a s;
    protected final List<com.xunmeng.pinduoduo.social.mall.a.h.a> t;
    protected final List<com.xunmeng.pinduoduo.social.mall.a.h.a> u;
    protected final Map<com.xunmeng.pinduoduo.social.mall.a.h.a, com.xunmeng.pinduoduo.social.mall.a.f.a<?>> v;

    protected abstract void b();

    protected abstract PDDFragment m();

    public void A() {
        this.t.clear();
        this.v.clear();
        this.u.clear();
    }

    public void B() {
        if (f22299a) {
            if (this.g != null && this.g.isComputingLayout()) {
                c();
                return;
            } else {
                notifyDataSetChanged();
                return;
            }
        }
        notifyDataSetChanged();
    }

    public void C(int i, int i2) {
        if (f22299a) {
            if (this.g != null && this.g.isComputingLayout()) {
                d(i, i2);
                return;
            } else {
                notifyItemRangeChanged(i, i2);
                return;
            }
        }
        notifyItemRangeChanged(i, i2);
    }

    public void D(SectionEvent sectionEvent) {
        com.xunmeng.pinduoduo.social.mall.a.f.a aVar;
        Iterator V = l.V(this.t);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.mall.a.h.a aVar2 = (com.xunmeng.pinduoduo.social.mall.a.h.a) V.next();
            if (aVar2 != null && (aVar = (com.xunmeng.pinduoduo.social.mall.a.f.a) l.h(this.v, aVar2)) != null) {
                aVar.c(sectionEvent);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.xunmeng.pinduoduo.social.mall.base.a.a.a, android.support.v7.widget.RecyclerView$ViewHolder] */
    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?> c = this.s.c(i);
        if (c != null) {
            return c.a(viewGroup, this.g);
        }
        return onCreateEmptyHolder(viewGroup);
    }

    protected com.xunmeng.pinduoduo.social.mall.base.a.b.a w(int i) {
        com.xunmeng.pinduoduo.social.mall.a.h.a aVar;
        int w = this.h.w(i);
        if (w < 0 || w >= l.u(this.t) || (aVar = (com.xunmeng.pinduoduo.social.mall.a.h.a) l.y(this.t, w)) == null) {
            return null;
        }
        int y = this.h.y(i);
        List<com.xunmeng.pinduoduo.social.mall.base.a.b.a> e = aVar.e();
        if (y >= 0 && y < l.u(e)) {
            return (com.xunmeng.pinduoduo.social.mall.base.a.b.a) l.y(e, y);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int x(int i) {
        com.xunmeng.pinduoduo.social.mall.a.h.a aVar;
        int w = this.h.w(i);
        if (w < 0 || w >= l.u(this.t) || (aVar = (com.xunmeng.pinduoduo.social.mall.a.h.a) l.y(this.t, w)) == null) {
            return 9997;
        }
        int y = this.h.y(i);
        List<com.xunmeng.pinduoduo.social.mall.base.a.b.a> e = aVar.e();
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(e) && y >= 0 && y < l.u(e)) {
            return ((com.xunmeng.pinduoduo.social.mall.base.a.b.a) l.y(e, y)).c();
        }
        return 9997;
    }

    public c(com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
        super(cVar);
        this.s = new com.xunmeng.pinduoduo.social.mall.a.a.a.a();
        this.t = new ArrayList(0);
        this.u = new ArrayList(0);
        this.v = new HashMap();
        b();
    }

    private void c() {
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "BaseSectionModelAdapter#postNotifyDataChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.mall.base.a.d

            /* renamed from: a  reason: collision with root package name */
            private final c f22300a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22300a.F();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22300a = this;
            }
        });
    }

    private void d(final int i, final int i2) {
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "BaseSectionModelAdapter#postNotifyDataItemRangeChanged", new Runnable(this, i, i2) { // from class: com.xunmeng.pinduoduo.social.mall.base.a.e

            /* renamed from: a  reason: collision with root package name */
            private final c f22301a;
            private final int b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                this.f22301a.E(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22301a = this;
                this.b = i;
                this.c = i2;
            }
        });
    }

    private boolean e() {
        PDDFragment m = m();
        if (m != null && m.isAdded() && !com.xunmeng.pinduoduo.util.a.d(m.getActivity())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(int i, int i2) {
        if (e()) {
            notifyItemRangeChanged(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F() {
        if (e()) {
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?> c = this.s.c(itemViewType);
        if (c != null && (viewHolder instanceof com.xunmeng.pinduoduo.social.mall.base.a.a.a)) {
            c.b((com.xunmeng.pinduoduo.social.mall.base.a.a.a) viewHolder, w(i));
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000752T\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", c, viewHolder, Integer.valueOf(itemViewType));
        }
    }

    public com.xunmeng.pinduoduo.social.mall.a.h.a z(int i) {
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < l.u(this.t)) {
            return (com.xunmeng.pinduoduo.social.mall.a.h.a) l.y(this.t, dataPosition);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public List<com.xunmeng.pinduoduo.social.mall.a.h.a> y() {
        return this.t;
    }
}
