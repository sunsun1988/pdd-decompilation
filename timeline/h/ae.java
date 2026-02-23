package com.xunmeng.pinduoduo.timeline.h;

import android.arch.lifecycle.MutableLiveData;
import android.support.v4.app.Fragment;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsFragment;
import com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsSearchFragment;
import com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.MomentsCommentGoodsViewModel;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ae extends be {

    /* renamed from: a  reason: collision with root package name */
    public static final String f23339a = "ae";
    private static final int p = ScreenUtil.dip2px(3.0f);
    private static final int q = ScreenUtil.dip2px(119.0f);
    private BorderTextView P;
    private TextView Q;
    private TextView R;
    private TextView S;
    private TextView T;
    private TextView U;
    private TextView V;
    private TextView W;
    private TagCloudLayout X;
    private int Y;
    private boolean Z;
    private FlexibleIconView aa;
    private View ab;
    private TextView ac;
    private TextView ad;
    private final View.OnClickListener ae;
    private final View.OnClickListener af;
    private View.OnClickListener ag;
    public CommentPostcard e;
    private final int r;
    private View s;
    private RoundedImageView t;

    private void ah() {
        if (this.e.getGoodsStatus() != 2 && this.e.getGoodsStatus() != 3) {
            ai();
        } else {
            ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_comment_goods_sold_out_tip_not_on_sale_tip));
        }
    }

    private void ai() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentsCommentGoodsViewModel.a(this.itemView.getContext())).h(af.f23341a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.h.ag
            private final ae b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.m((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void aj(View view) {
        this.s = view;
        view.setOnClickListener(this.ag);
        this.aa = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f09067b);
        this.ac = (TextView) view.findViewById(R.id.pdd_res_0x7f091798);
        this.ad = (TextView) view.findViewById(R.id.pdd_res_0x7f0919a1);
        this.ab = view.findViewById(R.id.pdd_res_0x7f090682);
        this.t = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909a5);
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f2);
        this.U = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f3);
        this.X = (TagCloudLayout) view.findViewById(R.id.pdd_res_0x7f091619);
        BorderTextView borderTextView = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f0916f0);
        this.P = borderTextView;
        int i = this.r;
        borderTextView.setFourCornerRadius(new float[]{0.0f, 0.0f, 0.0f, 0.0f, i, i, i, i});
        this.Q = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f1);
        this.R = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f4);
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f6);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f5);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ef);
        this.V = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_goods_select_coupon_tag));
        Fragment d = d();
        if (d instanceof MomentsCommentGoodsFragment) {
            this.Y = ((MomentsCommentGoodsFragment) d).c();
            if (f()) {
                ak();
            }
        } else if (d instanceof MomentsCommentGoodsSearchFragment) {
            this.Y = ((MomentsCommentGoodsSearchFragment) d).o();
            if (f()) {
                ak();
            }
        }
    }

    private void ak() {
        this.ac.setOnClickListener(this.af);
        g();
        h();
    }

    private boolean al() {
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentsCommentGoodsViewModel.a(this.itemView.getContext())).h(ak.f23345a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.h.al

            /* renamed from: a  reason: collision with root package name */
            private final ae f23346a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23346a.l((List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23346a = this;
            }
        }).j(false));
    }

    private void an(TextView textView, Moment.TagFactory tagFactory, String str, int i) {
        CharSequence charSequence;
        List<IconTag> list;
        if (tagFactory == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            return;
        }
        List<IconTag> left = tagFactory.getLeft();
        List<IconTag> right = tagFactory.getRight();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        int i2 = 0;
        int i3 = 0;
        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(left)) {
            IconTag iconTag = (IconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(left, i2);
            if (IconTag.validIconTag(iconTag)) {
                String url = iconTag.getUrl();
                int dip2px = ScreenUtil.dip2px(com.xunmeng.pinduoduo.social.common.util.ad.c(iconTag));
                int round = Math.round((((iconTag.getWidth() * dip2px) * 1.0f) / iconTag.getHeight()) + 0.5f);
                list = left;
                com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, url, round, dip2px, null);
                int i4 = p;
                eVar.k(0, i4);
                eVar.d = ScreenUtil.dip2px(1.0f);
                i3 += round + i4;
                spannableStringBuilder.append((CharSequence) "#");
                spannableStringBuilder.setSpan(eVar, i2, i2 + 1, 17);
            } else {
                list = left;
            }
            i2++;
            left = list;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < com.xunmeng.pinduoduo.aop_defensor.l.u(right); i6++) {
            IconTag iconTag2 = (IconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(right, i6);
            if (IconTag.validIconTag(iconTag2)) {
                String url2 = iconTag2.getUrl();
                int dip2px2 = ScreenUtil.dip2px(com.xunmeng.pinduoduo.social.common.util.ad.c(iconTag2));
                int round2 = Math.round((((iconTag2.getWidth() * dip2px2) * 1.0f) / iconTag2.getHeight()) + 0.5f);
                com.xunmeng.pinduoduo.rich.span.e eVar2 = new com.xunmeng.pinduoduo.rich.span.e(textView, url2, round2, dip2px2, null);
                int i7 = p;
                eVar2.k(i7, 0);
                eVar2.d = ScreenUtil.dip2px(1.0f);
                i5 += round2 + i7;
                spannableStringBuilder2.append((CharSequence) "#");
                spannableStringBuilder2.setSpan(eVar2, i6, i6 + 1, 17);
            }
        }
        if (i5 > 0) {
            textView.setMaxLines(1);
            charSequence = TextUtils.ellipsize(str, textView.getPaint(), (i - i3) - i5, TextUtils.TruncateAt.END);
        } else {
            charSequence = str;
        }
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) spannableStringBuilder);
        spannableStringBuilder3.append(charSequence);
        spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder3);
    }

    protected boolean f() {
        if (this.Y == 2) {
            return true;
        }
        return false;
    }

    public void g() {
        int i;
        float f;
        int i2;
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentsCommentGoodsViewModel.a(this.itemView.getContext())).h(aj.f23344a).j(false));
        this.Z = g;
        TextView textView = this.ac;
        if (g) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ab.getLayoutParams();
        if (this.Z) {
            f = 44.0f;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.leftMargin = ScreenUtil.dip2px(f);
        FlexibleIconView flexibleIconView = this.aa;
        if (this.Z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        flexibleIconView.setVisibility(i2);
        this.s.setOnClickListener(this.ae);
        CommentPostcard commentPostcard = this.e;
        if (commentPostcard != null && commentPostcard.isCateFirst()) {
            this.ad.setVisibility(0);
            String categoryName = this.e.getCategoryName();
            if (TextUtils.isEmpty(categoryName)) {
                categoryName = ImString.getString((int) R.string.app_timeline_comment_goods_header_tip);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ad, categoryName);
            return;
        }
        this.ad.setVisibility(8);
    }

    public void h() {
        if (this.e != null && al()) {
            this.aa.setText(ImString.get(R.string.app_timeline_icon_selected));
            this.aa.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24"));
            return;
        }
        this.aa.setText(ImString.get(R.string.app_timeline_icon_not_selected));
        this.aa.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E0E0E0"));
    }

    public void i(final CommentPostcard commentPostcard) {
        int i;
        long minPrice;
        if (commentPostcard == null) {
            return;
        }
        this.e = commentPostcard;
        if (!TextUtils.isEmpty(commentPostcard.getThumbUrl())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(commentPostcard.getThumbUrl()).build().into(this.t);
        }
        if (f()) {
            g();
            h();
        }
        String am = am(commentPostcard.getTagList());
        boolean z = true;
        if (f() && !TextUtils.isEmpty(am)) {
            this.U.setVisibility(0);
            this.T.setVisibility(8);
            this.X.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.U, am);
        } else if (commentPostcard.getLabels() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(commentPostcard.getLabels()) > 0) {
            this.X.setVisibility(0);
            this.U.setVisibility(8);
            this.T.setVisibility(8);
            this.X.removeAllViews();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(commentPostcard.getLabels());
            while (V.hasNext()) {
                TextView textView = new TextView(this.itemView.getContext());
                textView.setPadding(ScreenUtil.dip2px(2.0f), 0, ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(0.5f));
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, (String) V.next());
                textView.setGravity(17);
                textView.setTextSize(1, 12.0f);
                com.xunmeng.pinduoduo.social.common.util.al.a(this.itemView.getContext()).g(R.color.pdd_res_0x7f060234).c(R.color.pdd_res_0x7f060351).j(ScreenUtil.dip2px(2.0f)).q(textView);
                this.X.addView(textView);
            }
        } else {
            this.U.setVisibility(8);
            this.T.setVisibility(8);
            this.X.setVisibility(8);
        }
        if (this.T.getVisibility() != 0 && !f() && this.X.getVisibility() != 0) {
            this.Q.setMaxLines(3);
        } else {
            this.Q.setMaxLines(2);
        }
        if (!TextUtils.isEmpty(commentPostcard.getGoodsName())) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, commentPostcard) { // from class: com.xunmeng.pinduoduo.timeline.h.am
                private final ae b;
                private final CommentPostcard c;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.k(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = commentPostcard;
                }
            }).c(f23339a);
        }
        if (commentPostcard.getCouponPrice() <= 0) {
            z = false;
        }
        TextView textView2 = this.V;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView2.setVisibility(i);
        if (z) {
            minPrice = commentPostcard.getCouponPrice();
        } else {
            minPrice = commentPostcard.getMinPrice();
        }
        String regularFormatPrice = SourceReFormat.regularFormatPrice(minPrice);
        TextView textView3 = this.R;
        if (!TextUtils.isEmpty(commentPostcard.getGoodsReservation())) {
            regularFormatPrice = commentPostcard.getGoodsReservation();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, regularFormatPrice);
        if (!TextUtils.isEmpty(commentPostcard.getSalesTip())) {
            this.S.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.S, commentPostcard.getSalesTip());
        } else {
            this.S.setVisibility(8);
        }
        int parseColor = com.xunmeng.pinduoduo.util.an.parseColor("#8CE02E24");
        if (commentPostcard.getGoodsStatus() == 2) {
            this.P.setVisibility(0);
            this.P.setText(R.string.app_timeline_not_on_sale);
            this.Q.setTextColor(-10987173);
            this.R.setTextColor(parseColor);
            this.V.setTextColor(parseColor);
            this.W.setTextColor(parseColor);
        } else if (commentPostcard.getGoodsStatus() == 3) {
            this.P.setVisibility(0);
            this.P.setText(R.string.app_timeline_sold_out);
            this.Q.setTextColor(-10987173);
            this.R.setTextColor(parseColor);
            this.V.setTextColor(parseColor);
            this.W.setTextColor(parseColor);
        } else {
            this.P.setVisibility(8);
            this.Q.setTextColor(-15395562);
            int parseColor2 = com.xunmeng.pinduoduo.util.an.parseColor("#E02E24");
            this.R.setTextColor(parseColor2);
            this.V.setTextColor(parseColor2);
            this.W.setTextColor(parseColor2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(CommentPostcard commentPostcard) {
        an(this.Q, commentPostcard.getTagFactory(), commentPostcard.getGoodsName(), ScreenUtil.getDisplayWidth(this.itemView.getContext()) - q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean l(List list) {
        return Boolean.valueOf(list.contains(this.e));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(MutableLiveData mutableLiveData) {
        mutableLiveData.setValue(this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        if (this.Z) {
            ai();
        } else if (com.xunmeng.pinduoduo.util.aa.a()) {
        } else {
            RouterService.getInstance().builder(this.itemView.getContext(), this.e.getGoodsLinkUrl()).r();
        }
    }

    public ae(View view) {
        super(view);
        this.r = ScreenUtil.dip2px(2.0f);
        this.Y = 0;
        this.ae = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.h.ah

            /* renamed from: a  reason: collision with root package name */
            private final ae f23342a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23342a.o(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23342a = this;
            }
        };
        this.af = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.h.ai

            /* renamed from: a  reason: collision with root package name */
            private final ae f23343a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23343a.n(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23343a = this;
            }
        };
        this.ag = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.timeline.h.ae.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                List<CommentPostcard> n;
                List<CommentPostcard> b;
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                Fragment d = ae.this.d();
                if ((d instanceof MomentsCommentGoodsFragment) && (b = ((MomentsCommentGoodsFragment) d).b()) != null && b.contains(ae.this.e)) {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_comment_goods_selected_added_repeated));
                } else if ((d instanceof MomentsCommentGoodsSearchFragment) && (n = ((MomentsCommentGoodsSearchFragment) d).n()) != null && n.contains(ae.this.e)) {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_comment_goods_selected_added_repeated));
                } else if (ae.this.e.getGoodsStatus() != 2 && ae.this.e.getGoodsStatus() != 3) {
                    if (ae.this.e != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("comment_selected_goods", JSONFormatUtils.toJson(ae.this.e));
                            Message0 message0 = new Message0();
                            message0.name = "moments_comment_selected_postcard";
                            message0.payload = jSONObject;
                            MessageCenter.getInstance().send(message0);
                            EventTrackSafetyUtils.with(view2.getContext()).pageElSn(3664788).append("goods_id", ae.this.e.getGoodsId()).impr().track();
                        } catch (JSONException e) {
                            PLog.logI(ae.f23339a, e.getMessage(), "0");
                        }
                    }
                } else {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_comment_goods_sold_out_tip_not_on_sale_tip));
                }
            }
        };
        aj(view);
    }

    private String am(List<CommentPostcard.TextTag> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
            return ((CommentPostcard.TextTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getText();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            return ImString.getString(R.string.app_timeline_comment_goods_label2, ((CommentPostcard.TextTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getText(), ((CommentPostcard.TextTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).getText());
        }
        return com.pushsdk.a.d;
    }

    public static ae j(ViewGroup viewGroup) {
        return new ae(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c062f, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(5881538).append("goods_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(an.f23347a).j(com.pushsdk.a.d)).click().track();
        ah();
    }
}
