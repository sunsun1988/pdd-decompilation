package com.xunmeng.pinduoduo.goods.holder;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.dynamic.section.mall.MallTagCloudLayout;
import com.xunmeng.pinduoduo.goods.entity.CommentStatus;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsComment;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentLabel;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentResponse;
import com.xunmeng.pinduoduo.goods.entity.comment.ReviewSummary;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.widget.HorizontalRecyclerView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ae extends av implements View.OnClickListener, MessageReceiver, c, com.xunmeng.pinduoduo.goods.holder.c.a, com.xunmeng.pinduoduo.goods.z.j, TagCloudLayout.TagItemClickListener {
    public static com.android.efix.a b;
    private TextView A;
    private TextView B;
    private TextView C;
    private View D;
    private View E;
    private ReviewSummary F;
    private final com.xunmeng.pinduoduo.goods.b.e G;
    private String H;
    private boolean[] I;
    private final ProductDetailFragment J;
    private final GoodsViewModel K;
    private IconSVGView L;
    private ICommentTrack M;
    private GoodsComment N;
    private GoodsComment O;
    private TextView P;
    private TextView Q;
    private int R;
    private ImageView S;
    private ImageView T;
    private ImageView U;
    private ImageView V;
    private ImageView W;
    private ImageView X;
    private com.xunmeng.pinduoduo.goods.dynamic.section.f Y;
    private boolean Z;
    private final int aa;
    private final int ab;
    private final int ac;
    private final int ad;
    private final int ae;
    private final int af;
    private int ag;
    private final int ah;
    private int ai;
    private TextView e;
    private View f;
    private TextView g;
    private View h;
    private TextView i;
    private View j;
    private View p;
    private NearbyViewWithText q;
    private NearbyViewWithText r;
    private TextView s;
    private TextView t;
    private TextView u;
    private TextView v;
    private HorizontalRecyclerView w;
    private MallTagCloudLayout x;
    private LinearLayout y;
    private View z;

    private void aj() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7640).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.aB()) {
            com.xunmeng.pinduoduo.goods.dynamic.section.f fVar = new com.xunmeng.pinduoduo.goods.dynamic.section.f((ConstraintLayout) this.itemView.findViewById(R.id.pdd_res_0x7f09120f), true);
            this.Y = fVar;
            fVar.o(false);
        }
        this.e = (TextView) this.itemView.findViewById(R.id.tv_title);
        this.f = this.itemView.findViewById(R.id.pdd_res_0x7f091829);
        this.g = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091b3c);
        this.h = this.itemView.findViewById(R.id.pdd_res_0x7f09074c);
        this.i = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09196b);
        this.j = this.itemView.findViewById(R.id.pdd_res_0x7f090e23);
        this.p = this.itemView.findViewById(R.id.pdd_res_0x7f090e24);
        this.q = (NearbyViewWithText) this.itemView.findViewById(R.id.pdd_res_0x7f090c64);
        this.r = (NearbyViewWithText) this.itemView.findViewById(R.id.pdd_res_0x7f090c65);
        this.q.q(24, 0, 0, false);
        this.r.q(24, 0, 0, false);
        this.s = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091c40);
        this.t = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091c41);
        this.u = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0917ac);
        this.v = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0917ad);
        this.P = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091c42);
        this.Q = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091c43);
        HorizontalRecyclerView horizontalRecyclerView = (HorizontalRecyclerView) this.itemView.findViewById(R.id.pdd_res_0x7f09089e);
        this.w = horizontalRecyclerView;
        horizontalRecyclerView.setItemAnimator(null);
        this.x = (MallTagCloudLayout) this.itemView.findViewById(R.id.pdd_res_0x7f09162e);
        this.y = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090e22);
        this.L = (IconSVGView) this.itemView.findViewById(R.id.pdd_res_0x7f091379);
        this.W = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090a3e);
        this.X = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090a3f);
        this.S = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090bb4);
        this.T = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090bb5);
        this.U = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090b58);
        this.V = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090b59);
        this.y.setOnClickListener(this);
        this.D = this.itemView.findViewById(R.id.pdd_res_0x7f09014a);
        this.E = this.itemView.findViewById(R.id.pdd_res_0x7f090149);
        this.L.setTextColor(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f0602e0));
        this.ag = ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(63.0f);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.e);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 42.0f, this.y);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.i);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.P);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.Q);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.s);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.t);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.u);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.v);
        com.xunmeng.pinduoduo.goods.service.a.a.e(0.0f, 4.0f, 0.0f, 4.0f, this.x);
    }

    private boolean ak(GoodsCommentResponse goodsCommentResponse) {
        int i;
        int i2;
        float f;
        float f2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsCommentResponse}, this, b, false, 7651);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.x != null && goodsCommentResponse != null && goodsCommentResponse.getLabels() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(goodsCommentResponse.getLabels()) >= 2) {
            ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            } else {
                i = 0;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                i2 = ScreenUtil.getFullScreenWidth(com.xunmeng.pinduoduo.goods.util.n.c(this.x.getContext()));
            } else {
                i2 = 0;
            }
            float f3 = i2 - i;
            float f4 = com.xunmeng.pinduoduo.goods.utils.a.l;
            float f5 = 0.0f;
            if (goodsCommentResponse.getLabels() != null) {
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(goodsCommentResponse.getLabels());
                float f6 = 0.0f;
                for (int i3 = 0; i3 < u && f5 < f3; i3++) {
                    if (i3 != 0) {
                        f5 += f4;
                    }
                    f6 = f5;
                    GoodsCommentLabel goodsCommentLabel = (GoodsCommentLabel) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsCommentResponse.getLabels(), i3);
                    if (goodsCommentLabel != null) {
                        if (goodsCommentLabel.getView() != null && goodsCommentLabel.getView().getIconFont() != 0) {
                            f2 = ScreenUtil.dip2px(13.5f) + com.xunmeng.pinduoduo.goods.utils.a.e + com.xunmeng.pinduoduo.goods.utils.a.i + f6;
                        } else {
                            f2 = f6;
                        }
                        if (!TextUtils.isEmpty(goodsCommentLabel.getText())) {
                            FlexibleTextView flexibleTextView = new FlexibleTextView(this.x.getContext());
                            flexibleTextView.setTextSize(1, 15.0f);
                            f2 += flexibleTextView.getPaint().measureText(goodsCommentLabel.getText());
                        }
                        f5 = f2 + com.xunmeng.pinduoduo.goods.utils.a.r;
                    } else {
                        f5 = f6;
                    }
                }
                f = f5;
                f5 = f6;
            } else {
                f = 0.0f;
            }
            if (f5 < f3 && f > f3) {
                return true;
            }
        }
        return false;
    }

    private void al(GoodsCommentResponse goodsCommentResponse) {
        HorizontalRecyclerView horizontalRecyclerView;
        if (!com.android.efix.d.c(new Object[]{goodsCommentResponse}, this, b, false, 7653).f1422a && (horizontalRecyclerView = this.w) != null && goodsCommentResponse != null) {
            horizontalRecyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
            this.w.setAdapter(new com.xunmeng.pinduoduo.goods.b.f(goodsCommentResponse, this.K));
            this.w.setOverScrollMode(2);
            for (int i = 0; i < this.w.getItemDecorationCount(); i++) {
                this.w.removeItemDecorationAt(i);
            }
            this.w.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.goods.holder.ae.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15902a;

                @Override // android.support.v7.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                    if (com.android.efix.d.c(new Object[]{rect, view, recyclerView, state}, this, f15902a, false, 7618).f1422a) {
                        return;
                    }
                    if (recyclerView.getChildAdapterPosition(view) > 0) {
                        rect.left = com.xunmeng.pinduoduo.goods.utils.a.l;
                    } else {
                        rect.left = 0;
                    }
                }
            });
        }
    }

    private void am(GoodsComment goodsComment, NearbyViewWithText nearbyViewWithText, TextView textView, TextView textView2, TextView textView3, ImageView imageView, ImageView imageView2, ImageView imageView3, boolean z) {
        if (!com.android.efix.d.c(new Object[]{goodsComment, nearbyViewWithText, textView, textView2, textView3, imageView, imageView2, imageView3, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7656).f1422a && goodsComment != null && nearbyViewWithText != null && textView != null && textView2 != null && textView3 != null) {
            int i = this.ag;
            int b2 = com.xunmeng.pinduoduo.util.r.b(goodsComment.getOrderNumTextColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#9C9C9C"));
            if (com.xunmeng.pinduoduo.goods.util.j.bO() && !TextUtils.isEmpty(goodsComment.getPositiveReviewText())) {
                textView3.setVisibility(0);
                an(textView3, goodsComment, b2);
                i -= ay.c(textView3);
            } else if (!TextUtils.isEmpty(goodsComment.getOrderNumText())) {
                textView3.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, goodsComment.getOrderNumText());
                textView3.setTextColor(b2);
                i = (int) ((i - textView3.getPaint().measureText(goodsComment.getOrderNumText())) - ScreenUtil.dip2px(12.0f));
            } else {
                textView3.setVisibility(8);
            }
            int i2 = i;
            if (com.xunmeng.pinduoduo.goods.util.j.bF()) {
                i2 -= ap(goodsComment.isCommonTag(), imageView, goodsComment.getCommonTagUrl(), this.aa, this.ab);
            }
            int ap = (i2 - ap(goodsComment.isPxqTag(), imageView2, goodsComment.getPxqTagUrl(), this.ac, this.ad)) - ap(goodsComment.isMyReview(), imageView3, goodsComment.getMyReviewTagUrl(), this.ae, this.af);
            nearbyViewWithText.o(Collections.singletonList(goodsComment.getAvatar()), null);
            if (z) {
                com.xunmeng.pinduoduo.goods.utils.b.v(textView, 14);
                com.xunmeng.pinduoduo.goods.utils.b.u(textView, com.xunmeng.pinduoduo.aop_defensor.h.a("#58595B"));
                com.xunmeng.pinduoduo.goods.utils.b.u(textView2, com.xunmeng.pinduoduo.aop_defensor.h.a("#151516"));
            }
            if (ap <= 0) {
                ap = ScreenUtil.dip2px(200.0f);
            }
            textView.setMaxWidth(ap);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, StringUtil.opt(goodsComment.getName(), ImString.getString((int) R.string.goods_detail_comment_nick_constant)));
            com.xunmeng.pinduoduo.rich.g.a(ao(goodsComment.getComment())).c().q(textView2);
        }
    }

    private void an(TextView textView, GoodsComment goodsComment, int i) {
        String str;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{textView, goodsComment, new Integer(i)}, this, b, false, 7660).f1422a) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!TextUtils.isEmpty(goodsComment.getOrderNumText())) {
            spannableStringBuilder.append((CharSequence) goodsComment.getOrderNumText());
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(com.xunmeng.pinduoduo.goods.utils.a.p), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").setSpan(new com.xunmeng.pinduoduo.widget.o(com.xunmeng.pinduoduo.goods.utils.a.g), spannableStringBuilder.length(), spannableStringBuilder.length(), 33);
            int length = spannableStringBuilder.length();
            if (goodsComment.getOrderNumTextColor() != null) {
                str = "#EC827C";
            } else {
                str = "#9C9C9C";
            }
            spannableStringBuilder.append((CharSequence) " ").setSpan(new com.xunmeng.pinduoduo.goods.v.d(0, 0, com.xunmeng.pinduoduo.goods.utils.a.c, com.xunmeng.pinduoduo.goods.utils.a.n, com.xunmeng.pinduoduo.aop_defensor.h.a(str)), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").setSpan(new com.xunmeng.pinduoduo.widget.o(com.xunmeng.pinduoduo.goods.utils.a.g), spannableStringBuilder.length(), spannableStringBuilder.length(), 33);
            i2 = spannableStringBuilder.length();
        }
        spannableStringBuilder.append((CharSequence) goodsComment.getPositiveReviewText());
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), i2, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(com.xunmeng.pinduoduo.goods.utils.a.p), i2, spannableStringBuilder.length(), 33);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
    }

    private String ao(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 7663);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        if (!str.contains("\n")) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        int i = -1;
        for (int i2 = 0; i2 < m; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\n') {
                i = i2;
            } else if (i > 0) {
                sb.append(' ');
                sb.append(charAt);
                i = -1;
            } else {
                sb.append(charAt);
            }
        }
        if (i > 0) {
            sb.append(' ');
        }
        return sb.toString();
    }

    private int ap(boolean z, ImageView imageView, String str, int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), imageView, str, new Integer(i), new Integer(i2)}, this, b, false, 7679);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!com.xunmeng.pinduoduo.goods.service.a.a.f16158a && z && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            GlideUtils.with(this.itemView.getContext()).load(str).asBitmap().override(i, i2).build().into(imageView);
            return i + this.ah;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        return 0;
    }

    public static boolean c(com.xunmeng.pinduoduo.goods.model.m mVar) {
        GoodsCommentResponse goodsCommentResponse;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar}, null, b, true, 7674);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (mVar == null || (goodsCommentResponse = mVar.x) == null) {
            return false;
        }
        List<GoodsComment> reviewInfoList = goodsCommentResponse.getReviewInfoList();
        CollectionUtils.removeNull(reviewInfoList);
        return (TextUtils.isEmpty(goodsCommentResponse.getReviewNumText()) || reviewInfoList == null || reviewInfoList.isEmpty()) ? false : true;
    }

    @Override // com.xunmeng.pinduoduo.goods.z.j
    public List<String> a(com.xunmeng.pinduoduo.goods.model.m mVar) {
        List<GoodsCommentLabel> b2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar}, this, b, false, 7676);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.x == null || (b2 = this.G.b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b2);
        while (V.hasNext()) {
            arrayList.add(((GoodsCommentLabel) V.next()).getId());
        }
        int layoutChildCount = this.x.getLayoutChildCount();
        if (layoutChildCount <= 0 || layoutChildCount > com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)) {
            return null;
        }
        for (int i = 0; i < layoutChildCount; i++) {
            arrayList2.add((String) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i));
        }
        return arrayList2;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        if (com.android.efix.d.c(new Object[]{mVar, productDetailFragment, new Integer(i)}, this, b, false, 7682).f1422a) {
            return;
        }
        d.a(this, mVar, productDetailFragment, i);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c.a
    public void onCleared() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7639).f1422a) {
            return;
        }
        MessageCenter.getInstance().unregister(this, "msg_comment_anonymous_change");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 7666).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073BD", "0");
        if (view.getTag() == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073C6", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.ProductDetailCommentsHolder#click", "tag is null");
            return;
        }
        GoodsViewModel goodsViewModel = this.K;
        String str = null;
        if (goodsViewModel != null) {
            goodsViewModel.getCommentStatusData().c(new CommentStatus(null));
        }
        ICommentTrack iCommentTrack = this.M;
        if (iCommentTrack != null) {
            str = iCommentTrack.getExtraParams();
        }
        HashMap hashMap = new HashMap(16);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "98777");
        if (view == this.y) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_element", "comment_btn");
        }
        ProductDetailFragment productDetailFragment = this.J;
        if (productDetailFragment != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "has_local_group", String.valueOf(productDetailFragment.getHasLocalGroup()));
        }
        if (str != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exps", str);
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.a(view.getContext(), EventStat.Event.GOODS_COMMENT_CLICK, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
    public void onItemClick(int i) {
        String extraParams;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 7671).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Object item = this.G.getItem(i);
        Context context = this.itemView.getContext();
        if (context != null && (item instanceof GoodsCommentLabel) && !TextUtils.isEmpty(this.H)) {
            GoodsCommentLabel goodsCommentLabel = (GoodsCommentLabel) item;
            String id = goodsCommentLabel.getId();
            GoodsViewModel goodsViewModel = this.K;
            if (goodsViewModel != null) {
                goodsViewModel.getCommentStatusData().c(new CommentStatus(id));
            }
            ICommentTrack iCommentTrack = this.M;
            if (iCommentTrack == null) {
                extraParams = null;
            } else {
                extraParams = iCommentTrack.getExtraParams();
            }
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).n().b(296986).h("tag_id", goodsCommentLabel.getId()).h("exps", extraParams).p();
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (!com.android.efix.d.c(new Object[]{message0}, this, b, false, 7638).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.R("msg_comment_anonymous_change", message0.name)) {
            try {
                String str = (String) message0.payload.get("review_id");
                String str2 = (String) message0.payload.get("name");
                String str3 = (String) message0.payload.get("avatar");
                GoodsComment goodsComment = this.N;
                if (goodsComment != null && TextUtils.equals(goodsComment.getReviewId(), str)) {
                    this.N.setName(str2);
                    this.N.setAvatar(str3);
                    am(this.N, this.q, this.s, this.u, this.P, this.W, this.S, this.U, this.Z);
                } else {
                    GoodsComment goodsComment2 = this.O;
                    if (goodsComment2 != null && TextUtils.equals(goodsComment2.getReviewId(), str)) {
                        this.O.setName(str2);
                        this.O.setAvatar(str3);
                        am(this.O, this.r, this.t, this.v, this.Q, this.X, this.T, this.V, this.Z);
                    }
                }
            } catch (JSONException e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.ProductDetailCommentsHolder#onReceive", e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        if (com.android.efix.d.c(new Object[]{itemFlex}, this, b, false, 7683).f1422a) {
            return;
        }
        d.c(this, itemFlex);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        ReviewSummary reviewSummary = this.F;
        if (reviewSummary != null && reviewSummary.foldStat) {
            this.F.foldStat = false;
            com.xunmeng.pinduoduo.goods.utils.b.j(this.z, 8);
            com.xunmeng.pinduoduo.goods.utils.b.x(this.C, Integer.MAX_VALUE);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        boolean z;
        boolean z2;
        int i;
        View view;
        if (com.android.efix.d.c(new Object[]{mVar, productDetailFragment}, this, b, false, 7642).f1422a || mVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.goods.dynamic.section.f fVar = this.Y;
        if (fVar != null) {
            fVar.onBind(mVar, productDetailFragment);
        }
        GoodsCommentResponse goodsCommentResponse = mVar.x;
        GoodsResponse d = mVar.d();
        if (c(mVar)) {
            n();
            if (goodsCommentResponse.getMergeReviewWithOuterReview() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (d != null) {
                this.H = d.getGoods_id();
            }
            ReviewSummary reviewSummary = goodsCommentResponse.getReviewSummary();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.D, 8);
            if (com.xunmeng.pinduoduo.goods.a.b.k() && reviewSummary != null) {
                if (reviewSummary.d) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 8);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.D, 0);
                    view = this.D;
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.D, 8);
                    view = this.E;
                }
                this.z = view.findViewById(R.id.pdd_res_0x7f090e2f);
                this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f09014d);
                this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f09014c);
                this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f09014b);
                this.z.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.holder.af

                    /* renamed from: a  reason: collision with root package name */
                    private final ae f15903a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f15903a.d(view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15903a = this;
                    }
                });
                this.F = reviewSummary;
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, reviewSummary.f15802a);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, reviewSummary.b);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, reviewSummary.c);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.z, 0);
                this.C.setEllipsize(null);
                if (reviewSummary.foldStat) {
                    com.xunmeng.pinduoduo.goods.util.ae.m(this.C, this.z, null, reviewSummary.e);
                } else {
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.z, 8);
                    com.xunmeng.pinduoduo.goods.utils.b.x(this.C, Integer.MAX_VALUE);
                }
            }
            this.i.setVisibility(0);
            this.itemView.setTag(this.H);
            this.y.setTag(this.H);
            if (z && !TextUtils.isEmpty(goodsCommentResponse.getOuterPositiveReviewMergeNumText())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, goodsCommentResponse.getOuterPositiveReviewMergeNumText());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, goodsCommentResponse.getReviewNumText());
            }
            List<com.xunmeng.pinduoduo.goods.entity.l> ad = mVar.ad();
            if (com.xunmeng.pinduoduo.goods.a.b.j() && ad != null && com.xunmeng.pinduoduo.aop_defensor.l.u(ad) > 0) {
                int displayWidth = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(224.0f);
                CharSequence h = com.xunmeng.pinduoduo.goods.util.ae.h(this.g, ad, 13, false, com.xunmeng.pinduoduo.goods.utils.a.d);
                com.xunmeng.pinduoduo.goods.utils.b.q(this.g, h);
                float c = com.xunmeng.pinduoduo.goods.util.ae.c(this.g);
                float f = com.xunmeng.pinduoduo.goods.utils.a.o;
                int i2 = 0;
                while (true) {
                    if (c + f > displayWidth) {
                        int i3 = i2 + 1;
                        i = 3;
                        float f2 = f;
                        CharSequence i4 = com.xunmeng.pinduoduo.goods.util.ae.i(this.g, ad, 13, false, i3 + 2, i3);
                        com.xunmeng.pinduoduo.goods.utils.b.q(this.g, i4);
                        float c2 = com.xunmeng.pinduoduo.goods.util.ae.c(this.g);
                        if (i3 > 3) {
                            i2 = i3;
                            h = i4;
                            break;
                        }
                        f = f2;
                        i2 = i3;
                        h = i4;
                        c = c2;
                    } else {
                        i = 3;
                        break;
                    }
                }
                if (i2 > i) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
                    this.g.setVisibility(8);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
                    this.g.setVisibility(0);
                    com.xunmeng.pinduoduo.goods.utils.b.q(this.g, h);
                }
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
                this.g.setVisibility(8);
            }
            List<GoodsComment> reviewInfoList = goodsCommentResponse.getReviewInfoList();
            CollectionUtils.removeNull(reviewInfoList);
            if (reviewInfoList != null && !reviewInfoList.isEmpty()) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
                if (com.xunmeng.pinduoduo.goods.util.j.bp()) {
                    this.Z = goodsCommentResponse.isEnableReviewNewStyle();
                }
                GoodsComment goodsComment = (GoodsComment) com.xunmeng.pinduoduo.aop_defensor.l.y(reviewInfoList, 0);
                this.N = goodsComment;
                am(goodsComment, this.q, this.s, this.u, this.P, this.W, this.S, this.U, this.Z);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(reviewInfoList) < 2) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 8);
                } else {
                    if (this.p.getVisibility() == 8) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
                    }
                    GoodsComment goodsComment2 = (GoodsComment) com.xunmeng.pinduoduo.aop_defensor.l.y(reviewInfoList, 1);
                    this.O = goodsComment2;
                    am(goodsComment2, this.r, this.t, this.v, this.Q, this.X, this.T, this.V, this.Z);
                }
                if (com.xunmeng.pinduoduo.goods.util.j.cC() && ak(goodsCommentResponse) && com.xunmeng.pinduoduo.goods.util.j.cD()) {
                    al(goodsCommentResponse);
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.w, 0);
                    z2 = true;
                } else {
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.w, 8);
                    z2 = false;
                }
                if (!z2 && this.G.a(goodsCommentResponse, z)) {
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.x, 0);
                } else {
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.x, 8);
                }
                ay.j(this.itemView, goodsCommentResponse.getContentDescription());
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
            return;
        }
        m();
    }

    public ae(ProductDetailFragment productDetailFragment, View view) {
        super(view);
        this.H = com.pushsdk.a.d;
        this.I = new boolean[]{false, false};
        this.R = 4;
        this.aa = ScreenUtil.dip2px(44.0f);
        this.ab = ScreenUtil.dip2px(17.0f);
        this.ac = ScreenUtil.dip2px(70.0f);
        this.ad = ScreenUtil.dip2px(17.0f);
        this.ae = ScreenUtil.dip2px(57.0f);
        this.af = ScreenUtil.dip2px(17.0f);
        this.ag = 0;
        this.ah = ScreenUtil.dip2px(4.0f);
        this.ai = ScreenUtil.dip2px(24.0f);
        aj();
        this.J = productDetailFragment;
        GoodsViewModel from = GoodsViewModel.from(productDetailFragment);
        this.K = from;
        view.setOnClickListener(this);
        com.xunmeng.pinduoduo.goods.b.e eVar = new com.xunmeng.pinduoduo.goods.b.e(view.getContext());
        this.G = eVar;
        MallTagCloudLayout mallTagCloudLayout = this.x;
        if (mallTagCloudLayout != null) {
            mallTagCloudLayout.setScene("GOODS");
            this.x.setAdapter(eVar);
            this.x.setItemClickListener(this);
            this.x.setMaxLines(1);
        }
        this.M = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        if (from != null) {
            from.setCommentLabelList(this);
            from.putMessageRecycler(this);
        }
        MessageCenter.getInstance().register(this, "msg_comment_anonymous_change");
    }
}
