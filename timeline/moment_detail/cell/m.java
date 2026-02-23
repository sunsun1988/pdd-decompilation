package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.util.aa;
import com.xunmeng.pinduoduo.social.common.util.ad;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.timeline.entity.BottomRecModel;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_detail.b.b> {
    private BottomRecModel P;
    private final ImageView l;
    private final LinearLayout m;
    private final TextView n;
    private final TextView o;
    private final TextView p;
    private final TextAreaTypeView q;
    private final int r;
    private final int s;
    private CommonGoodsEntity t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ User f(List list) {
        return (User) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private void Q(List<CommonGoodsEntity.MiddleIconTag> list) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                CommonGoodsEntity.MiddleIconTag middleIconTag = (CommonGoodsEntity.MiddleIconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (middleIconTag.hasImageTag()) {
                    UniversalElementDef universalElementDef = new UniversalElementDef();
                    universalElementDef.setType("image");
                    universalElementDef.setImgUrl(middleIconTag.getUrl());
                    universalElementDef.setImgWidth(middleIconTag.getWidth());
                    universalElementDef.setImgHeight(middleIconTag.getHeight());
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
                    universalElementDef3.setGroupId(com.xunmeng.pinduoduo.aop_defensor.l.u(list) + i);
                    arrayList.add(universalElementDef3);
                }
            }
        }
        ComplexElementDef complexElementDef = new ComplexElementDef();
        complexElementDef.setContent(arrayList);
        this.q.getTextViewRender().d(complexElementDef).h(this.s).g(1).j();
    }

    private void R() {
        Moment.Goods goodsInfo;
        CommonGoodsEntity commonGoodsEntity = this.t;
        if (commonGoodsEntity != null && (goodsInfo = commonGoodsEntity.getGoodsInfo()) != null) {
            RouterService.getInstance().builder(this.itemView.getContext(), goodsInfo.getGoodsLinkUrl()).t(S(this.t)).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.moment_detail.b.b bVar) {
        CharSequence e;
        float f;
        String str;
        this.t = bVar.g;
        this.P = bVar.f;
        Moment.Goods goodsInfo = this.t.getGoodsInfo();
        if (goodsInfo != null) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(goodsInfo.getHdThumbUrl()).into(this.l);
            String goodsReservation = goodsInfo.getGoodsReservation();
            boolean isEmpty = TextUtils.isEmpty(goodsReservation);
            if (!isEmpty) {
                e = aa.b(goodsReservation);
            } else {
                e = aa.e(goodsInfo);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, e);
            TextView textView = this.n;
            if (!isEmpty) {
                f = 15.0f;
            } else {
                f = 18.0f;
            }
            textView.setTextSize(1, f);
            if (goodsInfo.getSalesTip() != null) {
                str = goodsInfo.getSalesTip();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, str);
            if (((int) ExtensionMeasureUtils.measureTextWidth(this.n.getPaint(), e.toString().replace("#", com.pushsdk.a.d))) + ((int) ExtensionMeasureUtils.measureTextWidth(this.o.getPaint(), str)) + ScreenUtil.dip2px(20.0f) > this.r) {
                this.o.setVisibility(8);
            } else {
                this.o.setVisibility(0);
            }
            ad.f(this.m, goodsInfo.getTags().getLeft());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, goodsInfo.getGoodsName());
        }
        Q(this.t.getMiddleIconTagList());
    }

    public m(View view) {
        super(view);
        int displayWidth = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(4.0f)) / 2;
        this.r = displayWidth;
        this.s = displayWidth - (ScreenUtil.dip2px(8.0f) * 2);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.l = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
        this.m = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
        this.q = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f09162a);
        view.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.cell.n
            private final m b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.h(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }

    private Map<String, String> S(CommonGoodsEntity commonGoodsEntity) {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(u.f23665a).j(com.pushsdk.a.d);
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(v.f23666a).j(com.pushsdk.a.d);
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(8057827).append("goods_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(o.f23659a).h(p.f23660a).j(com.pushsdk.a.d)).append("scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(q.f23661a).g(r.f23662a).h(s.f23663a).h(t.f23664a).j(com.pushsdk.a.d)).append("idx", commonGoodsEntity.getIndex());
        if (!TextUtils.isEmpty(str)) {
            append.append("p_rec", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            append.append("ad", str2);
        }
        return append.click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean g(List list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        R();
    }
}
