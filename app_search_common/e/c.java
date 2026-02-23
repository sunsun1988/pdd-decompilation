package com.xunmeng.pinduoduo.app_search_common.e;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.xunmeng.pinduoduo.app_search_common.e.a;
import com.xunmeng.pinduoduo.app_search_common.e.b;
import com.xunmeng.pinduoduo.app_search_common.g.f;
import com.xunmeng.pinduoduo.app_search_common.g.k;
import com.xunmeng.pinduoduo.app_search_common.g.m;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class c<Adapter extends a, Presenter extends b> {

    /* renamed from: a  reason: collision with root package name */
    protected View f7780a;
    protected EditText b;
    protected RecyclerView c;
    protected ScrollingWrapperVerticalView d;
    protected Context e;
    protected f f;
    public boolean g = true;
    protected PddHandler h;
    protected Runnable i;
    protected String j;

    public abstract Adapter n();

    public abstract Presenter o();

    protected void p(String str) {
        s(str, false);
    }

    protected void k() {
        ScrollingWrapperVerticalView scrollingWrapperVerticalView = (ScrollingWrapperVerticalView) this.f7780a.findViewById(R.id.pdd_res_0x7f0915d0);
        this.d = scrollingWrapperVerticalView;
        if (scrollingWrapperVerticalView != null) {
            scrollingWrapperVerticalView.setOnScrollChangeListener(this.f);
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(this.f);
        }
    }

    protected void l() {
        this.b.addTextChangedListener(new k() { // from class: com.xunmeng.pinduoduo.app_search_common.e.c.1
            @Override // com.xunmeng.pinduoduo.app_search_common.g.k
            public void b(CharSequence charSequence, int i, int i2, int i3) {
                c.this.p(charSequence.toString());
            }
        });
    }

    protected void m() {
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setAdapter(n());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.e);
        linearLayoutManager.setOrientation(1);
        this.c.setLayoutManager(linearLayoutManager);
        this.c.setFocusable(false);
        com.xunmeng.pinduoduo.app_search_common.widgets.a aVar = new com.xunmeng.pinduoduo.app_search_common.widgets.a();
        aVar.g(com.xunmeng.pinduoduo.app_search_common.b.a.q);
        aVar.f(w());
        this.c.addItemDecoration(aVar);
    }

    public void r() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public void s(String str, boolean z) {
        if (!this.g) {
            return;
        }
        final String d = m.d(str);
        String str2 = this.j;
        this.j = d;
        Runnable runnable = this.i;
        if (runnable != null) {
            this.h.removeCallbacks(runnable);
            this.i = null;
        }
        if (TextUtils.isEmpty(d)) {
            u();
            return;
        }
        this.i = new Runnable(this, d) { // from class: com.xunmeng.pinduoduo.app_search_common.e.d

            /* renamed from: a  reason: collision with root package name */
            private final c f7782a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7782a.x(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7782a = this;
                this.b = d;
            }
        };
        if (!z && !TextUtils.isEmpty(str2)) {
            if (!TextUtils.equals(d, str2)) {
                this.h.postDelayed("CommonSuggestionViewHolder#onRequestSuggestion", this.i, 200L);
                return;
            }
            return;
        }
        this.i.run();
        this.i = null;
    }

    public void v() {
        Runnable runnable = this.i;
        if (runnable != null) {
            this.h.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(String str) {
        if (TextUtils.equals(str, this.j)) {
            t(str);
        }
    }

    public c(View view, EditText editText) {
        this.f7780a = view;
        this.b = editText;
        this.e = view.getContext();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132e);
        this.c = recyclerView;
        this.f = new f(recyclerView);
        this.h = ThreadPool.getInstance().getMainHandler(ThreadBiz.Search);
        l();
        m();
        k();
    }

    public void q() {
        o().i();
    }

    public void t(String str) {
        o().e(str);
    }

    public void u() {
        n().j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int w() {
        return -1184275;
    }
}
