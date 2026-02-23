package com.xunmeng.pinduoduo.favbase.holder;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.android_ui.swipe.SwipeMenuLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.favbase.SwipeMenuLayoutViewModel;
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
public class ae extends SimpleHolder<com.xunmeng.pinduoduo.favbase.entity.j> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15088a;
    private final TagContainerWithoutLine f;
    private View g;
    private View h;
    private FavListModel.a i;
    private com.xunmeng.pinduoduo.favbase.entity.j j;
    private final float k;

    public static ae b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, null, f15088a, true, 6544);
        if (c.f1422a) {
            return (ae) c.b;
        }
        return new ae(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0250, viewGroup, false));
    }

    private void l() {
        if (com.android.efix.d.c(new Object[0], this, f15088a, false, 6546).f1422a) {
            return;
        }
        findById(R.id.pdd_res_0x7f091dd4).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.af

            /* renamed from: a  reason: collision with root package name */
            private final ae f15089a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15089a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15089a = this;
            }
        });
    }

    public void c(com.xunmeng.pinduoduo.favbase.entity.j jVar, FavListModel.a aVar) {
        boolean z;
        int i = 0;
        int i2 = 1;
        if (com.android.efix.d.c(new Object[]{jVar, aVar}, this, f15088a, false, 6547).f1422a) {
            return;
        }
        this.i = aVar;
        this.j = jVar;
        List<MallInfo.MergePayTag> list = jVar.c;
        List<MallInfo.MergePayTag> list2 = jVar.d;
        final List arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            arrayList.addAll(list);
        }
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > 0) {
            arrayList.addAll(list2);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
            final boolean z2 = !com.xunmeng.pinduoduo.favbase.n.a.j();
            final int u = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList);
            if (com.xunmeng.pinduoduo.favbase.n.a.r() && this.k > 0.0f) {
                TagContainerWithoutLine tagContainerWithoutLine = this.f;
                if (z2 && u > 3) {
                    arrayList = arrayList.subList(0, 3);
                }
                com.xunmeng.pinduoduo.favbase.n.n.f(tagContainerWithoutLine, arrayList, this.f.getGap(), this.k);
            } else {
                ThreadPool.getInstance().postTaskWithView(this.f, ThreadBiz.HX, "MallHeadCouponHolder#bind", new Runnable(this, z2, u, arrayList) { // from class: com.xunmeng.pinduoduo.favbase.holder.ag

                    /* renamed from: a  reason: collision with root package name */
                    private final ae f15090a;
                    private final boolean b;
                    private final int c;
                    private final List d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15090a.d(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15090a = this;
                        this.b = z2;
                        this.c = u;
                        this.d = arrayList;
                    }
                });
            }
            this.f.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
            z = true;
        } else {
            this.f.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 8);
            z = false;
        }
        if (!z) {
            i2 = 3;
        }
        if (!z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
            i = i2;
        }
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(500817).append("discountstype", i).impr().track();
        if (aVar.d()) {
            this.f.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(boolean z, int i, List list) {
        TagContainerWithoutLine tagContainerWithoutLine = this.f;
        if (z && i > 3) {
            list = list.subList(0, 3);
        }
        com.xunmeng.pinduoduo.favbase.n.n.e(tagContainerWithoutLine, list, this.f.getGap());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        SwipeMenuLayout a2;
        if (this.i != null && this.j != null) {
            Context context = view.getContext();
            if ((context instanceof FragmentActivity) && (a2 = ((SwipeMenuLayoutViewModel) ViewModelProviders.of((FragmentActivity) context).get(SwipeMenuLayoutViewModel.class)).a()) != null) {
                a2.b();
            } else {
                this.i.q(this.j.o());
            }
        }
    }

    private ae(View view) {
        super(view);
        this.f = (TagContainerWithoutLine) findById(R.id.pdd_res_0x7f09052e);
        this.g = findById(R.id.pdd_res_0x7f091cae);
        this.h = findById(R.id.pdd_res_0x7f091379);
        this.k = ScreenUtil.getDisplayWidth(view.getContext()) - com.xunmeng.pinduoduo.favbase.f.a.I;
        l();
    }
}
