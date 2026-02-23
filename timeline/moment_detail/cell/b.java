package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.aa;
import com.xunmeng.pinduoduo.social.common.util.ad;
import com.xunmeng.pinduoduo.social.common.util.bn;
import com.xunmeng.pinduoduo.social.common.util.z;
import com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_detail.b.b> {
    private final TextView P;
    private final int Q;
    private CommonGoodsEntity R;
    private final ImageView h;
    private final LinearLayout l;
    private final TextView m;
    private final AvatarListLayoutV2 n;
    private final FrameLayout o;
    private final FlexibleFrameLayout p;
    private final TextView q;
    private final TextView r;
    private final FlexibleTextView s;
    private final ImageView t;

    private void S() {
        Moment.Goods goodsInfo;
        CommonGoodsEntity commonGoodsEntity = this.R;
        if (commonGoodsEntity != null && (goodsInfo = commonGoodsEntity.getGoodsInfo()) != null) {
            PLog.logI("ModuleDetailFriendRecGoodsCell", "jumpGoods goods_id = " + goodsInfo.getGoodsId(), "0");
            RouterService.getInstance().builder(this.itemView.getContext(), goodsInfo.getGoodsLinkUrl()).t(T(this.R)).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.moment_detail.b.b bVar) {
        List<String> list;
        String str;
        CharSequence k;
        float f;
        int i;
        CharSequence m;
        int i2;
        int dip2px;
        CommonGoodsEntity commonGoodsEntity = bVar.g;
        this.R = commonGoodsEntity;
        int i3 = 0;
        if (commonGoodsEntity.getGoodsInfo() == null) {
            z(false);
            return;
        }
        boolean z = true;
        z(true);
        Moment.Goods goodsInfo = this.R.getGoodsInfo();
        com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(goodsInfo.getHdThumbUrl()).into(this.h);
        ad.f(this.l, goodsInfo.getTags().getLeft());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, goodsInfo.getGoodsName());
        CommonGoodsEntity.TagInfo tagInfo = this.R.getTagInfo();
        AvatarListLayoutV2 avatarListLayoutV2 = this.n;
        if (tagInfo != null) {
            list = tagInfo.getAvatarList();
        } else {
            list = null;
        }
        avatarListLayoutV2.setImages(list);
        String str2 = com.pushsdk.a.d;
        if (tagInfo != null) {
            str = tagInfo.getTagText();
        } else {
            str = com.pushsdk.a.d;
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            int avatarListWidth = this.n.getAvatarListWidth();
            int avatarImageSize = this.n.getAvatarImageSize();
            ViewGroup.LayoutParams layoutParams = this.p.getLayoutParams();
            if (avatarListWidth == 0) {
                i2 = 0;
            } else {
                i2 = avatarListWidth - (avatarImageSize / 2);
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.leftMargin = i2;
                this.p.setLayoutParams(layoutParams2);
            }
            if (avatarListWidth == 0) {
                dip2px = ScreenUtil.dip2px(3.0f);
            } else {
                dip2px = ScreenUtil.dip2px(1.0f) + (avatarImageSize / 2);
            }
            int dip2px2 = ScreenUtil.dip2px(3.0f);
            this.p.setPadding(dip2px, 0, dip2px2, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, com.xunmeng.pinduoduo.rich.d.c.g(this.q, str, (((this.Q - ScreenUtil.dip2px(16.0f)) - i2) - dip2px) - dip2px2, 1));
            this.o.setVisibility(0);
        } else {
            this.o.setVisibility(8);
        }
        if (tagInfo != null) {
            str2 = tagInfo.getReviewText();
        }
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            this.r.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, new SpannableStringBuilder("“").append(com.xunmeng.pinduoduo.rich.d.c.g(this.r, com.xunmeng.pinduoduo.rich.g.d(this.r.getContext()).d(str2).c().r(), this.Q - ScreenUtil.dip2px(26.0f), 1)).append((CharSequence) "”"));
        } else {
            this.r.setVisibility(8);
        }
        String goodsReservation = goodsInfo.getGoodsReservation();
        boolean isEmpty = TextUtils.isEmpty(goodsReservation);
        float f2 = bVar.j;
        if (f2 > 0.0f) {
            int i4 = bVar.k;
            int i5 = bVar.l;
            int i6 = bVar.m;
            int i7 = bVar.n;
            if (i4 <= 0) {
                i4 = 12;
            }
            if (i5 <= 0) {
                i5 = 13;
            }
            if (i6 <= 0) {
                i6 = 13;
            }
            if (i7 <= 0) {
                i7 = 15;
            }
            TextView textView = this.P;
            if (!isEmpty) {
                m = aa.c(goodsReservation, i4);
            } else {
                m = aa.m(goodsInfo, true, i4, i5, i6, i7);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, m);
            this.P.setTextSize(1, f2);
        } else {
            TextView textView2 = this.P;
            if (!isEmpty) {
                k = aa.b(goodsReservation);
            } else {
                k = aa.k(goodsInfo);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, k);
            TextView textView3 = this.P;
            if (!isEmpty) {
                f = 15.0f;
            } else {
                f = 18.0f;
            }
            textView3.setTextSize(1, f);
        }
        z = (tagInfo == null || !tagInfo.isCanFollowBuy()) ? false : false;
        FlexibleTextView flexibleTextView = this.s;
        if (z) {
            i = R.string.app_timeline_detail_friend_recommend_goods_follow_buy;
        } else {
            i = R.string.app_timeline_detail_friend_recommend_goods_buy;
        }
        flexibleTextView.setText(ImString.get(i));
        ImageView imageView = this.t;
        if (!z) {
            i3 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i3);
    }

    public b(View view) {
        super(view);
        this.Q = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(4.0f)) / 2;
        this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
        this.l = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.n = (AvatarListLayoutV2) view.findViewById(R.id.pdd_res_0x7f090302);
        this.o = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090776);
        this.p = (FlexibleFrameLayout) view.findViewById(R.id.pdd_res_0x7f09065f);
        this.q = (TextView) view.findViewById(R.id.tv_tag);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f091af0);
        this.s = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907db);
        this.t = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a93);
        this.P = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        view.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.cell.c
            private final b b;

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
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
        ((FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0907a3)).setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.cell.d
            private final b b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.f(view2);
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

    private Map<String, String> T(CommonGoodsEntity commonGoodsEntity) {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(e.f23651a).h(f.f23652a).j(com.pushsdk.a.d);
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(g.f23653a).h(h.f23654a).j(com.pushsdk.a.d);
        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(i.f23655a).h(j.f23656a).j(false)) && !TextUtils.isEmpty(str2)) {
            z.a(this.itemView.getContext(), "click", bn.a(this.itemView.getContext()), String.valueOf(8057827), str2, str);
        }
        String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(k.f23657a).j(com.pushsdk.a.d);
        String str4 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(l.f23658a).j(com.pushsdk.a.d);
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(8057827).append("goods_id", str).append("scid", str2).append("idx", commonGoodsEntity.getIndex());
        if (!TextUtils.isEmpty(str3)) {
            append.append("p_rec", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            append.append("ad", str4);
        }
        return append.click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        S();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        S();
    }
}
