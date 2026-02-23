package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.CommentStatus;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsComment;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentLabel;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentResponse;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    GoodsViewModel f16252a;
    ICommentTrack b;
    Context c;
    ViewStub d;
    View e;
    NearbyViewWithText f;
    TextView g;
    TextView h;
    IconSVGView i;
    View j;
    public float k;
    private float o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private String x;
    private final List<String> y = new ArrayList(3);
    private final List<String> z = new ArrayList();

    private boolean A(com.xunmeng.pinduoduo.goods.model.m mVar) {
        GoodsCommentResponse goodsCommentResponse;
        if (mVar == null) {
            return false;
        }
        GoodsControl v = com.xunmeng.pinduoduo.goods.util.ab.v(mVar);
        if ((v == null || v.canShowCarouselReview()) && (goodsCommentResponse = mVar.x) != null) {
            int reviewNum = goodsCommentResponse.getReviewNum();
            List<GoodsComment> reviewInfoList = goodsCommentResponse.getReviewInfoList();
            List<GoodsCommentLabel> labels = goodsCommentResponse.getLabels();
            if (reviewNum < 30 || labels == null || com.xunmeng.pinduoduo.aop_defensor.l.u(labels) < 4 || reviewInfoList == null || reviewInfoList.isEmpty()) {
                return false;
            }
            String reviewNumStr = goodsCommentResponse.getReviewNumStr();
            if (TextUtils.isEmpty(reviewNumStr)) {
                reviewNumStr = SourceReFormat.normalReFormatSales(reviewNum);
                if (TextUtils.isEmpty(reviewNumStr)) {
                    return false;
                }
            }
            this.x = ImString.format(R.string.goods_detail_text_several_people_comments, reviewNumStr);
            this.y.clear();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(reviewInfoList);
            while (V.hasNext()) {
                String avatar = ((GoodsComment) V.next()).getAvatar();
                if (!TextUtils.isEmpty(avatar)) {
                    this.y.add(avatar);
                }
            }
            this.z.clear();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(labels);
            while (V2.hasNext()) {
                String text = ((GoodsCommentLabel) V2.next()).getText();
                if (!TextUtils.isEmpty(text)) {
                    this.z.add(text);
                }
            }
            return true;
        }
        return false;
    }

    private void B() {
        View inflate = this.d.inflate();
        this.e = inflate;
        NearbyViewWithText nearbyViewWithText = (NearbyViewWithText) inflate.findViewById(R.id.pdd_res_0x7f090300);
        this.f = nearbyViewWithText;
        nearbyViewWithText.q(20, 0, 0, true);
        this.f.p(251658240, this.q, -872415232, this.r);
        this.g = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09194c);
        this.h = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09194d);
        IconSVGView iconSVGView = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f091379);
        this.i = iconSVGView;
        iconSVGView.setSVG(58903, this.v, -1);
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f0904e5);
        this.j = findViewById;
        findViewById.setOnClickListener(this);
    }

    private void C(int i) {
        int i2;
        int i3 = this.w;
        int i4 = ((i - i3) - i3) - (this.u + this.s);
        int[] iArr = new int[1];
        int D = D(iArr, (int) com.xunmeng.pinduoduo.aop_defensor.h.b(this.g.getPaint(), this.x), (i4 - this.t) - com.xunmeng.pinduoduo.goods.util.ay.g(this.f), new SpannableStringBuilder(this.x), this.g, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (D > 0) {
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) - 1), D);
            spannableStringBuilder.append((CharSequence) a2);
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
            SpannableStringBuilder append = spannableStringBuilder.append(" ");
            int i5 = this.u;
            append.setSpan(new com.xunmeng.pinduoduo.goods.v.d(i5, i5, this.r, this.v, -1), m, m + 1, 33);
            i2 = ((int) com.xunmeng.pinduoduo.aop_defensor.h.b(this.h.getPaint(), a2)) + this.p;
        } else {
            i2 = 0;
        }
        D(iArr, i2, i4, spannableStringBuilder, this.h, true);
    }

    private int D(int[] iArr, int i, int i2, SpannableStringBuilder spannableStringBuilder, TextView textView, boolean z) {
        char c;
        TextView textView2;
        int i3;
        int i4;
        int i5;
        TextPaint textPaint;
        TextPaint paint = textView.getPaint();
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.h.b(paint, "…");
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.z);
        int i6 = 0;
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        int length = spannableStringBuilder.length();
        int i7 = b;
        int i8 = i;
        while (i7 < u) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z, i7);
            int b2 = (int) com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str);
            if (i7 == com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i6)) {
                i5 = 0;
            } else {
                i5 = this.p;
            }
            if (i5 + i8 + b2 > i2) {
                break;
            }
            if (i7 != com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i6)) {
                SpannableStringBuilder append = spannableStringBuilder.append(" ");
                int i9 = this.u;
                textPaint = paint;
                int i10 = length + 1;
                append.setSpan(new com.xunmeng.pinduoduo.goods.v.d(i9, i9, this.r, this.v, -1), length, i10, 33);
                i8 += this.p;
                length = i10;
            } else {
                textPaint = paint;
            }
            spannableStringBuilder.append((CharSequence) str);
            length += com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            i8 += b2;
            i7++;
            paint = textPaint;
            i6 = 0;
        }
        TextPaint textPaint2 = paint;
        if (i7 < u) {
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z, i7);
            if (z) {
                int i11 = i7 + 1;
                if (i7 != com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)) {
                    SpannableStringBuilder append2 = spannableStringBuilder.append(" ");
                    int i12 = this.u;
                    append2.setSpan(new com.xunmeng.pinduoduo.goods.v.d(i12, i12, this.r, this.v, -1), length, length + 1, 33);
                }
                spannableStringBuilder.append((CharSequence) str2);
                i7 = i11;
                i3 = 0;
            } else {
                int i13 = i2 - i8;
                if (i7 == com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)) {
                    i4 = 0;
                } else {
                    i4 = this.p;
                }
                i3 = textPaint2.breakText(str2, true, i13 - i4, null);
                if (i3 > 0) {
                    int i14 = i7 + 1;
                    if (i7 != com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)) {
                        SpannableStringBuilder append3 = spannableStringBuilder.append(" ");
                        int i15 = this.u;
                        append3.setSpan(new com.xunmeng.pinduoduo.goods.v.d(i15, i15, this.r, this.v, -1), length, length + 1, 33);
                    }
                    c = 0;
                    spannableStringBuilder.append(com.xunmeng.pinduoduo.aop_defensor.i.b(str2, 0, i3));
                    i7 = i14;
                    textView2 = textView;
                }
            }
            c = 0;
            textView2 = textView;
        } else {
            c = 0;
            textView2 = textView;
            i3 = 0;
        }
        com.xunmeng.pinduoduo.goods.util.ay.t(textView2, spannableStringBuilder);
        iArr[c] = i7;
        return i3;
    }

    private void F() {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.c).b(5716989).h("exps", n().getExtraParams()).o().p();
    }

    public void m() {
        View view = this.e;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    ICommentTrack n() {
        if (this.b == null) {
            this.b = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        }
        return this.b;
    }

    public a(ProductDetailFragment productDetailFragment, ViewStub viewStub) {
        this.f16252a = GoodsViewModel.from(productDetailFragment);
        if (productDetailFragment != null) {
            this.c = productDetailFragment.getContext();
        }
        this.d = viewStub;
    }

    private void E() {
        float displayDensity = ScreenUtil.getDisplayDensity();
        if (Float.compare(this.o, displayDensity) == 0) {
            return;
        }
        this.o = displayDensity;
        this.q = ScreenUtil.dip2px(0.5f);
        this.r = ScreenUtil.dip2px(1.0f);
        int dip2px = ScreenUtil.dip2px(5.0f);
        this.s = dip2px;
        int i = this.r;
        int i2 = dip2px + i;
        this.t = i2;
        int i3 = i2 + i + i;
        this.u = i3;
        this.v = dip2px + dip2px;
        this.w = i2 + i2;
        this.p = i + i3 + i3;
    }

    public void l(com.xunmeng.pinduoduo.goods.model.m mVar, int i) {
        if (A(mVar) && i > 0) {
            E();
            if (this.d.getParent() != null) {
                B();
            }
            com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 0);
            com.xunmeng.pinduoduo.goods.utils.b.e(this.e, this.k);
            this.f.n(this.y, null, false);
            C(i);
            F();
            return;
        }
        m();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FP", "0");
        GoodsViewModel goodsViewModel = this.f16252a;
        if (goodsViewModel != null) {
            goodsViewModel.getCommentStatusData().c(new CommentStatus(null));
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073FW", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.BannerCommentRec#click", "mViewModel is null");
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.c).b(5716989).h("exps", n().getExtraParams()).n().p();
    }
}
