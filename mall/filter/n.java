package com.xunmeng.pinduoduo.mall.filter;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n extends SimpleHolder<f> {
    private static int g = 3;
    private TextView c;
    private RecyclerView d;
    private RecyclerView e;
    private k f;
    private int h;
    private int i;
    private int j;
    private int k;
    private PDDFragment l;
    private View.OnClickListener m;

    private void n() {
        this.c = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091381);
        this.d = (RecyclerView) this.itemView.findViewById(R.id.pdd_res_0x7f09137f);
        Context context = this.itemView.getContext();
        this.h = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080106);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080108);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080107);
        int i = this.i;
        int displayWidth = ((ScreenUtil.getDisplayWidth(context) - (this.h * 2)) - (i * 3)) / 3;
        this.k = displayWidth;
        this.f = new k(context, i, displayWidth, this.m, true);
        this.d.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), g, 1, false));
        this.d.setAdapter(this.f);
        RecyclerView recyclerView = this.d;
        int i2 = this.h;
        recyclerView.setPadding(i2, 0, i2 - this.i, 0);
        this.d.addItemDecoration(new g(g, this.j, this.i, this.h, this.k));
    }

    public n(View view, View.OnClickListener onClickListener, RecyclerView recyclerView, PDDFragment pDDFragment) {
        super(view);
        this.m = onClickListener;
        this.e = recyclerView;
        this.l = pDDFragment;
        n();
    }

    public static n a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener, RecyclerView recyclerView, PDDFragment pDDFragment) {
        return new n(layoutInflater.inflate(R.layout.pdd_res_0x7f0c033b, viewGroup, false), onClickListener, recyclerView, pDDFragment);
    }

    public void b(f fVar, boolean z) {
        int i;
        super.bindData(fVar);
        TextView textView = this.c;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, fVar.getDisplayText());
        this.d.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), g, 1, false));
        this.d.requestLayout();
        this.f.m(fVar.l());
        if (this.l != null && this.e != null) {
            RecyclerView recyclerView = this.d;
            k kVar = this.f;
            ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(recyclerView, kVar, kVar);
            childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
            new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(childRecyclerViewTrackableManager), this.d, this.e, this.l);
        }
    }
}
