package com.xunmeng.pinduoduo.timeline.share.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q extends a {
    private GoodsEntity s;
    private Context t;
    private TextView u;
    private ImageView v;
    private boolean w;
    private String x;

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void f(List<User> list, JSONObject jSONObject) {
        this.f24866a = list;
        this.x = jSONObject.optString("pxq_risk_params");
        if (this.w) {
            GoodsEntity goodsEntity = new GoodsEntity();
            this.s = goodsEntity;
            goodsEntity.setBrand(true);
            this.s.setMallId(jSONObject.optString("brand_id"));
            this.s.setMallName(jSONObject.optString("title"));
            this.s.setMallLogo(jSONObject.optString("logo"));
            this.s.setMallRouteUrl(jSONObject.optString("route_url"));
            this.s.setMallSales(jSONObject.optString("sales_num"));
            this.s.setMallFavInfo(jSONObject.optString("fav_num"));
            this.s.setGoodsNum(jSONObject.optString("goods_num"));
        } else {
            this.s = (GoodsEntity) JSONFormatUtils.fromJson(jSONObject.toString(), GoodsEntity.class);
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.s).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.share.c.r
            private final q b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.r((GoodsEntity) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void j(String str) {
        if (this.f24866a != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.f24866a) != 0 && this.s != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("mall_id", this.s.getMallId());
                if (!TextUtils.isEmpty(this.x)) {
                    jSONObject.put("pxq_risk_params", this.x);
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            p(this.t, str, jSONObject, "common_mall_share");
            return;
        }
        l(this.t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(GoodsEntity goodsEntity) {
        com.xunmeng.pinduoduo.social.common.util.e.c(this.t).load(goodsEntity.getMallLogo()).build().into(this.v);
        this.u.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, goodsEntity.getMallName());
    }

    public q(Context context) {
        this.t = context;
    }

    public q(Context context, boolean z) {
        this.t = context;
        this.w = z;
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void d(View view) {
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.v = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
    }
}
