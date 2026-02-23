package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class dc extends RecyclerView.ViewHolder {
    private TextView c;
    private View d;
    private com.xunmeng.pinduoduo.mall.a.o e;

    private void g(boolean z) {
        int i;
        int i2;
        View view = this.itemView;
        if (z) {
            i = -1;
        } else {
            i = 16316664;
        }
        view.setBackgroundColor(i);
        View view2 = this.d;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view2, i2);
        this.c.setSelected(z);
    }

    public void a(final int i, final boolean z, GoodsCategoryEntity goodsCategoryEntity) {
        if (goodsCategoryEntity != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, goodsCategoryEntity.getName());
        }
        g(z);
        this.itemView.setOnClickListener(new View.OnClickListener(this, z, i) { // from class: com.xunmeng.pinduoduo.mall.holder.dd

            /* renamed from: a  reason: collision with root package name */
            private final dc f17730a;
            private final boolean b;
            private final int c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17730a.b(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17730a = this;
                this.b = z;
                this.c = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(boolean z, int i, View view) {
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073UK", "0");
            return;
        }
        com.xunmeng.pinduoduo.mall.a.o oVar = this.e;
        if (oVar != null) {
            oVar.a(i);
        }
    }

    public dc(View view, com.xunmeng.pinduoduo.mall.a.o oVar) {
        super(view);
        this.e = oVar;
        f(view);
    }

    private void f(View view) {
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f09066f);
        this.d = view.findViewById(R.id.pdd_res_0x7f09066e);
    }
}
