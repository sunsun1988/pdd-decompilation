package com.xunmeng.pinduoduo.goods.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class at implements View.OnClickListener {
    private Context c;
    private String d;
    private View e;
    private ImageView f;
    private TextView g;
    private final int h;

    public void b() {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI("GoodsDetail.SimilarWearHolder", "onClick, similarWearUrl=" + this.d, "0");
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.c).b(this.h).n().p();
        if (!TextUtils.isEmpty(this.d)) {
            RouterService.getInstance().go(this.c, this.d, null);
        }
    }

    public at(View view, int i) {
        Context context = view.getContext();
        this.c = context;
        this.h = i;
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c07b1, (ViewGroup) frameLayout, false);
            frameLayout.addView(inflate);
            com.xunmeng.pinduoduo.aop_defensor.l.T(inflate, 8);
            this.e = inflate;
            this.f = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090c0b);
            this.g = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b6e);
            com.xunmeng.pinduoduo.goods.utils.b.h(inflate.findViewById(R.id.pdd_res_0x7f09065b), this);
        }
    }

    public void a(String str, String str2, int i, int i2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && i > 0 && i2 > 0) {
            View view = this.e;
            if (view == null) {
                return;
            }
            this.d = str2;
            com.xunmeng.pinduoduo.goods.utils.b.j(view, 0);
            com.xunmeng.pinduoduo.goods.utils.b.r(this.g, str);
            this.e.setPadding(Math.max(0, i - Math.max((i / 2) + com.xunmeng.pinduoduo.goods.utils.a.j, (com.xunmeng.pinduoduo.goods.utils.a.au + com.xunmeng.pinduoduo.goods.utils.a.A) + ay.x(this.g))), ((i2 * 3) / 4) - com.xunmeng.pinduoduo.goods.utils.a.v, 0, 0);
            GlideUtils.with(this.c).load(ImString.getString((int) R.string.goods_detail_url_image_similar_wear_indicator)).fitCenter().imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).into(this.f);
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 8);
    }
}
