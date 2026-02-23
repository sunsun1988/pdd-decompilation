package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ax extends RecyclerView.Adapter<com.xunmeng.pinduoduo.mall.holder.b> {
    private final int i;
    private final int j;
    private Context k;
    private com.xunmeng.pinduoduo.mall.a.f l;
    private MallCombinationInfo.k m;
    private final List<MallCombinationInfo.j> n = new ArrayList();
    private int o;
    private int p;
    private static final int f = ScreenUtil.dip2px(72.0f);
    private static final int g = ScreenUtil.dip2px(64.0f);
    private static final int h = ScreenUtil.dip2px(4.0f);

    /* renamed from: a  reason: collision with root package name */
    public static final int f17385a = ScreenUtil.dip2px(2.0f);

    private int q() {
        this.o = 0;
        this.p = 0;
        int i = 0;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.n); i2++) {
            if (((MallCombinationInfo.j) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, i2)) != null) {
                i += g;
            }
            if (i2 != 0 && i2 != com.xunmeng.pinduoduo.aop_defensor.l.u(this.n) - 1) {
                i += h;
            }
            if (i > this.i) {
                break;
            }
            this.o++;
        }
        int i3 = this.i;
        int i4 = this.o;
        this.p = (i3 - ((i4 - 1) * h)) / i4;
        return i4;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public com.xunmeng.pinduoduo.mall.holder.b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new com.xunmeng.pinduoduo.mall.holder.b(this.k, LayoutInflater.from(this.k).inflate(R.layout.pdd_res_0x7f0c030c, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public void onBindViewHolder(com.xunmeng.pinduoduo.mall.holder.b bVar, int i) {
        bVar.b(i, (MallCombinationInfo.j) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, i), this.m.a(), this.m.d(), this.o, this.p);
    }

    public RecyclerView.ItemDecoration e() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.ax.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                rect.set(ax.f17385a, 0, ax.f17385a, 0);
            }
        };
    }

    public ax(Context context, com.xunmeng.pinduoduo.mall.a.f fVar) {
        this.k = context;
        this.l = fVar;
        this.i = ScreenUtil.getDisplayWidth(context) - ScreenUtil.dip2px(24.0f);
        double displayWidth = ScreenUtil.getDisplayWidth(this.k);
        Double.isNaN(displayWidth);
        this.j = (int) (displayWidth * 0.7d);
    }

    public void b(MallCombinationInfo.k kVar) {
        List<MallCombinationInfo.j> c = kVar.c();
        if (c != null && !c.isEmpty()) {
            this.m = kVar;
            this.n.clear();
            this.n.addAll(c);
            q();
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.o;
    }
}
