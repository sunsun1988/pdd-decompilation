package com.xunmeng.pinduoduo.goods.navigation.bottom;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Message;
import android.os.SystemClock;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BasePriceSection;
import com.xunmeng.pinduoduo.goods.navigation.a.a;
import com.xunmeng.pinduoduo.goods.util.af;
import com.xunmeng.pinduoduo.goods.util.al;
import com.xunmeng.pinduoduo.goods.util.ax;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.GoodsDetailAvatarsMarquee;
import com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ab;
import com.xunmeng.pinduoduo.util.r;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class NewBottomSingleButtonHolder implements android.arch.lifecycle.f, View.OnClickListener, a, PddHandler.e {
    private GoodsDetailAvatarsMarquee avatarsMarquee;
    private FrameLayout leftImageContainer;
    private View mContainer;
    private CountTextView.a mCountListener;
    private CountTextView mDescCountTextView;
    private Space mDescLineSpace;
    private FrameLayout mDescSvgFrameLayout;
    private View mDescTextSpace;
    private WeakReference<ProductDetailFragment> mFragmentRef;
    private com.xunmeng.pinduoduo.goods.model.m mGoodsModel;
    private Space mLinesContainerSpace;
    private c mNewBottomAction;
    private com.xunmeng.pinduoduo.goods.promotions.d mPromotionsTimeModel;
    private View mSingleButtonBgView;
    private a.C0670a mSingleButtonData;
    private Integer mSingleButtonMaxWidth;
    private ImageView mTitleEndImageView;
    private Space mTitleLineSpace;
    private FrameLayout mTitleSvgFrameLayout;
    private TextView mTitleTextView;
    private boolean isAlignLeft = false;
    private boolean hasDesSvg = false;
    private final PddHandler mWeakHandler = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);

    private void processAvatars(boolean z, List<String> list, int i) {
        if (!z) {
            this.isAlignLeft = false;
            this.avatarsMarquee.setVisibility(8);
            return;
        }
        this.isAlignLeft = true;
        if (this.leftImageContainer.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) this.leftImageContainer.getLayoutParams()).rightMargin = 0;
        }
        this.avatarsMarquee.setVisibility(0);
        this.avatarsMarquee.setData(list);
        if (com.xunmeng.pinduoduo.goods.util.j.bA()) {
            this.avatarsMarquee.setAvatarMarqueeListener(new GoodsDetailAvatarsMarquee.a() { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.NewBottomSingleButtonHolder.1
                @Override // com.xunmeng.pinduoduo.goods.widget.GoodsDetailAvatarsMarquee.a
                public void b() {
                    NewBottomSingleButtonHolder.this.avatarsMarquee.setTimeDelta(ax.b());
                }
            });
        }
        this.avatarsMarquee.getLayoutParams().width = (int) this.avatarsMarquee.getActualWidth();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 3) {
            this.avatarsMarquee.m(ax.f16206a - (SystemClock.elapsedRealtime() % ax.f16206a));
            return;
        }
        this.avatarsMarquee.s();
        this.avatarsMarquee.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$getCountListener$1$NewBottomSingleButtonHolder(int i) {
        if (i == 0) {
            com.xunmeng.pinduoduo.goods.promotions.d dVar = this.mPromotionsTimeModel;
            if (dVar == null) {
                return;
            }
            this.mWeakHandler.sendEmptyMessageDelayed("NewBottomSingleButtonHolder#getCountListener#BottomCountDownStart", 0, dVar.g());
        } else if (this.mWeakHandler.hasMessages(0)) {
            this.mWeakHandler.removeMessages(0);
        }
    }

    private int adaptDescWidth(int i, int i2, int i3) {
        ay.B(i2, this.mDescCountTextView, i3, 2);
        int y = i + ay.y(this.mDescCountTextView, true);
        ViewGroup.LayoutParams layoutParams = this.mDescLineSpace.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            if (this.isAlignLeft) {
                ((ConstraintLayout.LayoutParams) layoutParams).horizontalBias = 0.0f;
            } else {
                ((ConstraintLayout.LayoutParams) layoutParams).horizontalBias = 0.5f;
            }
            layoutParams.width = y;
            this.mDescLineSpace.setLayoutParams(layoutParams);
        }
        return y;
    }

    private int adaptTitleWidth(List<BasePriceSection.AfterCouponTagRich> list, int i, boolean z, int i2) {
        int i3 = com.xunmeng.pinduoduo.goods.utils.a.h;
        if (com.xunmeng.pinduoduo.goods.util.j.bE()) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mTitleTextView, BasePriceSection.AfterCouponTagRich.getTagContentRich(list, 17 - ay.D(i, this.mTitleTextView, 17, 14)));
        } else {
            ay.B(i, this.mTitleTextView, 17, 14);
        }
        int y = ay.y(this.mTitleTextView, true);
        if (y <= i) {
            return y + i3;
        }
        if (z) {
            this.isAlignLeft = false;
            this.avatarsMarquee.s();
            this.avatarsMarquee.setVisibility(8);
            i += i2;
            if (com.xunmeng.pinduoduo.goods.util.j.bE()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.mTitleTextView, BasePriceSection.AfterCouponTagRich.getTagContentRich(list, 17 - ay.D(i, this.mTitleTextView, 17, 14)));
            } else {
                ay.B(i, this.mTitleTextView, 17, 14);
            }
        }
        if (ay.y(this.mTitleTextView, true) + i3 > i) {
            ay.t(this.mTitleTextView, TextUtils.ellipsize(this.mTitleTextView.getText(), this.mTitleTextView.getPaint(), i, TextUtils.TruncateAt.END).toString());
        }
        return ay.y(this.mTitleTextView, true) + i3;
    }

    private void addLifecycleObserver() {
        WeakReference<ProductDetailFragment> weakReference = this.mFragmentRef;
        if (weakReference != null && weakReference.get() != null) {
            this.mFragmentRef.get().getLifecycle().b(this);
            this.mFragmentRef.get().getLifecycle().a(this);
        }
    }

    private boolean checkHasDescLine(a.C0670a c0670a) {
        if (TextUtils.isEmpty(c0670a.c) && c0670a.k <= 0 && c0670a.l <= 0 && TextUtils.isEmpty(c0670a.m)) {
            return false;
        }
        return true;
    }

    private CountTextView.a getCountListener() {
        if (this.mCountListener == null) {
            this.mCountListener = new CountTextView.a(this) { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.j
                private final NewBottomSingleButtonHolder b;

                @Override // com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView.a
                public void a(int i) {
                    this.b.lambda$getCountListener$1$NewBottomSingleButtonHolder(i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }
        return this.mCountListener;
    }

    private int getDescSvgContainerWidth(a.C0670a c0670a) {
        if (TextUtils.isEmpty(c0670a.o)) {
            return 0;
        }
        return com.xunmeng.android_ui.a.a.n + this.mDescSvgFrameLayout.getPaddingRight();
    }

    private c getNewBottomAction() {
        WeakReference<ProductDetailFragment> weakReference;
        ProductDetailFragment productDetailFragment;
        if (this.mNewBottomAction == null && (weakReference = this.mFragmentRef) != null && (productDetailFragment = weakReference.get()) != null) {
            this.mNewBottomAction = new c(productDetailFragment, this);
        }
        return this.mNewBottomAction;
    }

    private int getSingleButtonMaxWidth() {
        if (this.mSingleButtonMaxWidth == null) {
            this.mSingleButtonMaxWidth = Integer.valueOf((int) (ScreenUtil.getDisplayWidth(this.mContainer.getContext()) * 0.64f));
        }
        return p.b(this.mSingleButtonMaxWidth);
    }

    private int getTitleEndImageWidth(a.C0670a c0670a) {
        a.b bVar;
        if (this.mTitleEndImageView.getVisibility() == 8 || (bVar = c0670a.b) == null || TextUtils.isEmpty(bVar.f16097a)) {
            return 0;
        }
        return ScreenUtil.dip2px(bVar.e()) + ay.s(this.mTitleEndImageView);
    }

    private int getTitleSvgContainerWidth(a.C0670a c0670a) {
        if (TextUtils.isEmpty(c0670a.f16096a)) {
            return 0;
        }
        return com.xunmeng.android_ui.a.a.r + this.mTitleSvgFrameLayout.getPaddingRight();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void processDescLine(com.xunmeng.pinduoduo.goods.navigation.a.a.C0670a r14) {
        /*
            r13 = this;
            java.lang.String r0 = r14.c
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L16
            com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView r0 = r13.mDescCountTextView
            java.lang.String r14 = r14.c
            r0.setText(r14)
            com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView r14 = r13.mDescCountTextView
            r0 = 0
            r14.setCountListener(r0)
            return
        L16:
            long r0 = r14.k
            r2 = 1000(0x3e8, double:4.94E-321)
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 <= 0) goto L25
            long r0 = r14.k
        L22:
            long r0 = r0 * r2
            goto L2f
        L25:
            long r0 = r14.l
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 <= 0) goto L2e
            long r0 = r14.l
            goto L22
        L2e:
            r0 = r4
        L2f:
            java.lang.Long r2 = com.xunmeng.pinduoduo.basekit.util.TimeStamp.getRealLocalTime()
            long r2 = com.xunmeng.pinduoduo.aop_defensor.p.c(r2)
            java.lang.String r6 = r14.m
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L42
            java.lang.String r6 = r14.m
            goto L44
        L42:
            java.lang.String r6 = ""
        L44:
            long r7 = r0 - r2
            r9 = 0
            int r10 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r10 >= 0) goto L61
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L5d
            long r0 = r14.k
            int r14 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r14 != 0) goto L5d
            com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView r14 = r13.mDescCountTextView
            r14.setText(r6)
            goto L60
        L5d:
            r13.setDescLineVisibility(r9)
        L60:
            return
        L61:
            long r10 = r14.l
            int r12 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r12 <= 0) goto La0
            r4 = 86400000(0x5265c00, double:4.2687272E-316)
            int r10 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r10 <= 0) goto La0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r6)
            java.lang.CharSequence r0 = com.xunmeng.pinduoduo.goods.util.af.b(r0, r2)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.String r1 = r14.n
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L9a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r14 = r14.n
            r1.append(r14)
            java.lang.String r0 = r1.toString()
        L9a:
            com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView r14 = r13.mDescCountTextView
            r14.setText(r0)
            return
        La0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r3 = "#time#"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = r14.n
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Lca
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r14 = r14.n
            r3.append(r14)
            java.lang.String r2 = r3.toString()
        Lca:
            com.xunmeng.pinduoduo.goods.promotions.d r14 = new com.xunmeng.pinduoduo.goods.promotions.d
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r14.<init>(r2, r0)
            r13.mPromotionsTimeModel = r14
            com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView r14 = r13.mDescCountTextView
            com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView$a r0 = r13.getCountListener()
            r14.setCountListener(r0)
            com.xunmeng.pinduoduo.goods.promotions.d r14 = r13.mPromotionsTimeModel
            if (r14 == 0) goto Lec
            boolean r14 = r14.e()
            if (r14 != 0) goto Lec
            r13.setDescLineVisibility(r9)
            goto Lef
        Lec:
            r13.updateCountDownView()
        Lef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.navigation.bottom.NewBottomSingleButtonHolder.processDescLine(com.xunmeng.pinduoduo.goods.navigation.a.a$a):void");
    }

    private void processSvgView(FrameLayout frameLayout, int i, String str, String str2, String str3, boolean z) {
        com.xunmeng.pinduoduo.goods.util.c.a.a(frameLayout, i, str, str2, str3, z, "GoodsDetail.NewBottomSingleButtonHolder");
    }

    private void removeLifecycleObserver() {
        WeakReference<ProductDetailFragment> weakReference = this.mFragmentRef;
        if (weakReference != null && weakReference.get() != null) {
            this.mFragmentRef.get().getLifecycle().b(this);
        }
    }

    private void setButtonTextColor(a.C0670a c0670a) {
        String str;
        String str2;
        ColorStateList b;
        ColorStateList b2;
        StateListDrawable f;
        if (!TextUtils.isEmpty(c0670a.p)) {
            str = c0670a.p;
        } else {
            str = c0670a.d;
        }
        if (!TextUtils.isEmpty(c0670a.q)) {
            str2 = c0670a.q;
        } else {
            str2 = c0670a.f;
        }
        int b3 = r.b(c0670a.d, -1);
        int b4 = r.b(c0670a.f, -1);
        int b5 = r.b(str, -1);
        int b6 = r.b(str2, -1);
        GradientDrawable d = ab.d(r.b(c0670a.e, -1), 0.0f);
        GradientDrawable d2 = ab.d(r.b(c0670a.g, -1), 0.0f);
        if (!TextUtils.isEmpty(c0670a.h)) {
            b = com.xunmeng.pinduoduo.goods.util.e.a(b3, b4);
            b2 = ab.b(b5, b6);
            f = ab.f(d, d2);
        } else {
            b = ab.b(b3, b3);
            b2 = ab.b(b5, b5);
            f = ab.f(d, d);
        }
        this.mTitleTextView.setTextColor(b);
        this.mDescCountTextView.setTextColor(b2);
        this.mSingleButtonBgView.setBackgroundDrawable(f);
    }

    private void setDescLineVisibility(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.mDescCountTextView.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mDescTextSpace, i);
        if (z && this.hasDesSvg) {
            this.mDescSvgFrameLayout.setVisibility(i);
        } else {
            this.mDescSvgFrameLayout.setVisibility(8);
        }
        this.mDescLineSpace.setVisibility(i);
    }

    private void updateCountDownView() {
        com.xunmeng.pinduoduo.goods.promotions.d dVar = this.mPromotionsTimeModel;
        if (dVar == null) {
            return;
        }
        dVar.f();
        if (this.mPromotionsTimeModel.e()) {
            this.mDescCountTextView.setText(af.c(this.mPromotionsTimeModel.c(true, true), this.mPromotionsTimeModel.d(), this.mContainer.getContext()));
            if (this.mPromotionsTimeModel == null) {
                return;
            }
            this.mWeakHandler.sendEmptyMessageDelayed("NewBottomSingleButtonHolder#updateCountDownView#BottomCountDownCycle", 0, 100L);
            return;
        }
        setDescLineVisibility(false);
    }

    public void bindData(ProductDetailFragment productDetailFragment, com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.navigation.a.a aVar) {
        a.C0670a c0670a;
        this.mFragmentRef = new WeakReference<>(productDetailFragment);
        if (mVar != null) {
            this.mGoodsModel = mVar;
        }
        a.C0670a c0670a2 = aVar.b;
        if (c0670a2 == null) {
            return;
        }
        if (c0670a2.r == 1) {
            c0670a = c0670a2.x();
        } else {
            c0670a = c0670a2;
        }
        if (c0670a == null) {
            return;
        }
        if (c0670a2 != this.mSingleButtonData) {
            this.mSingleButtonData = c0670a2;
        }
        bindSelectBackup(c0670a);
        addLifecycleObserver();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (message.what == 0) {
            if (this.mWeakHandler.hasMessages(0)) {
                this.mWeakHandler.removeMessages(0);
            }
            updateCountDownView();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073DR", "0");
        if (aa.a()) {
            return;
        }
        if (view == this.mContainer) {
            c newBottomAction = getNewBottomAction();
            if (this.mSingleButtonData != null && newBottomAction != null) {
                newBottomAction.a(view.getContext(), this.mSingleButtonData, this.mGoodsModel);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073DS", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.NewBottomSingleButtonHolder#click", "mSingleButtonData is null");
            return;
        }
        Logger.logE("GoodsDetail.NewBottomSingleButtonHolder", "click, v = " + view, "0");
        Context context = view.getContext();
        com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.NewBottomSingleButtonHolder#click", "v = " + view);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        if (this.avatarsMarquee.e) {
            this.avatarsMarquee.s();
        }
        removeLifecycleObserver();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        if (this.avatarsMarquee.e) {
            this.avatarsMarquee.s();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee = this.avatarsMarquee;
        if (goodsDetailAvatarsMarquee != null && goodsDetailAvatarsMarquee.getVisibility() == 0 && this.avatarsMarquee.j() && !this.avatarsMarquee.e) {
            this.avatarsMarquee.m(ax.f16206a - (SystemClock.elapsedRealtime() % ax.f16206a));
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    public void update(String str) {
        Logger.logI("GoodsDetail.NewBottomSingleButtonHolder", "LimitBuy, update = " + str, "0");
        if (str != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mTitleTextView, str);
        }
    }

    public NewBottomSingleButtonHolder(View view) {
        this.mContainer = view;
        this.mSingleButtonBgView = view.findViewById(R.id.pdd_res_0x7f091d39);
        this.mLinesContainerSpace = (Space) view.findViewById(R.id.pdd_res_0x7f09149c);
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee = (GoodsDetailAvatarsMarquee) view.findViewById(R.id.pdd_res_0x7f090304);
        this.avatarsMarquee = goodsDetailAvatarsMarquee;
        goodsDetailAvatarsMarquee.setVisibility(8);
        this.leftImageContainer = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090cdf);
        this.mTitleLineSpace = (Space) view.findViewById(R.id.pdd_res_0x7f0914a9);
        this.mTitleSvgFrameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090783);
        this.mTitleTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f091b70);
        this.mTitleEndImageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c0d);
        this.mDescLineSpace = (Space) view.findViewById(R.id.pdd_res_0x7f091496);
        this.mDescSvgFrameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906c9);
        this.mDescCountTextView = (CountTextView) view.findViewById(R.id.pdd_res_0x7f091b71);
        this.mDescTextSpace = view.findViewById(R.id.pdd_res_0x7f091497);
    }

    private int getLeftViewMeasureWidth(a.C0670a c0670a) {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(c0670a.w());
        int i = com.xunmeng.android_ui.a.a.x + com.xunmeng.android_ui.a.a.i;
        int i2 = com.xunmeng.android_ui.a.a.i;
        if (com.xunmeng.pinduoduo.goods.util.j.bi()) {
            i = com.xunmeng.pinduoduo.goods.utils.a.G;
            i2 = com.xunmeng.pinduoduo.goods.utils.a.o;
        }
        if (u >= 3) {
            i *= 2;
        } else if (u == 2) {
            i = (i * 3) / 2;
        } else if (u != 1) {
            return 0;
        }
        return i + i2;
    }

    private void trackDynamicImpr(final a.C0670a c0670a) {
        ThreadPool.getInstance().uiTaskDelayWithView(this.mContainer, ThreadBiz.Goods, "NewBottomSingleButtonHolder#bindSelectBackup#BottomSingleButtonImpr", new Runnable(this, c0670a) { // from class: com.xunmeng.pinduoduo.goods.navigation.bottom.i

            /* renamed from: a  reason: collision with root package name */
            private final NewBottomSingleButtonHolder f16106a;
            private final a.C0670a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16106a.lambda$trackDynamicImpr$0$NewBottomSingleButtonHolder(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16106a = this;
                this.b = c0670a;
            }
        }, 300L);
    }

    @Override // com.xunmeng.pinduoduo.goods.navigation.bottom.a
    public void bindSelectBackup(a.C0670a c0670a) {
        int i;
        int i2;
        String str;
        String str2;
        int i3;
        trackDynamicImpr(c0670a);
        List<String> w = c0670a.w();
        boolean z = !w.isEmpty();
        processAvatars(z, w, r.b(c0670a.e, -1));
        boolean z2 = !TextUtils.isEmpty(c0670a.h);
        processSvgView(this.mTitleSvgFrameLayout, com.xunmeng.pinduoduo.goods.utils.a.t, c0670a.f16096a, c0670a.d, c0670a.f, z2);
        a.b bVar = c0670a.b;
        if (bVar != null) {
            al.d(this.mContainer.getContext(), this.mTitleEndImageView, bVar.e(), bVar.f(), bVar.f16097a);
        }
        int titleEndImageWidth = getTitleEndImageWidth(c0670a);
        int leftViewMeasureWidth = getLeftViewMeasureWidth(c0670a);
        int titleSvgContainerWidth = getTitleSvgContainerWidth(c0670a);
        int singleButtonMaxWidth = (((getSingleButtonMaxWidth() - leftViewMeasureWidth) - titleSvgContainerWidth) - titleEndImageWidth) - (com.xunmeng.android_ui.a.a.j * 2);
        int i4 = 0;
        SpannableStringBuilder tagContentRich = BasePriceSection.AfterCouponTagRich.getTagContentRich(c0670a.v(), 0);
        this.mTitleTextView.setTextSize(1, 17.0f);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.mTitleTextView, tagContentRich);
        int y = ay.y(this.mTitleTextView, true);
        if (y > singleButtonMaxWidth) {
            y = adaptTitleWidth(c0670a.v(), singleButtonMaxWidth, z, leftViewMeasureWidth);
        }
        int i5 = titleSvgContainerWidth + y + titleEndImageWidth;
        ViewGroup.LayoutParams layoutParams = this.mTitleLineSpace.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            if (this.isAlignLeft) {
                ((ConstraintLayout.LayoutParams) layoutParams).horizontalBias = 0.0f;
            } else {
                ((ConstraintLayout.LayoutParams) layoutParams).horizontalBias = 0.5f;
            }
            layoutParams.width = i5;
            this.mTitleLineSpace.setLayoutParams(layoutParams);
        }
        this.mWeakHandler.removeMessages(0);
        this.mDescCountTextView.setCountListener(null);
        this.hasDesSvg = !TextUtils.isEmpty(com.xunmeng.pinduoduo.goods.util.c.a.b(c0670a.o, "NewBottomSingleButtonHolder"));
        if (checkHasDescLine(c0670a)) {
            setDescLineVisibility(true);
            if (!TextUtils.isEmpty(c0670a.p)) {
                str = c0670a.p;
            } else {
                str = c0670a.d;
            }
            String str3 = str;
            if (!TextUtils.isEmpty(c0670a.q)) {
                str2 = c0670a.q;
            } else {
                str2 = c0670a.f;
            }
            String str4 = str2;
            if (this.hasDesSvg) {
                processSvgView(this.mDescSvgFrameLayout, com.xunmeng.pinduoduo.goods.utils.a.p, c0670a.o, str3, str4, z2);
            }
            processDescLine(c0670a);
            int singleButtonMaxWidth2 = ((getSingleButtonMaxWidth() - getLeftViewMeasureWidth(c0670a)) - getDescSvgContainerWidth(c0670a)) - (com.xunmeng.android_ui.a.a.j * 2);
            if (TextUtils.isEmpty(c0670a.c)) {
                i3 = 14;
            } else {
                i3 = 17;
            }
            if (this.hasDesSvg) {
                i4 = getDescSvgContainerWidth(c0670a);
            }
            i4 = adaptDescWidth(i4, singleButtonMaxWidth2, i3);
        } else {
            setDescLineVisibility(false);
        }
        ViewGroup.LayoutParams layoutParams2 = this.mTitleTextView.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (TextUtils.isEmpty(c0670a.c)) {
                i2 = com.xunmeng.pinduoduo.goods.utils.a.i;
            } else {
                i2 = com.xunmeng.pinduoduo.goods.utils.a.e;
            }
            marginLayoutParams.topMargin = i2;
            this.mTitleTextView.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.mDescTextSpace.getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            if (TextUtils.isEmpty(c0670a.c)) {
                i = com.xunmeng.pinduoduo.goods.utils.a.j;
            } else {
                i = com.xunmeng.pinduoduo.goods.utils.a.l;
            }
            marginLayoutParams2.bottomMargin = i;
            this.mDescTextSpace.setLayoutParams(layoutParams3);
        }
        ViewGroup.LayoutParams layoutParams4 = this.mLinesContainerSpace.getLayoutParams();
        layoutParams4.width = Math.max(i5, i4);
        this.mLinesContainerSpace.setLayoutParams(layoutParams4);
        setButtonTextColor(c0670a);
        this.mContainer.setOnClickListener(this);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("limitBuy", c0670a.h)) {
            GoodsViewModel.fromContext(this.mContainer.getContext()).getBottomNavigation().a(this);
        }
        ay.j(this.mContainer, c0670a.z());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$trackDynamicImpr$0$NewBottomSingleButtonHolder(a.C0670a c0670a) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(c0670a.y());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.goods.dynamic.b.b.e(this.mContainer.getContext(), (com.xunmeng.pinduoduo.goods.entity.h) V.next());
        }
    }
}
