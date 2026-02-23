package com.xunmeng.pinduoduo.search.e;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.c.a.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.DislikeEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.android_ui.c.a.a {
    private boolean i;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0824a extends a.b {
        private TextView d;
        private int e;
        private final View f;

        @Override // com.xunmeng.android_ui.c.a.a.b
        public void b(DislikeEntity dislikeEntity, int i) {
            TextView textView;
            if (dislikeEntity == null || (textView = this.d) == null) {
                return;
            }
            l.O(textView, dislikeEntity.getTips());
            if (i != 0) {
                this.itemView.getLayoutParams().width = i;
                if (this.e == 0) {
                    this.d.getLayoutParams().width = i;
                }
            }
        }

        public void c(boolean z) {
            View view = this.f;
            if (view != null && (view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                if (z) {
                    layoutParams.height = com.xunmeng.pinduoduo.search.d.b.A;
                } else {
                    layoutParams.height = com.xunmeng.pinduoduo.search.d.b.E;
                }
            }
        }

        public C0824a(View view, int i) {
            super(view);
            TextView textView;
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091827);
            this.f = view.findViewById(R.id.pdd_res_0x7f0905cc);
            if (i == 1 && (textView = this.d) != null) {
                textView.setTextColor(-1);
                this.d.setPadding(0, 0, com.xunmeng.pinduoduo.search.d.b.d, 0);
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTextSize(1, 15.0f);
            }
            this.e = i;
        }
    }

    @Override // com.xunmeng.android_ui.c.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: f */
    public a.b onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate;
        if (i == 1) {
            inflate = this.b.inflate(R.layout.pdd_res_0x7f0c0065, viewGroup, false);
        } else {
            inflate = this.b.inflate(R.layout.pdd_res_0x7f0c0067, viewGroup, false);
        }
        return new C0824a(inflate, i);
    }

    @Override // com.xunmeng.android_ui.c.a.a, android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        DislikeEntity dislikeEntity = (DislikeEntity) l.y(this.f2105a, i);
        if (dislikeEntity != null && dislikeEntity.getType() == -1000) {
            return 1;
        }
        return 0;
    }

    @Override // com.xunmeng.android_ui.c.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: g */
    public void onBindViewHolder(a.b bVar, int i) {
        super.onBindViewHolder(bVar, i);
        if (bVar instanceof C0824a) {
            ((C0824a) bVar).c(this.i);
        }
    }

    public a(Context context, RecyclerView recyclerView, a.InterfaceC0156a interfaceC0156a) {
        super(context, recyclerView, interfaceC0156a);
    }

    public void h(boolean z) {
        this.i = z;
    }
}
