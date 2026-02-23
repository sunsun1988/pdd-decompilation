package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.util.ak;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ab extends a implements View.OnClickListener {
    protected ImageView C;
    protected TextView D;
    protected TextView E;
    protected com.xunmeng.pinduoduo.goods.entity.n F;
    protected boolean G;

    private void H(com.xunmeng.pinduoduo.goods.entity.n nVar) {
        String str = nVar.f15823a;
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 8);
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 0);
            GlideUtils.with(this.f15692a).load(str).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.C);
        }
        com.xunmeng.pinduoduo.goods.utils.b.r(this.E, nVar.b);
        com.xunmeng.pinduoduo.goods.utils.b.r(this.D, ae.e(nVar.e()));
        if (this.E != null) {
            com.xunmeng.pinduoduo.goods.utils.b.y(this.D, (int) ((ScreenUtil.getDisplayWidth(this.f15692a) - com.xunmeng.pinduoduo.goods.utils.a.ar) - ak.a(this.E)));
        }
        w();
    }

    protected void w() {
        if (!this.G) {
            this.G = true;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(7202067).o().p();
        }
    }

    protected com.xunmeng.pinduoduo.goods.entity.n b(com.xunmeng.pinduoduo.goods.model.m mVar) {
        return com.xunmeng.pinduoduo.goods.model.n.p(mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c076b, viewGroup, false);
        this.C = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09268c);
        this.D = (TextView) inflate.findViewById(R.id.tv_content);
        this.E = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0916aa);
        inflate.setOnClickListener(this);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        com.xunmeng.pinduoduo.goods.entity.n b = b(mVar);
        if (b == null) {
            r(8);
            return;
        }
        this.F = b;
        H(b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.F != null) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(7202067).n().p();
            String str = this.F.c;
            Logger.logI("GoodsDetail.TransportBottomSection", "onClick, jumpUrl=" + str, "0");
            if (!TextUtils.isEmpty(str)) {
                RouterService.getInstance().go(this.f15692a, str, null);
            }
        }
    }

    public ab(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.Q;
    }
}
