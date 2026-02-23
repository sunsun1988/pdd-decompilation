package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends a implements View.OnClickListener {
    private ImageView C;
    private ImageView D;
    private ImageView E;
    private TextView F;
    private com.xunmeng.pinduoduo.goods.entity.section.a.c G;
    private boolean H;
    private ImageView b;
    private IconSVGView w;

    private void I(ImageView imageView, String str) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            GlideUtils.with(imageView.getContext()).load(str).centerCrop().into(imageView);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        com.xunmeng.pinduoduo.goods.entity.section.a.c cVar = this.G;
        if (cVar == null) {
            r(8);
            return;
        }
        List<String> f = cVar.f();
        CollectionUtils.removeNull(f);
        I(this.b, (String) com.xunmeng.pinduoduo.goods.util.d.b(f, 0));
        I(this.C, (String) com.xunmeng.pinduoduo.goods.util.d.b(f, 1));
        I(this.D, (String) com.xunmeng.pinduoduo.goods.util.d.b(f, 2));
        I(this.E, (String) com.xunmeng.pinduoduo.goods.util.d.b(f, 3));
        com.xunmeng.pinduoduo.goods.utils.b.j(this.w, com.xunmeng.pinduoduo.goods.utils.b.k(this.C));
        com.xunmeng.pinduoduo.goods.utils.b.r(this.F, ae.e(this.G.e()));
        if (!this.H) {
            this.H = true;
            com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.f15692a, this.G.g());
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public boolean z(String str) {
        com.xunmeng.pinduoduo.goods.entity.section.a.c cVar = (com.xunmeng.pinduoduo.goods.entity.section.a.c) JSONFormatUtils.fromJson(str, com.xunmeng.pinduoduo.goods.entity.section.a.c.class);
        this.G = cVar;
        if (cVar != null && cVar.f15833a) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a, com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public boolean h(com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        if (NewAppConfig.e()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073zI", "0");
            return false;
        }
        return super.h(bVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c076c, viewGroup, false);
        inflate.getLayoutParams();
        this.b = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b27);
        this.w = (IconSVGView) viewGroup.findViewById(R.id.pdd_res_0x7f090b96);
        this.C = (ImageView) inflate.findViewById(R.id.iv_sub1);
        this.D = (ImageView) inflate.findViewById(R.id.iv_sub2);
        this.E = (ImageView) inflate.findViewById(R.id.iv_sub3);
        this.F = (TextView) inflate.findViewById(R.id.tv_content);
        inflate.setOnClickListener(this);
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.G != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073A1", "0");
            com.xunmeng.pinduoduo.goods.dynamic.b.b.f(this.f15692a, this.G.c);
            com.xunmeng.pinduoduo.goods.util.q.n(null, this.G.b, com.xunmeng.pinduoduo.basekit.util.l.b(this.G.d), com.xunmeng.pinduoduo.util.x.d(this.f15692a), "lego_fav_merge_popup", true);
        }
    }

    public l(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.S;
    }
}
