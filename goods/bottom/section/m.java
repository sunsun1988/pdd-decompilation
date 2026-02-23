package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomSection;
import com.xunmeng.pinduoduo.goods.entity.FreeTryTip;
import com.xunmeng.pinduoduo.goods.util.am;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends a implements View.OnClickListener {
    private TextView C;
    private FreeTryTip D;
    private boolean E;
    private ImageView b;
    private TextView w;

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c076e, viewGroup, false);
        this.b = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09268c);
        this.w = (TextView) inflate.findViewById(R.id.tv_content);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09177e);
        this.C = textView;
        com.xunmeng.pinduoduo.goods.utils.b.h(textView, this);
        com.xunmeng.pinduoduo.goods.utils.b.h(inflate, this);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        BottomSection f = com.xunmeng.pinduoduo.goods.util.ab.f(mVar);
        if (f != null) {
            this.D = f.getFreeTryTip();
        }
        if (this.D == null) {
            r(8);
            return;
        }
        GlideUtils.with(this.f15692a).load(this.D.getIcon()).diskCacheStrategy(DiskCacheStrategy.RESULT).fitCenter().into(this.b);
        com.xunmeng.pinduoduo.goods.utils.b.r(this.w, this.D.getDesc());
        String jumpOrderText = this.D.getJumpOrderText();
        if (!TextUtils.isEmpty(jumpOrderText)) {
            com.xunmeng.pinduoduo.goods.utils.b.r(this.C, jumpOrderText);
        }
        if (!this.E) {
            this.E = true;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(7060293).o().p();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.D != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073zH", "0");
            if (view == this.w) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(7060293).n().p();
            } else {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(7060292).n().p();
            }
            am.e(this.d, this.D.getJumpOrderParams());
        }
    }

    public m(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.S;
    }
}
