package com.xunmeng.pinduoduo.comment.j;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.comment.a.w;
import com.xunmeng.pinduoduo.comment.manager.q;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n implements q.a {
    private Context h;
    private FrameLayout i;
    private final LoadingViewHolder j = new LoadingViewHolder();
    private TextView k;
    private w l;
    private a m;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(com.xunmeng.pinduoduo.comment.model.i iVar);
    }

    private void n() {
        TextView textView = this.k;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public void a(Context context, View view, a aVar) {
        this.h = context;
        this.i = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0915b6);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f0915b7);
        this.i.setBackgroundColor(-14474461);
        this.m = aVar;
        w wVar = new w(context, new w.a(this) { // from class: com.xunmeng.pinduoduo.comment.j.o
            private final n b;

            @Override // com.xunmeng.pinduoduo.comment.a.w.a
            public void a(com.xunmeng.pinduoduo.comment.model.i iVar) {
                this.b.g(iVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.l = wVar;
        ((GridView) view.findViewById(R.id.pdd_res_0x7f0915b5)).setAdapter((ListAdapter) wVar);
    }

    public void b() {
        this.j.showLoading(this.i);
        new com.xunmeng.pinduoduo.comment.manager.q().a(this);
    }

    public void c(int i) {
        this.i.setVisibility(i);
    }

    public boolean d() {
        return this.l.d();
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.q.a
    public void e(List<com.xunmeng.pinduoduo.comment.model.i> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.j.hideLoading();
            this.l.c(list);
            return;
        }
        f();
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.q.a
    public void f() {
        this.j.hideLoading();
        n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(com.xunmeng.pinduoduo.comment.model.i iVar) {
        a aVar = this.m;
        if (aVar != null) {
            aVar.a(iVar);
        }
    }
}
