package com.xunmeng.pinduoduo.social.topic.f;

import android.support.v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.util.ae;
import com.xunmeng.pinduoduo.social.topic.b.ak;
import com.xunmeng.pinduoduo.social.topic.b.al;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicUniversalDetailConDef;
import com.xunmeng.pinduoduo.social.topic.view.CustomTemplateAreaFragment;
import com.xunmeng.pinduoduo.util.aa;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends a {
    protected final AppCompatTextView m;
    private final RoundedImageView r;
    private final TextView s;
    private TopicMoment t;
    private final View u;
    private final CustomTemplateAreaFragment v;
    private final FlexibleConstraintLayout w;
    private TopicUniversalDetailConDef x;

    public static b n(ViewGroup viewGroup) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05a6, viewGroup, false));
    }

    public void o(TopicMoment topicMoment, TopicUniversalDetailConDef topicUniversalDetailConDef, int i, int i2) {
        Moment.Goods goods;
        boolean z;
        boolean z2;
        if (topicMoment == null || topicUniversalDetailConDef == null || (goods = topicUniversalDetailConDef.getGoods()) == null) {
            return;
        }
        int u = l.u(topicMoment.getGoodsUniversalDetailConDefList());
        int i3 = u - 1;
        if (i != i3 && (i != i2 - 1 || topicMoment.isExpand())) {
            z = false;
        } else {
            z = true;
        }
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int dip2px = ScreenUtil.dip2px(2.0f);
        if (z2) {
            this.v.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(12.0f), 0);
            if (u == 1) {
                this.w.getRender().ai(dip2px);
            } else {
                float f = dip2px;
                this.w.getRender().an(f, f, 0.0f, 0.0f);
            }
        } else {
            this.v.setPadding(ScreenUtil.dip2px(12.0f), 0, ScreenUtil.dip2px(12.0f), 0);
            if (i == i3 && u <= i2) {
                float f2 = dip2px;
                this.w.getRender().an(0.0f, 0.0f, f2, f2);
            } else {
                this.w.getRender().ai(0.0f);
            }
        }
        if (z) {
            l.T(this.u, 8);
        } else {
            l.T(this.u, 0);
        }
        this.t = topicMoment;
        this.x = topicUniversalDetailConDef;
        this.itemView.setTag(goods);
        int dip2px2 = ScreenUtil.dip2px(84.0f);
        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods.getHdThumbUrl()).j(com.pushsdk.a.d)).override(dip2px2, dip2px2).diskCacheStrategy(DiskCacheStrategy.RESULT).into(this.r);
        p(goods);
        l.O(this.s, goods.getGoodsName());
    }

    protected b(final View view) {
        super(view);
        this.r = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        this.m = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.u = view.findViewById(R.id.pdd_res_0x7f091dcd);
        this.v = (CustomTemplateAreaFragment) view.findViewById(R.id.pdd_res_0x7f0907c5);
        this.w = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090655);
        view.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.social.topic.f.c

            /* renamed from: a  reason: collision with root package name */
            private final b f22600a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f22600a.q(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22600a = this;
                this.b = view;
            }
        });
    }

    protected void p(Moment.Goods goods) {
        CharSequence b;
        String goodsReservation = goods.getGoodsReservation();
        boolean isEmpty = TextUtils.isEmpty(goodsReservation);
        AppCompatTextView appCompatTextView = this.m;
        if (!isEmpty) {
            b = ak.a(goodsReservation);
        } else {
            b = ak.b(goods);
        }
        appCompatTextView.setText(b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view, View view2) {
        Map<String, String> track;
        if (!aa.a() && (view2.getTag() instanceof Moment.Goods)) {
            Moment.Goods goods = (Moment.Goods) view2.getTag();
            UniversalTemplateTrackInfo d = ae.d((JsonObject) a.C0881a.a(this.x).g(d.f22601a).b());
            if (d != null) {
                track = al.a(view2.getContext(), this.t).pageElSn(d.getPageElSn()).append(ae.e(d.getParams())).click().track();
            } else {
                track = al.a(view.getContext(), this.t).pageElSn(6565120).append("goods_id", goods.getGoodsId()).click().track();
            }
            RouterService.getInstance().builder(view2.getContext(), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods.getGoodsLinkUrl()).j(com.pushsdk.a.d)).t((Map) a.C0881a.a(track).c(new HashMap())).r();
        }
    }
}
