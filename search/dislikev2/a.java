package com.xunmeng.pinduoduo.search.dislikev2;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.android_ui.c.a.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.DislikeEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.android_ui.c.a.a {
    private boolean j;
    private boolean k;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.dislikev2.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0823a extends a.b {
        private final TextView d;

        @Override // com.xunmeng.android_ui.c.a.a.b
        public void b(DislikeEntity dislikeEntity, int i) {
            TextView textView;
            if (dislikeEntity != null && (textView = this.d) != null) {
                l.O(textView, dislikeEntity.getTips());
            }
        }

        public void c(boolean z, boolean z2) {
            float f;
            float f2;
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (z2) {
                f = 32.0f;
            } else {
                f = 35.0f;
            }
            layoutParams.height = ScreenUtil.dip2px(f);
            this.itemView.setLayoutParams(layoutParams);
            TextView textView = this.d;
            if (textView != null) {
                if (z2) {
                    f2 = 14.0f;
                } else {
                    f2 = 15.0f;
                }
                textView.setTextSize(1, f2);
            }
        }

        public C0823a(View view) {
            super(view);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1728053248);
            gradientDrawable.setStroke(ScreenUtil.dip2px(0.5f), 1090519039);
            gradientDrawable.setCornerRadius(ScreenUtil.dip2px(4.0f));
            view.setBackgroundDrawable(gradientDrawable);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091827);
            this.d = textView;
            if (textView != null) {
                textView.setTextColor(-419430401);
                textView.setPadding(0, 0, 0, 0);
                textView.setBackgroundDrawable(null);
            }
        }

        @Override // com.xunmeng.android_ui.c.a.a.b
        protected void a() {
        }
    }

    @Override // com.xunmeng.android_ui.c.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: f */
    public a.b onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new g(this.b.inflate(R.layout.pdd_res_0x7f0c0474, viewGroup, false));
        }
        return new C0823a(this.b.inflate(R.layout.pdd_res_0x7f0c0067, viewGroup, false));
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
        if (getItemViewType(i) == 0) {
            ((C0823a) bVar).c(this.j, this.k);
        } else {
            ((g) bVar).c(this.j, this.k);
        }
        super.onBindViewHolder(bVar, i);
    }

    public a(Context context, RecyclerView recyclerView, a.InterfaceC0156a interfaceC0156a) {
        super(context, recyclerView, interfaceC0156a);
    }

    public void h(boolean z) {
        this.j = z;
    }

    public void i(boolean z) {
        this.k = z;
    }
}
