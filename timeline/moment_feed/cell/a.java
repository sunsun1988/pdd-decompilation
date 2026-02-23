package com.xunmeng.pinduoduo.timeline.moment_feed.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.util.ad;
import com.xunmeng.pinduoduo.social.common.view.a.a;
import com.xunmeng.pinduoduo.social.common.view.a.b;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_feed.b.a> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23696a;
    private final ImageView h;
    private final LinearLayout l;
    private final TextView m;
    private final TextView n;
    private final TextView o;
    private final TextAreaTypeView p;
    private final int q;
    private final int r;
    private CommonGoodsEntity s;

    private void P() {
        CommonGoodsEntity commonGoodsEntity;
        Moment.Goods goodsInfo;
        if (!com.android.efix.d.c(new Object[0], this, f23696a, false, 16570).f1422a && (commonGoodsEntity = this.s) != null && (goodsInfo = commonGoodsEntity.getGoodsInfo()) != null) {
            RouterService.getInstance().go(this.itemView.getContext(), goodsInfo.getGoodsLinkUrl(), EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(8732076).append("goods_id", goodsInfo.getGoodsId()).appendSafely("i_rec", this.s.getpRec()).click().track());
        }
    }

    private void t(List<CommonGoodsEntity.MiddleIconTag> list) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{list}, this, f23696a, false, 16567).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i = 0; i < l.u(list); i++) {
                CommonGoodsEntity.MiddleIconTag middleIconTag = (CommonGoodsEntity.MiddleIconTag) l.y(list, i);
                if (middleIconTag.hasImageTag()) {
                    UniversalElementDef universalElementDef = new UniversalElementDef();
                    universalElementDef.setType("image");
                    universalElementDef.setImgUrl(middleIconTag.getUrl());
                    int width = middleIconTag.getWidth();
                    int height = middleIconTag.getHeight();
                    int b = ad.b();
                    universalElementDef.setImgWidth((int) Math.ceil(((width * b) * 1.0f) / height));
                    universalElementDef.setImgHeight(b);
                    universalElementDef.setGroupId(i);
                    arrayList.add(universalElementDef);
                    z = true;
                } else {
                    z = false;
                }
                if (middleIconTag.hasTextTag()) {
                    UniversalElementDef universalElementDef2 = new UniversalElementDef();
                    universalElementDef2.setType(PayChannel.IconContentVO.TYPE_TEXT);
                    universalElementDef2.setText(middleIconTag.getText());
                    universalElementDef2.setFontSize(middleIconTag.getFontSize());
                    universalElementDef2.setFontColor(middleIconTag.getFontColor());
                    universalElementDef2.setGroupId(i);
                    arrayList.add(universalElementDef2);
                    z = true;
                }
                if (z) {
                    UniversalElementDef universalElementDef3 = new UniversalElementDef();
                    universalElementDef3.setType("space");
                    universalElementDef3.setWidth(4);
                    universalElementDef3.setGroupId(l.u(list) + i);
                    arrayList.add(universalElementDef3);
                }
            }
        }
        ComplexElementDef complexElementDef = new ComplexElementDef();
        complexElementDef.setContent(arrayList);
        this.p.getTextViewRender().d(complexElementDef).h(this.r).g(1).j();
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.timeline.moment_feed.b.a aVar) {
        float f;
        String str;
        if (com.android.efix.d.c(new Object[]{aVar}, this, f23696a, false, 16565).f1422a) {
            return;
        }
        CommonGoodsEntity commonGoodsEntity = aVar.f23693a;
        this.s = commonGoodsEntity;
        Moment.Goods goodsInfo = commonGoodsEntity.getGoodsInfo();
        if (goodsInfo != null) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(goodsInfo.getHdThumbUrl()).into(this.h);
            CharSequence f2 = a.C0882a.k().l(goodsInfo).o(ScreenUtil.getDisplayWidth()).n(this.m.getContext()).s(true).t(false).r(true).p(true).m(b.a.h().j(15).p()).v().f();
            l.O(this.m, f2);
            TextView textView = this.m;
            if (TextUtils.isEmpty(goodsInfo.getGoodsReservation())) {
                f = 18.0f;
            } else {
                f = 15.0f;
            }
            textView.setTextSize(1, f);
            if (!TextUtils.isEmpty(goodsInfo.getSalesTip())) {
                str = goodsInfo.getSalesTip();
            } else {
                str = com.pushsdk.a.d;
            }
            l.O(this.n, str);
            if (((int) ExtensionMeasureUtils.measureTextWidth(this.m.getPaint(), f2.toString().replace("#", com.pushsdk.a.d))) + ((int) ExtensionMeasureUtils.measureTextWidth(this.n.getPaint(), str)) + ScreenUtil.dip2px(20.0f) > this.q) {
                this.n.setVisibility(8);
            } else {
                this.n.setVisibility(0);
            }
            ad.f(this.l, goodsInfo.getTags().getLeft());
            l.O(this.o, goodsInfo.getGoodsName());
        }
        t(this.s.getMiddleIconTagList());
    }

    public a(View view) {
        super(view);
        int displayWidth = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(4.0f)) / 2;
        this.q = displayWidth;
        this.r = displayWidth - (ScreenUtil.dip2px(8.0f) * 2);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
        this.l = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
        this.p = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f09162a);
        view.setOnClickListener(new q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.cell.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.g(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                r.a(this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        P();
    }
}
