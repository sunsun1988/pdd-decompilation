package com.xunmeng.pinduoduo.favbase.holder;

import android.support.constraint.ConstraintLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.favbase.entity.MallInfo;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.goodsfav_base.widgets.TagContainerWithoutLine;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends SimpleHolder<com.xunmeng.pinduoduo.favbase.entity.j> {
    private FavListModel.a f;
    private com.xunmeng.pinduoduo.favbase.entity.j g;
    private TextView h;
    private TagContainerWithoutLine i;
    private TextView j;
    private TagContainerWithoutLine k;
    private View l;

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0139, viewGroup, false));
    }

    public void b(com.xunmeng.pinduoduo.favbase.entity.j jVar, FavListModel.a aVar, boolean z) {
        boolean z2;
        int u;
        this.f = aVar;
        this.g = jVar;
        m(this.h, z);
        m(this.j, z);
        boolean z3 = true;
        boolean z4 = !com.xunmeng.pinduoduo.favbase.n.a.j();
        List<MallInfo.MergePayTag> list = jVar.c;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            if (z4) {
                u2 = Math.min(u2, 3);
            }
            final ArrayList arrayList = new ArrayList(u2);
            for (int i = 0; i < u2; i++) {
                arrayList.add(((MallInfo.MergePayTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).desc());
            }
            if (z4) {
                com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.a.a(this.i, arrayList);
            } else {
                ThreadPool.getInstance().uiTaskWithView(this.i, ThreadBiz.Search, "ChatMallDiscountVH#bind", new Runnable(this, arrayList) { // from class: com.xunmeng.pinduoduo.favbase.holder.c

                    /* renamed from: a  reason: collision with root package name */
                    private final a f15120a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15120a.d(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15120a = this;
                        this.b = arrayList;
                    }
                });
            }
            this.h.setVisibility(0);
            this.i.setVisibility(0);
            z2 = true;
        } else {
            this.h.setVisibility(8);
            this.i.setVisibility(8);
            z2 = false;
        }
        List<MallInfo.MergePayTag> list2 = jVar.d;
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > 0) {
            if (z4) {
                u = Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(list2), 3);
            } else {
                u = com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
            }
            final ArrayList arrayList2 = new ArrayList(u);
            for (int i2 = 0; i2 < u; i2++) {
                arrayList2.add(((MallInfo.MergePayTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i2)).desc());
            }
            if (z4) {
                com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.a.c(this.k, arrayList2);
            } else {
                ThreadPool.getInstance().uiTaskWithView(this.k, ThreadBiz.Search, "ChatMallDiscountVH#bind", new Runnable(this, arrayList2) { // from class: com.xunmeng.pinduoduo.favbase.holder.d

                    /* renamed from: a  reason: collision with root package name */
                    private final a f15122a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15122a.c(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15122a = this;
                        this.b = arrayList2;
                    }
                });
            }
            this.j.setVisibility(0);
            this.k.setVisibility(0);
        } else {
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            z3 = false;
        }
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        if (!z3 && !z2) {
            layoutParams.height = 0;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 8);
        } else {
            layoutParams.height = -2;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 0);
        }
        this.l.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(List list) {
        TagContainerWithoutLine tagContainerWithoutLine = this.k;
        com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.a.d(tagContainerWithoutLine, list, tagContainerWithoutLine.getGap());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(List list) {
        TagContainerWithoutLine tagContainerWithoutLine = this.i;
        com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.a.b(tagContainerWithoutLine, list, tagContainerWithoutLine.getGap());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        com.xunmeng.pinduoduo.favbase.entity.j jVar;
        FavListModel.a aVar = this.f;
        if (aVar != null && (jVar = this.g) != null) {
            aVar.q(jVar.o());
        }
    }

    public a(View view) {
        super(view);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f090c93);
        this.i = (TagContainerWithoutLine) view.findViewById(R.id.pdd_res_0x7f09052f);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f090c94);
        this.k = (TagContainerWithoutLine) view.findViewById(R.id.pdd_res_0x7f09052d);
        this.l = view.findViewById(R.id.pdd_res_0x7f090cbe);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.b

            /* renamed from: a  reason: collision with root package name */
            private final a f15112a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15112a.e(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15112a = this;
            }
        });
    }

    private static void m(View view, boolean z) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        if (z) {
            layoutParams.leftMargin = ScreenUtil.dip2px(42.0f);
        } else {
            layoutParams.leftMargin = ScreenUtil.dip2px(14.0f);
        }
        view.setLayoutParams(layoutParams);
    }
}
