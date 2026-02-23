package com.xunmeng.pinduoduo.search.holder.header;

import android.graphics.Bitmap;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.MallHeaderTagManager;
import com.xunmeng.pinduoduo.search.entity.header.SearchStarMallAds;
import com.xunmeng.pinduoduo.search.entity.q;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n extends RecyclerView.ViewHolder implements com.xunmeng.pinduoduo.search.holder.e, com.xunmeng.pinduoduo.search.k.d, com.xunmeng.pinduoduo.search.k.e {
    private static int m;
    public SearchStarMallAds.MallEntity c;
    public Runnable d;
    public String e;
    private final int[] n;
    private final ImageView o;
    private final RoundedImageView p;
    private final TextView q;
    private final LinearLayout r;
    private final LinearLayout s;
    private final int t;
    private TextPaint u;
    private final View v;
    private View w;
    private com.xunmeng.pinduoduo.search.holder.header.a.a x;
    private View.OnClickListener y;

    @Override // com.xunmeng.pinduoduo.search.holder.e
    public void a() {
        this.x.e();
    }

    @Override // com.xunmeng.pinduoduo.search.holder.e
    public void b() {
        this.x.d();
    }

    public void j(MallHeaderTagManager mallHeaderTagManager, SearchStarMallAds.MallEntity mallEntity, String str, int i) {
        String hint;
        this.e = str;
        if (mallEntity == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        if (mallEntity.getIsNewData() && mallEntity.equals(this.c)) {
            mallEntity.setLongTxt(this.c.isLongTxt());
            this.c.refreshBannerItemTrackStatus();
            mallEntity.setIsNewData(false);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.v.getLayoutParams();
        marginLayoutParams.topMargin = i + com.xunmeng.pinduoduo.app_search_common.b.a.s;
        this.v.setLayoutParams(marginLayoutParams);
        if (mallEntity.equals(this.c)) {
            if (mallEntity.isNeedForceRefresh()) {
                mallEntity.setNeedForceRefresh(false);
                z(mallEntity);
                return;
            }
            return;
        }
        String mallLogo = mallEntity.getMallLogo();
        if (mallLogo != null) {
            GlideUtils.with(this.itemView.getContext()).load(mallLogo).build().into(this.o);
        }
        if (this.p != null) {
            if (mallEntity.getMainImageWidth() > 0 && mallEntity.getMainImageHeight() > 0) {
                this.p.getLayoutParams().height = (int) (((mallEntity.getMainImageHeight() * 1.0f) / mallEntity.getMainImageWidth()) * this.t);
            } else {
                this.p.getLayoutParams().height = ScreenUtil.dip2px(137.0f);
            }
            this.p.setVisibility(0);
            this.p.invalidate();
            String mainImageUrl = mallEntity.getMainImageUrl();
            if (!this.x.a(mallEntity.getBannerItems(), this.p.getLayoutParams().height)) {
                GlideUtils.with(this.itemView.getContext()).load(mainImageUrl).build().into(this.p);
            } else {
                this.p.setVisibility(4);
            }
            if (mainImageUrl != null) {
                GlideUtils.with(this.itemView.getContext()).load(mainImageUrl).asBitmap().centerCrop().build().imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).gaussRadius(50).gaussSigma(CommandConfig.VIDEO_DUMP).into(new EmptyTarget<Bitmap>() { // from class: com.xunmeng.pinduoduo.search.holder.header.n.2
                    @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                    /* renamed from: b */
                    public void onResourceReady(Bitmap bitmap) {
                        n.this.itemView.setBackgroundDrawable(new com.xunmeng.pinduoduo.search.decoration.a(bitmap).b(n.this.itemView.getWidth(), n.this.itemView.getHeight()));
                    }
                });
            }
        }
        if (mallEntity.getHint() == null) {
            hint = ImString.get(R.string.app_search_super_star_mall_enter_forward);
        } else {
            hint = mallEntity.getHint();
        }
        TextView textView = this.q;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, hint);
        }
        float f = 0.0f;
        TextPaint textPaint = this.u;
        if (textPaint != null) {
            f = textPaint.measureText(hint);
        }
        mallHeaderTagManager.a(this);
        mallHeaderTagManager.e(this.s, (int) (m - f), mallEntity.getMallSummaryList(), com.xunmeng.pinduoduo.app_search_common.b.a.g, true);
        this.c = mallEntity;
        z(mallEntity);
    }

    @Override // com.xunmeng.pinduoduo.search.k.d
    public int[] k(int i) {
        this.n[0] = (this.itemView.getMeasuredHeight() - this.itemView.getPaddingTop()) - ScreenUtil.dip2px(20.0f);
        this.n[1] = this.r.getMeasuredHeight() + i;
        return this.n;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        this.x.e();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        this.x.c();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        this.x.c();
    }

    private n(View view) {
        super(view);
        this.n = new int[2];
        this.y = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.holder.header.n.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ForwardProps forwardProps;
                String str;
                if (n.this.c != null && !TextUtils.isEmpty(n.this.c.getMallId())) {
                    String pddRoute = n.this.c.getPddRoute();
                    if (!TextUtils.isEmpty(pddRoute)) {
                        String str2 = "?";
                        if (pddRoute.contains("?")) {
                            str2 = "&";
                        }
                        String concat = pddRoute.concat(str2).concat("page_from=").concat("23").concat("&_x_query=").concat(n.this.e);
                        if (!TextUtils.isEmpty(n.this.e)) {
                            concat = concat.concat("&query=").concat(n.this.e);
                        }
                        forwardProps = RouterService.getInstance().url2ForwardProps(concat);
                    } else {
                        ForwardProps forwardProps2 = new ForwardProps(PageUrlJoint.mall("pdd_mall", n.this.c.getMallId()));
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("mall_id", n.this.c.getMallId());
                            jSONObject.put("page_from", "23");
                            if (!TextUtils.isEmpty(n.this.e)) {
                                jSONObject.put("query", n.this.e);
                            }
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                        forwardProps2.setType("pdd_mall");
                        forwardProps2.setProps(jSONObject.toString());
                        forwardProps = forwardProps2;
                    }
                    Map<String, String> map = null;
                    if (n.this.c != null) {
                        map = NewEventTrackerUtils.getPageMap("ad_mall", null);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_el_sn", "99579");
                        NewEventTrackerUtils.appendTrans(map, "ad", n.this.c.getLogMap());
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "mall_id", String.valueOf(n.this.c.getMallId()));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "mall_brand_site", n.this.c.getMallBrandSite());
                        if (n.this.c.isLongTxt()) {
                            str = "1";
                        } else {
                            str = "0";
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "mallname_overlength", str);
                        EventTrackSafetyUtils.trackEvent(view2.getContext(), EventStat.Event.SEARCH_MALL_ADS_CLICK, map);
                    }
                    if (n.this.d != null) {
                        n.this.d.run();
                    }
                    com.xunmeng.pinduoduo.search.s.j.c(view2.getContext(), forwardProps, map);
                }
            }
        };
        this.o = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b31);
        this.s = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ed2);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091978);
        this.q = textView;
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b2b);
        this.p = roundedImageView;
        this.r = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ecc);
        this.v = view.findViewById(R.id.pdd_res_0x7f0915d2);
        this.w = view.findViewById(R.id.pdd_res_0x7f090366);
        if (textView != null) {
            this.u = textView.getPaint();
        }
        int displayWidth = ScreenUtil.getDisplayWidth(view.getContext());
        view.setOnClickListener(this.y);
        if (m == 0) {
            m = displayWidth - (((com.xunmeng.pinduoduo.app_search_common.b.a.m + com.xunmeng.pinduoduo.app_search_common.b.a.I) + com.xunmeng.pinduoduo.app_search_common.b.a.I) + com.xunmeng.pinduoduo.app_search_common.b.a.r);
        }
        if (roundedImageView != null) {
            int paddingLeft = ((displayWidth - roundedImageView.getPaddingLeft()) - roundedImageView.getPaddingRight()) - com.xunmeng.pinduoduo.search.d.b.al;
            this.t = paddingLeft;
            this.x = new com.xunmeng.pinduoduo.search.holder.header.a.a((ViewStub) view.findViewById(R.id.pdd_res_0x7f091e66), paddingLeft, true);
            return;
        }
        this.t = displayWidth;
    }

    private void A(View view, final q qVar, final SearchStarMallAds.MallEntity mallEntity, final int i) {
        SimpleHolder simpleHolder;
        Object tag = view.getTag(R.id.pdd_res_0x7f09161e);
        if (tag instanceof SimpleHolder) {
            simpleHolder = (SimpleHolder) tag;
        } else {
            simpleHolder = new SimpleHolder(view);
            view.setTag(R.id.pdd_res_0x7f09161e, simpleHolder);
        }
        String formatPrice = SourceReFormat.formatPrice(qVar.price, false, false);
        String str = qVar.thumb_url;
        if (TextUtils.isEmpty(str)) {
            str = qVar.hd_thumb_url;
        }
        TextView textView = (TextView) simpleHolder.findById(R.id.pdd_res_0x7f091a6f);
        if (qVar.getPriceType() == 0) {
            simpleHolder.setText(R.id.pdd_res_0x7f091a6f, formatPrice);
        } else {
            simpleHolder.setText(R.id.pdd_res_0x7f091a6f, qVar.getPriceInfo());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            marginLayoutParams.bottomMargin = com.xunmeng.pinduoduo.app_search_common.b.a.b;
            textView.setLayoutParams(marginLayoutParams);
        }
        simpleHolder.setImage(R.id.iv_goods_img, str, 0);
        view.setOnClickListener(new View.OnClickListener(this, mallEntity, qVar, i) { // from class: com.xunmeng.pinduoduo.search.holder.header.o

            /* renamed from: a  reason: collision with root package name */
            private final n f20311a;
            private final SearchStarMallAds.MallEntity b;
            private final q c;
            private final int d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20311a.l(this.b, this.c, this.d, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20311a = this;
                this.b = mallEntity;
                this.c = qVar;
                this.d = i;
            }
        });
    }

    public static n f(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new n(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04a3, viewGroup, false));
    }

    private void z(SearchStarMallAds.MallEntity mallEntity) {
        List<q> goodsList = mallEntity.getGoodsList();
        if (goodsList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) >= 4) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.w, 8);
            this.r.setVisibility(0);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(goodsList);
            int childCount = this.r.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.r.getChildAt(i2);
                if ((childAt instanceof LinearLayout) && com.xunmeng.pinduoduo.aop_defensor.l.R("items", childAt.getTag())) {
                    q qVar = null;
                    while (V.hasNext() && (qVar = (q) V.next()) == null) {
                    }
                    if (qVar != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(childAt, 0);
                        A(childAt, qVar, mallEntity, i);
                        i++;
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(childAt, 8);
                    }
                }
            }
            return;
        }
        this.r.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.w, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(SearchStarMallAds.MallEntity mallEntity, q qVar, int i, View view) {
        Map<String, String> track = EventTrackSafetyUtils.with(view.getContext()).pageElSn(97402).pageSection("ad_mall").append("mall_id", mallEntity.getMallId()).append("goods_id", qVar.getGoodsId()).append("idx", i).appendSafely("ad", (Object) qVar.a()).appendSafely("mall_brand_site", mallEntity.getMallBrandSite()).click().track();
        com.xunmeng.pinduoduo.search.s.j.d(view.getContext(), qVar, new Postcard().setPage_from("23"), track);
        Runnable runnable = this.d;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void g(Runnable runnable) {
        this.d = runnable;
    }

    @Override // com.xunmeng.pinduoduo.search.k.e
    public LinearLayout h() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.k.e
    public LinearLayout i() {
        return null;
    }
}
