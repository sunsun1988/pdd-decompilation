package com.xunmeng.pinduoduo.goods.k;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ActivityToastUtil;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.util.an;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.Arrays;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends com.xunmeng.pinduoduo.goods.k.b.a implements View.OnClickListener, PddHandler.e {
    private TextView A;
    private TextView B;
    private TextView C;
    private TextView D;
    private TextView E;
    private TextView F;
    private com.xunmeng.pinduoduo.goods.k.a.a G;
    private a H;
    private Context I;
    private String J;
    private com.xunmeng.pinduoduo.glide.d K;
    private com.xunmeng.pinduoduo.goods.k.b.b L;
    private final PddHandler M;
    private TextAppearanceSpan N;
    private TextAppearanceSpan O;
    private TextView u;
    private TextView v;
    private View w;
    private View x;
    private ImageView y;
    private TextView z;

    private com.xunmeng.pinduoduo.glide.d P() {
        if (this.K == null) {
            this.K = new com.xunmeng.pinduoduo.glide.d(this.I, com.xunmeng.android_ui.a.a.d);
        }
        return this.K;
    }

    private void Q() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Dk", "0");
        dismiss();
        a aVar = this.H;
        if (aVar != null) {
            PDDFragment h = aVar.h();
            if ((h instanceof ProductDetailFragment) && h.isAdded()) {
                GoodsViewModel goodsViewModel = (GoodsViewModel) ViewModelProviders.of(h).get(GoodsViewModel.class);
                if (!goodsViewModel.isLimitOnPullOnce()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Dl", "0");
                    goodsViewModel.setLimitOnPullOnce(true);
                    an.b("goods_refresh_limit_order", this.J);
                    return;
                }
                Logger.logE("GoodsDetail.LimitUserUnPayDialog", "onCountDownFinished() some thing with wrong trace = " + Arrays.toString(Thread.currentThread().getStackTrace()), "0");
            }
        }
    }

    private void R() {
        com.xunmeng.pinduoduo.goods.k.b.b bVar = this.L;
        if (bVar == null) {
            return;
        }
        bVar.e();
        if (this.L.d()) {
            l.O(this.D, S(this.L.c()));
            com.xunmeng.pinduoduo.goods.k.b.b bVar2 = this.L;
            if (bVar2 != null) {
                this.M.sendEmptyMessageDelayed("LimitUserUnPayDialog#updateCountDownView#LimitUnPayCountDown", 0, bVar2.f());
                return;
            }
            return;
        }
        Q();
    }

    private SpannableString S(String str) {
        SpannableString spannableString = new SpannableString(str);
        if (spannableString.length() >= 8) {
            spannableString.setSpan(T(), 0, 2, 33);
            spannableString.setSpan(U(), 2, 3, 33);
            spannableString.setSpan(T(), 3, 5, 33);
            spannableString.setSpan(U(), 5, 6, 33);
            spannableString.setSpan(T(), 6, 8, 33);
        }
        return spannableString;
    }

    private TextAppearanceSpan T() {
        if (this.N == null) {
            this.N = new TextAppearanceSpan(this.I, R.style.pdd_res_0x7f11026d);
        }
        return this.N;
    }

    private TextAppearanceSpan U() {
        if (this.O == null) {
            this.O = new TextAppearanceSpan(this.I, R.style.pdd_res_0x7f11026c);
        }
        return this.O;
    }

    public void f() {
        l.O(this.u, this.G.f15997a);
        l.O(this.v, this.G.b);
        if (this.G.g().isEmpty()) {
            Logger.logE("GoodsDetail.LimitUserUnPayDialog", "bindData(), list empty mLimitDialogData = " + this.G, "0");
            return;
        }
        com.xunmeng.pinduoduo.goods.k.a.b bVar = (com.xunmeng.pinduoduo.goods.k.a.b) l.y(this.G.g(), 0);
        if (bVar == null) {
            Logger.logE("GoodsDetail.LimitUserUnPayDialog", "bindData(), first item null, mLimitDialogData = " + this.G, "0");
            return;
        }
        if (!TextUtils.isEmpty(bVar.f15998a)) {
            GlideUtils.with(this.y.getContext()).load(bVar.f15998a).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).transform(P()).memoryCache(true).diskCache(DiskCacheStrategy.ALL).into(this.y);
        }
        l.O(this.z, bVar.b);
        l.O(this.A, bVar.e);
        l.O(this.B, ImString.getString(R.string.goods_detail_limit_wait_pay, SourceReFormat.regularFormatPrice(bVar.f)));
        l.O(this.C, ImString.getString((int) R.string.goods_detail_limit_leftover));
        long j = bVar.g * 1000;
        if (j - p.c(TimeStamp.getRealLocalTime()) <= 0) {
            l.O(this.D, ImString.getString((int) R.string.goods_detail_text_zero_time));
        } else {
            this.L = new com.xunmeng.pinduoduo.goods.k.b.b(j);
            R();
        }
        l.O(this.E, ImString.getString((int) R.string.goods_detail_limit_un_pay_go_pay));
        l.O(this.F, ImString.getString((int) R.string.goods_detail_limit_un_pay_cancel_order));
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.I).b(4603905).h("order_sn", bVar.i).o().p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view, int i, String str) {
        if (i == 0) {
            dismiss();
            ThreadPool.getInstance().uiTaskDelayWithView(view, ThreadBiz.Goods, "LimitUserUnPayDialog#onClick#ShowCancelDialog", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.k.j

                /* renamed from: a  reason: collision with root package name */
                private final h f16012a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16012a.h();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16012a = this;
                }
            }, 300L);
            ActivityToastUtil.showActivityToast(n.c(view.getContext()), str);
            return;
        }
        ActivityToastUtil.showActivityToastWithWindow(n.c(view.getContext()), getWindow(), str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        an.b("goods_refresh_limit_order", this.J);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (message.what == 0) {
            if (this.M.hasMessages(0)) {
                this.M.removeMessages(0);
            }
            R();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073DE", "0");
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        String str = null;
        if (id == R.id.pdd_res_0x7f09096d) {
            dismiss();
            if (!this.G.g().isEmpty()) {
                com.xunmeng.pinduoduo.goods.k.a.b bVar = (com.xunmeng.pinduoduo.goods.k.a.b) l.y(this.G.g(), 0);
                Logger.logI("GoodsDetail.LimitUserUnPayDialog", "contentEntity = " + bVar, "0");
                str = bVar.i;
            }
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.I).b(4603943).h("order_sn", str).n().p();
        } else if (id == R.id.pdd_res_0x7f091c16) {
            if (!this.G.g().isEmpty()) {
                com.xunmeng.pinduoduo.goods.k.a.b bVar2 = (com.xunmeng.pinduoduo.goods.k.a.b) l.y(this.G.g(), 0);
                Logger.logI("GoodsDetail.LimitUserUnPayDialog", "contentEntity = " + bVar2, "0");
                if (bVar2 != null) {
                    RouterService.getInstance().builder(view.getContext(), bVar2.h).r();
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(this.I).b(4603968).h("order_sn", bVar2.i).n().p();
                    s();
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073DT", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LimitUserUnPayDialog#click", "click tv_un_pay_go_pay, contentEntity is null");
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073DU", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LimitUserUnPayDialog#click", "click tv_un_pay_go_pay, mLimitDialogData.getGoodsContentList().isEmpty()");
        } else if (id == R.id.pdd_res_0x7f091c15) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ef", "0");
            if (!this.G.g().isEmpty()) {
                com.xunmeng.pinduoduo.goods.k.a.b bVar3 = (com.xunmeng.pinduoduo.goods.k.a.b) l.y(this.G.g(), 0);
                Logger.logI("GoodsDetail.LimitUserUnPayDialog", "contentEntity = " + bVar3, "0");
                if (bVar3 != null) {
                    String str2 = bVar3.i;
                    String str3 = bVar3.j;
                    if (!TextUtils.isEmpty(str2)) {
                        com.xunmeng.pinduoduo.goods.util.p.f(null, str2, new ICommonCallBack(this, view) { // from class: com.xunmeng.pinduoduo.goods.k.i

                            /* renamed from: a  reason: collision with root package name */
                            private final h f16011a;
                            private final View b;

                            @Override // com.aimi.android.common.callback.ICommonCallBack
                            public void invoke(int i, Object obj) {
                                this.f16011a.g(this.b, i, (String) obj);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16011a = this;
                                this.b = view;
                            }
                        }, str3);
                        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.I).b(4603969).h("order_sn", bVar3.i).n().p();
                        return;
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073Et", "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LimitUserUnPayDialog#click", "click tv_un_pay_cancel_order, orderSn is null");
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Eu", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LimitUserUnPayDialog#click", "click tv_un_pay_cancel_order, contentEntity is null");
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ev", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LimitUserUnPayDialog#click", "click tv_un_pay_cancel_order, mLimitDialogData.getGoodsContentList().isEmpty()");
        } else if (id == R.id.pdd_res_0x7f09157c) {
            dismiss();
        }
    }

    private h(Context context, com.xunmeng.pinduoduo.goods.k.a.a aVar, String str, a aVar2) {
        super(context);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.limit.helper.LimitBaseBottomDialog");
        this.M = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);
        this.I = context;
        this.G = aVar;
        this.H = aVar2;
        this.J = str;
    }

    public static h a(Context context, com.xunmeng.pinduoduo.goods.k.a.a aVar, String str, a aVar2) {
        if (!x.a(context) || aVar == null) {
            return null;
        }
        h hVar = new h(context, aVar, str, aVar2);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.limit.LimitUserUnPayDialog");
        hVar.f();
        hVar.show();
        return hVar;
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!x.a(getContext())) {
            return;
        }
        super.dismiss();
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected void e(View view) {
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091949);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091948);
        this.w = view.findViewById(R.id.pdd_res_0x7f09096d);
        this.x = view.findViewById(R.id.pdd_res_0x7f09157c);
        this.y = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c5c);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f091c18);
        this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f091c19);
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f091c1b);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f091c1a);
        this.D = (TextView) view.findViewById(R.id.pdd_res_0x7f091c17);
        this.E = (TextView) view.findViewById(R.id.pdd_res_0x7f091c16);
        this.F = (TextView) view.findViewById(R.id.pdd_res_0x7f091c15);
        this.w.setOnClickListener(this);
        this.E.setOnClickListener(this);
        this.F.setOnClickListener(this);
        this.x.setOnClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected int b() {
        return R.layout.pdd_res_0x7f0c07f2;
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected int c() {
        return R.id.pdd_res_0x7f091cf9;
    }

    @Override // com.xunmeng.pinduoduo.goods.k.b.a
    protected int d() {
        return R.id.pdd_res_0x7f091cf9;
    }
}
