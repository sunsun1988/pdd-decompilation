package com.xunmeng.pinduoduo.goods.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.MemberInfo;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends com.xunmeng.pinduoduo.aop_defensor.o implements com.xunmeng.pinduoduo.goods.holder.m {

    /* renamed from: a  reason: collision with root package name */
    public View f16281a;
    public boolean b;
    private PDDRecyclerView f;
    private TextView g;
    private com.xunmeng.pinduoduo.goods.b.a h;
    private View i;
    private View j;
    private List<CombineGroup> k;
    private com.xunmeng.pinduoduo.goods.model.ad l;
    private com.xunmeng.pinduoduo.goods.model.m m;
    private ProductDetailFragment n;
    private View o;

    public void c(ProductDetailFragment productDetailFragment, com.xunmeng.pinduoduo.goods.model.m mVar) {
        boolean z;
        CombineGroup combineGroup;
        if (mVar == null) {
            this.b = true;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f16281a, 0);
            return;
        }
        com.xunmeng.pinduoduo.goods.model.ad adVar = mVar.M;
        this.l = adVar;
        if (adVar == null) {
            this.b = true;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f16281a, 0);
            return;
        }
        List<CombineGroup> e = adVar.e();
        this.k = e;
        if (e == null) {
            this.b = true;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f16281a, 0);
            return;
        }
        int i = 0;
        boolean z2 = false;
        while (true) {
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k)) {
                CombineGroup combineGroup2 = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i);
                if (combineGroup2 != null) {
                    if (i >= 1 && (combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i - 1)) != null && combineGroup2.getGroupType() != combineGroup.getGroupType()) {
                        z = false;
                        break;
                    }
                    List<MemberInfo> memberInfoList = combineGroup2.getMemberInfoList();
                    if (!z2 && com.xunmeng.pinduoduo.aop_defensor.l.u(memberInfoList) > 1 && !combineGroup2.hasPxqFriend() && combineGroup2.getGroupType() == 1) {
                        z2 = true;
                    }
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        this.n = productDetailFragment;
        this.m = mVar;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) <= 5) {
            com.xunmeng.pinduoduo.goods.util.ay.l(this.f, ScreenUtil.dip2px(300.0f));
        } else {
            com.xunmeng.pinduoduo.goods.util.ay.l(this.f, ScreenUtil.dip2px(340.0f));
            this.b = true;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f16281a, 0);
        }
        this.h.d(this.l.e(), this.l.n(), z, z2, this.o.getLayoutParams().width);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, this.l.o());
        List<com.xunmeng.pinduoduo.goods.entity.l> p = this.l.p();
        if (p != null && com.xunmeng.pinduoduo.goods.util.j.aF()) {
            com.xunmeng.pinduoduo.goods.utils.b.r(this.g, com.xunmeng.pinduoduo.goods.util.ae.e(p));
            com.xunmeng.pinduoduo.goods.util.ay.B((ScreenUtil.getDialogWidth() - com.xunmeng.pinduoduo.goods.utils.a.I) - com.xunmeng.pinduoduo.goods.utils.a.F, this.g, 17, 12);
        }
    }

    public static void d(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        d dVar = new d(productDetailFragment.getContext());
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.widget.CombineGroupDialog");
        dVar.c(productDetailFragment, mVar);
        dVar.show();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.m
    public void imprGroupTag(int i, List<com.xunmeng.pinduoduo.goods.entity.h> list) {
        if (list != null) {
            com.xunmeng.pinduoduo.goods.dynamic.b.b.d(getContext(), list);
        } else {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.i.getContext()).b(4264980).f("tag_type", i).o().p();
        }
    }

    public d(Context context) {
        super(context, R.style.pdd_res_0x7f11021a);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.b = false;
        if (context instanceof Activity) {
            setOwnerActivity((Activity) context);
        }
        p(context);
    }

    private void p(Context context) {
        LayoutInflater from = LayoutInflater.from(context);
        View inflate = from.inflate(R.layout.pdd_res_0x7f0c0760, (ViewGroup) null);
        this.i = inflate;
        setContentView(inflate);
        this.j = this.i.findViewById(R.id.pdd_res_0x7f0906b9);
        this.f = (PDDRecyclerView) this.i.findViewById(R.id.pdd_res_0x7f091328);
        this.g = (TextView) this.i.findViewById(R.id.tv_title);
        com.xunmeng.pinduoduo.goods.b.a aVar = new com.xunmeng.pinduoduo.goods.b.a(from, this);
        this.h = aVar;
        PDDRecyclerView pDDRecyclerView = this.f;
        if (pDDRecyclerView != null) {
            pDDRecyclerView.setAdapter(aVar);
            this.f.setLayoutManager(new LinearLayoutManager(getContext()));
            this.f.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.goods.widget.d.1
                private boolean b = false;

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    if (!recyclerView.canScrollVertically(1)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(d.this.f16281a, 8);
                    } else if (d.this.b) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(d.this.f16281a, 0);
                    }
                    if (!this.b && i2 != 0 && Build.VERSION.SDK_INT >= 16) {
                        this.b = true;
                        recyclerView.setScrollBarSize(ScreenUtil.dip2px(2.0f));
                    }
                }
            });
        }
        this.f16281a = this.i.findViewById(R.id.pdd_res_0x7f091df6);
        this.o = this.i.findViewById(R.id.pdd_res_0x7f090e27);
        this.i.findViewById(R.id.pdd_res_0x7f0904e8).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.widget.e

            /* renamed from: a  reason: collision with root package name */
            private final d f16283a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16283a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16283a = this;
            }
        });
        if (ScreenUtil.px2dip(ScreenUtil.getDisplayWidth()) < 360) {
            this.o.getLayoutParams().width = ScreenUtil.dip2px(260.0f);
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!com.xunmeng.pinduoduo.util.x.a(getContext())) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FZ", "0");
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).b(4265021).n().p();
        dismiss();
        com.xunmeng.pinduoduo.goods.model.m mVar = this.m;
        if (mVar != null) {
            com.xunmeng.pinduoduo.goods.util.an.a(mVar.f, this.m.u());
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.m
    public void onItemClick(CombineGroup combineGroup) {
        if (!com.xunmeng.pinduoduo.util.x.a(getContext()) || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (combineGroup == null) {
            com.xunmeng.pinduoduo.goods.m.a.c.b(getContext(), 50000, "GoodsDetail.CombineGroupDialog#click", "group is null");
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).b(4265020).f("type", combineGroup.getGroupType()).h("button_desc", combineGroup.getButtonDesc()).n().p();
        com.xunmeng.pinduoduo.goods.bottom.a.a(this.n, 2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Gj\u0005\u0007%d", "0", Integer.valueOf(combineGroup.getGroupType()));
        int groupType = combineGroup.getGroupType();
        if (groupType != 0) {
            if (groupType != 1) {
                if (groupType == 2) {
                    com.xunmeng.pinduoduo.goods.util.am.d(getOwnerActivity(), this.m, 388659, combineGroup);
                }
            } else {
                com.xunmeng.pinduoduo.goods.util.am.c(combineGroup.getLinkUrl(), getOwnerActivity(), this.m, combineGroup.getGroupOrderId(), 382674, "local_group", combineGroup);
            }
        } else {
            Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("local_group_popup", "join");
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "99805");
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "group_order_id", combineGroup.getGroupOrderId());
            com.xunmeng.pinduoduo.goods.utils.track.b.a(getOwnerActivity(), EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
            com.xunmeng.pinduoduo.goods.model.m mVar = this.m;
            if (mVar != null && com.xunmeng.pinduoduo.goods.util.ag.s(mVar)) {
                com.xunmeng.pinduoduo.goods.util.ag.t(getOwnerActivity(), null);
            } else if (combineGroup.getRequireNum() <= 1 && this.m != null && getOwnerActivity() != null && !combineGroup.isSelfGroup()) {
                aj.f(getOwnerActivity(), combineGroup, this.m, this);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.j, 8);
                PDDRecyclerView pDDRecyclerView = this.f;
                if (pDDRecyclerView != null) {
                    pDDRecyclerView.removeAllViews();
                    return;
                }
                return;
            } else {
                String groupOrderId = combineGroup.getGroupOrderId();
                if (!TextUtils.isEmpty(groupOrderId)) {
                    RouterService.getInstance().builder(getContext(), "group7.html?group_order_id=" + groupOrderId + "&ts=" + TimeStamp.getRealLocalTime()).t(pageMap).E().r();
                }
            }
        }
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        Logger.logI("GoodsDetail.CombineGroupDialog", "show", "0");
        this.i.startAnimation(com.xunmeng.pinduoduo.goods.util.t.a());
        com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).b(4265018).o().p();
    }
}
