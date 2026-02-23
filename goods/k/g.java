package com.xunmeng.pinduoduo.goods.k;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.RecommendGoodsListFinal;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.x;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends com.xunmeng.pinduoduo.goods.k.b.a implements View.OnClickListener {
    private com.xunmeng.pinduoduo.goods.k.a.a A;
    private RecommendGoodsListFinal B;
    private TextView g;
    private TextView h;
    private View u;
    private View v;
    private Space w;
    private RecyclerView x;
    private f y;
    private TextView z;

    private boolean C() {
        return l.R("self_limit", this.A.c);
    }

    private boolean D() {
        return l.R("group_limit", this.A.c);
    }

    private int E() {
        double displayHeight = ScreenUtil.getDisplayHeight(this.l);
        Double.isNaN(displayHeight);
        double dip2px = ScreenUtil.dip2px(74.0f);
        Double.isNaN(dip2px);
        double d = (displayHeight * 0.8d) - dip2px;
        double dip2px2 = ScreenUtil.dip2px(50.0f);
        Double.isNaN(dip2px2);
        return (int) (d - dip2px2);
    }

    private boolean F() {
        RecommendGoodsListFinal.RecommendData data;
        List<RecommendGoodsListFinal.GoodsData> goodsList;
        RecommendGoodsListFinal recommendGoodsListFinal = this.B;
        if (recommendGoodsListFinal == null || (data = recommendGoodsListFinal.getData()) == null || (goodsList = data.getGoodsList()) == null || l.u(goodsList) <= 2) {
            return false;
        }
        return true;
    }

    public void f() {
        l.O(this.g, this.A.f15997a);
        if (com.xunmeng.pinduoduo.goods.util.j.bu()) {
            if (TextUtils.isEmpty(this.A.b)) {
                this.h.setVisibility(8);
                ((ConstraintLayout.LayoutParams) this.g.getLayoutParams()).bottomToBottom = R.id.pdd_res_0x7f0914a5;
                this.w.getLayoutParams().height = com.xunmeng.pinduoduo.goods.utils.a.Z;
            } else {
                this.h.setVisibility(0);
                ((ConstraintLayout.LayoutParams) this.g.getLayoutParams()).bottomToTop = R.id.pdd_res_0x7f091946;
                this.w.getLayoutParams().height = com.xunmeng.pinduoduo.goods.utils.a.au;
            }
        }
        l.O(this.h, this.A.b);
        l.O(this.z, ImString.getString((int) R.string.goods_detail_limit_rec_bottom_text));
        ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
        if (F()) {
            layoutParams.height = E();
        } else {
            layoutParams.height = -2;
        }
        this.x.setLayoutParams(layoutParams);
        f fVar = this.y;
        if (fVar != null) {
            fVar.e(this.A, this.B);
        }
        if (C()) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(2526542).o().p();
        } else if (D()) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(4603902).o().p();
        }
    }

    private g(Context context, com.xunmeng.pinduoduo.goods.k.a.a aVar, RecommendGoodsListFinal recommendGoodsListFinal, String str) {
        super(context);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.limit.helper.LimitBaseBottomDialog");
        this.A = aVar;
        this.B = recommendGoodsListFinal;
    }

    public static g a(Context context, com.xunmeng.pinduoduo.goods.k.a.a aVar, RecommendGoodsListFinal recommendGoodsListFinal, String str) {
        if (!x.a(context) || aVar == null) {
            return null;
        }
        g gVar = new g(context, aVar, recommendGoodsListFinal, str);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.limit.LimitUserRecDialog");
        gVar.f();
        gVar.show();
        return gVar;
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!x.a(getContext())) {
            return;
        }
        super.dismiss();
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected void e(View view) {
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091947);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091946);
        this.v = view.findViewById(R.id.pdd_res_0x7f09096d);
        this.u = view.findViewById(R.id.pdd_res_0x7f09157c);
        this.w = (Space) view.findViewById(R.id.pdd_res_0x7f0914a5);
        this.x = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091469);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f091942);
        this.x.setItemAnimator(null);
        this.x.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        f fVar = new f(this.x.getContext());
        this.y = fVar;
        this.x.addItemDecoration(fVar.f());
        this.x.setAdapter(this.y);
        RecyclerView recyclerView = this.x;
        f fVar2 = this.y;
        this.m = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, fVar2, fVar2));
        this.u.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.z.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f09096d) {
            dismiss();
            if (C()) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(4604320).n().p();
            } else if (D()) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(4603942).n().p();
            }
        } else if (id == R.id.pdd_res_0x7f091942) {
            Logger.logI("LimitUserRecDialog", "onClick(), link = " + this.A.e, "0");
            RouterService.getInstance().builder(view.getContext(), this.A.e).r();
            if (C()) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(2526545).n().p();
            } else if (D()) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(4603956).n().p();
            }
        } else if (id == R.id.pdd_res_0x7f09157c) {
            dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected int b() {
        return R.layout.pdd_res_0x7f0c07ee;
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected int c() {
        return R.id.pdd_res_0x7f091cf7;
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected int d() {
        return R.id.pdd_res_0x7f091cf7;
    }
}
