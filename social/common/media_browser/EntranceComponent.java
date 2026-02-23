package com.xunmeng.pinduoduo.social.common.media_browser;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.media_browser.entity.BrowserParams;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EntranceComponent extends AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> implements View.OnClickListener {
    private BrowserParams browserParam;
    private ConstraintLayout clUgcEntranceContainer;
    private FrameLayout flGoodsContainer;
    private Moment.Goods goods;
    private ImageView ivGoodsImage;
    public ImageView ivGuideEntranceIcon;
    private TextView tvGuideEntranceText;
    private FlexibleTextView tvPriceDesc;
    public final StateListDrawable ivGuideEntranceDrawable = new StateListDrawable();
    public boolean addStateNormal = false;
    public boolean addStatePress = false;
    private boolean ugcEntranceImpr = false;
    private final com.bumptech.glide.request.target.h<Drawable> simpleNormalTarget = new com.bumptech.glide.request.target.h<Drawable>() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.EntranceComponent.1
        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: b */
        public void onResourceReady(Drawable drawable, com.bumptech.glide.request.a.e<? super Drawable> eVar) {
            if (EntranceComponent.this.isContextValid() && drawable != null) {
                if (!EntranceComponent.this.addStateNormal) {
                    EntranceComponent.this.addStateNormal = true;
                    EntranceComponent.this.ivGuideEntranceDrawable.addState(new int[]{-16842919}, drawable);
                }
                if (EntranceComponent.this.addStateNormal && EntranceComponent.this.addStatePress) {
                    EntranceComponent.this.ivGuideEntranceIcon.setBackgroundDrawable(EntranceComponent.this.ivGuideEntranceDrawable);
                }
            }
        }
    };
    private final com.bumptech.glide.request.target.h<Drawable> simplePressTarget = new com.bumptech.glide.request.target.h<Drawable>() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.EntranceComponent.2
        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: b */
        public void onResourceReady(Drawable drawable, com.bumptech.glide.request.a.e<? super Drawable> eVar) {
            if (EntranceComponent.this.isContextValid() && drawable != null) {
                if (!EntranceComponent.this.addStatePress) {
                    EntranceComponent.this.addStatePress = true;
                    EntranceComponent.this.ivGuideEntranceDrawable.addState(new int[]{16842919}, drawable);
                }
                if (EntranceComponent.this.addStateNormal && EntranceComponent.this.addStatePress) {
                    EntranceComponent.this.ivGuideEntranceIcon.setBackgroundDrawable(EntranceComponent.this.ivGuideEntranceDrawable);
                }
            }
        }
    };

    public String regularFormatPrice(long j) {
        DecimalFormat decimalFormat;
        double d = j;
        Double.isNaN(d);
        double d2 = d / 100.0d;
        if (d2 >= 1000.0d) {
            decimalFormat = new DecimalFormat("0");
        } else {
            decimalFormat = new DecimalFormat("0.##");
        }
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        return decimalFormat.format(d2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo lambda$updateEntranceState$6$EntranceComponent(int i, List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.social.common.util.a.h(list, i - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String lambda$updateGoodsState$12$EntranceComponent(String str) {
        return "¥" + str;
    }

    private void loadImage(String str, com.bumptech.glide.request.target.h<Drawable> hVar) {
        com.xunmeng.pinduoduo.social.common.util.e.c(this.mContext).load(str).centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(hVar);
    }

    private void updateGoodsState() {
        int i;
        FrameLayout frameLayout = this.flGoodsContainer;
        if (this.goods != null) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.goods != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(be.f21893a).h(bf.f21894a).f(bg.b);
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.goods).h(bh.f21895a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.bi

                /* renamed from: a  reason: collision with root package name */
                private final EntranceComponent f21896a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f21896a.regularFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c((Long) obj));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21896a = this;
                }
            }).h(bj.f21897a).j(com.pushsdk.a.d);
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.goods).h(bk.f21898a).j(-1));
            if (b == 1) {
                this.tvPriceDesc.setText(str);
                this.tvPriceDesc.getRender().as().f(android.support.v4.app.a.getColor(this.mContext, R.color.pdd_res_0x7f06022a)).o();
            } else if (b == 2) {
                this.tvPriceDesc.setText(R.string.app_timeline_not_on_sale);
                this.tvPriceDesc.getRender().as().f(android.support.v4.app.a.getColor(this.mContext, R.color.pdd_res_0x7f06020b)).o();
            } else if (b == 3) {
                this.tvPriceDesc.setText(R.string.app_timeline_sold_out);
                this.tvPriceDesc.getRender().as().f(android.support.v4.app.a.getColor(this.mContext, R.color.pdd_res_0x7f06020b)).o();
            } else if (b == 4) {
                this.tvPriceDesc.setText(R.string.app_timeline_deleted);
                this.tvPriceDesc.getRender().as().f(android.support.v4.app.a.getColor(this.mContext, R.color.pdd_res_0x7f06020b)).o();
            } else {
                this.tvPriceDesc.setText(com.pushsdk.a.d);
                this.tvPriceDesc.getRender().as().f(0).o();
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.goods).h(bm.f21899a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.bn
                private final EntranceComponent b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.lambda$updateGoodsState$13$EntranceComponent((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    protected void handleBroadcastEvent(Event event) {
        PLog.logI("EntranceComponent", "handleBroadcastEvent: event = " + event, "0");
        if (TextUtils.equals("event_page_select", event.name)) {
            updateEntranceState(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(br.f21902a).h(bs.f21903a).j(0)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$updateGoodsState$13$EntranceComponent(String str) {
        com.xunmeng.pinduoduo.social.common.util.e.a(this.mContext).load(str).into(this.ivGoodsImage);
    }

    private void initData() {
        this.goods = getProps().h;
    }

    private void initView(View view) {
        this.clUgcEntranceContainer = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904d4);
        this.ivGuideEntranceIcon = (ImageView) view.findViewById(R.id.pdd_res_0x7f090acc);
        this.tvGuideEntranceText = (TextView) view.findViewById(R.id.pdd_res_0x7f0918e5);
        this.flGoodsContainer = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090714);
        this.ivGoodsImage = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aad);
        this.tvPriceDesc = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091a75);
        this.clUgcEntranceContainer.setOnClickListener(this);
        this.flGoodsContainer.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ BrowserParams lambda$updateEntranceState$5$EntranceComponent(Review.ReviewVideo reviewVideo) {
        return (BrowserParams) JSONFormatUtils.fromJson(reviewVideo.getBrowserParams(), BrowserParams.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ BrowserParams lambda$updateEntranceState$7$EntranceComponent(ReviewPicInfo reviewPicInfo) {
        return (BrowserParams) JSONFormatUtils.fromJson(reviewPicInfo.getBrowserParams(), BrowserParams.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo lambda$updateEntranceState$8$EntranceComponent(int i, List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.social.common.util.a.h(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ BrowserParams lambda$updateEntranceState$9$EntranceComponent(ReviewPicInfo reviewPicInfo) {
        return (BrowserParams) JSONFormatUtils.fromJson(reviewPicInfo.getBrowserParams(), BrowserParams.class);
    }

    private void updateEntranceState(final int i) {
        BrowserParams browserParams;
        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(bt.f21904a).h(aq.f21877a).j(false))) {
            if (i == 0) {
                browserParams = (BrowserParams) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(ar.f21878a).h(as.f21879a).j(null);
            } else {
                browserParams = (BrowserParams) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(at.f21880a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.au

                    /* renamed from: a  reason: collision with root package name */
                    private final int f21881a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return EntranceComponent.lambda$updateEntranceState$6$EntranceComponent(this.f21881a, (List) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21881a = i;
                    }
                }).h(av.f21882a).j(null);
            }
            this.browserParam = browserParams;
        } else {
            this.browserParam = (BrowserParams) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(aw.f21883a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.ax

                /* renamed from: a  reason: collision with root package name */
                private final int f21884a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return EntranceComponent.lambda$updateEntranceState$8$EntranceComponent(this.f21884a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21884a = i;
                }
            }).h(ay.f21885a).j(null);
        }
        if (this.browserParam != null) {
            this.clUgcEntranceContainer.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvGuideEntranceText, this.browserParam.b());
            loadImage(this.browserParam.c(), this.simpleNormalTarget);
            loadImage(this.browserParam.a(), this.simplePressTarget);
            final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.browserParam).h(az.f21886a).j(null);
            if (!this.ugcEntranceImpr) {
                this.ugcEntranceImpr = true;
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(bb.f21891a).h(bc.f21892a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.bd
                    private final String b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((com.xunmeng.pinduoduo.social.common.media_browser.a.c) obj).a(com.xunmeng.pinduoduo.social.common.media_browser.c.c.a(1).b("jump_to", this.b).c());
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = str;
                    }
                });
                return;
            }
            return;
        }
        this.clUgcEntranceContainer.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0904d4) {
            final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.browserParam).h(ao.f21875a).j(null);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(ap.f21876a).h(ba.f21890a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.bl
                private final String b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.social.common.media_browser.a.c) obj).a(com.xunmeng.pinduoduo.social.common.media_browser.c.c.a(1).b("jump_to", this.b).c());
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = str;
                }
            });
            if (!TextUtils.isEmpty(str)) {
                RouterService.getInstance().builder(this.mContext, str).r();
            }
        } else if (id == R.id.pdd_res_0x7f090714) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(bo.f21900a).h(bp.f21901a).f(bq.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        super.onComponentCreate(context, view, (View) aVar);
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0563, (ViewGroup) view);
        initData();
        initView(N);
        this.mUiView = N;
        start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$2$EntranceComponent(Object obj) {
        return obj instanceof Integer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Integer lambda$handleBroadcastEvent$3$EntranceComponent(Object obj) {
        return (Integer) obj;
    }

    private void start() {
        updateGoodsState();
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "EntranceComponent";
    }
}
