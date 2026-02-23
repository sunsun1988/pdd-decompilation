package com.xunmeng.pinduoduo.sku_checkout.checkout.components.m;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.adapter_sdk.config.BotConfiguration;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku.r;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener {
    private int B;
    private int C;
    private boolean D;
    private final boolean E;
    private View F;
    private boolean G;

    /* renamed from: a  reason: collision with root package name */
    Context f21362a;
    IconSVGView b;
    TextSwitcher c;
    public boolean e;
    public boolean j;
    public List<com.xunmeng.pinduoduo.checkout_core.data.a.b> k;
    public int l;
    public boolean m;
    public InterfaceC0866a n;
    Runnable o;
    Runnable p;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0866a {
        void a();
    }

    public void v() {
        this.e = true;
        this.m = true;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(this.o);
    }

    private void H() {
        String configuration = BotConfiguration.getConfiguration("sku_titles_loop_animation_params_6690", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration)) {
            try {
                JSONObject a2 = k.a(configuration);
                this.B = a2.getInt("stay_still_duration");
                this.C = a2.getInt("animation_duration");
            } catch (JSONException e) {
                Logger.logE("CheckoutDeepTitleView", e.getMessage(), "0");
            }
        }
    }

    private void I(List<DisplayItem> list) {
        if (list == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            DisplayItem displayItem = (DisplayItem) V.next();
            displayItem.setBold(true);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(displayItem.getLeftMargin()));
            arrayList.add(0);
            arrayList.add(Integer.valueOf(displayItem.getRightMargin()));
            arrayList.add(1);
            displayItem.setMargins(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public TextView A() {
        TextView textView = new TextView(i().getContext());
        textView.setGravity(17);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        return textView;
    }

    static /* synthetic */ int z(a aVar) {
        int i = aVar.l;
        aVar.l = i + 1;
        return i;
    }

    public void s(boolean z, List<com.xunmeng.pinduoduo.checkout_core.data.a.b> list) {
        List<com.xunmeng.pinduoduo.checkout_core.data.a.b> list2;
        if (this.E) {
            l.T(this.F, 8);
        }
        this.c.setVisibility(0);
        if (this.k == null || z) {
            this.k = list;
            this.e = true;
            K();
        }
        if (this.c.getChildCount() == 0) {
            this.c.setFactory(new ViewSwitcher.ViewFactory(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.b

                /* renamed from: a  reason: collision with root package name */
                private final a f21365a;

                @Override // android.widget.ViewSwitcher.ViewFactory
                public View makeView() {
                    return this.f21365a.A();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21365a = this;
                }
            });
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, ScreenUtil.dip2px(41.0f), 0.0f);
            translateAnimation.setFillAfter(true);
            translateAnimation.setDuration(this.C);
            TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -ScreenUtil.dip2px(41.0f));
            translateAnimation2.setFillAfter(true);
            translateAnimation2.setDuration(this.C);
            this.c.setInAnimation(translateAnimation);
            this.c.setOutAnimation(translateAnimation2);
            List<com.xunmeng.pinduoduo.checkout_core.data.a.b> list3 = this.k;
            if (list3 != null && l.u(list3) > 0) {
                if (this.D) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("CheckoutDeepTitleView#updateSwitcherData", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.c

                        /* renamed from: a  reason: collision with root package name */
                        private final a f21366a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f21366a.y();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f21366a = this;
                        }
                    });
                } else {
                    t((com.xunmeng.pinduoduo.checkout_core.data.a.b) l.y(this.k, this.l), this.c);
                }
            }
        }
        if (this.e && (list2 = this.k) != null && l.u(list2) > 0) {
            this.e = false;
            this.j = false;
            if (l.u(this.k) > 1) {
                u();
            }
        }
    }

    public void t(final com.xunmeng.pinduoduo.checkout_core.data.a.b bVar, TextSwitcher textSwitcher) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074WL", "0");
        View nextView = textSwitcher.getNextView();
        if (nextView instanceof TextView) {
            final TextView textView = (TextView) nextView;
            final List<DisplayItem> b = bVar.b();
            I(b);
            textSwitcher.setText(v.e(b, -16777216, textView, true));
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.post(new Runnable(textView, bVar, b) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.d

                /* renamed from: a  reason: collision with root package name */
                private final TextView f21367a;
                private final com.xunmeng.pinduoduo.checkout_core.data.a.b b;
                private final List c;

                @Override // java.lang.Runnable
                public void run() {
                    a.x(this.f21367a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21367a = textView;
                    this.b = bVar;
                    this.c = b;
                }
            });
        }
    }

    public void u() {
        long j;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074X4", "0");
        int i = this.B;
        long j2 = i;
        if (this.G) {
            j = r.a(i, this.j);
        } else {
            j = 0;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(this.o);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("CheckoutDeepTitleView#loopSwitcher", this.o, j2 + j);
    }

    public void w(boolean z) {
        int i;
        View view = this.F;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(view, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y() {
        t((com.xunmeng.pinduoduo.checkout_core.data.a.b) l.y(this.k, this.l), this.c);
    }

    public a(Context context, View view, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
        this.e = true;
        this.j = true;
        this.l = 0;
        this.B = VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS;
        this.C = 300;
        this.m = false;
        this.D = com.xunmeng.pinduoduo.sku_checkout.i.a.bn();
        this.E = com.xunmeng.pinduoduo.sku_checkout.i.a.bq();
        this.G = com.xunmeng.pinduoduo.sku_checkout.i.a.bt();
        this.o = new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.j = true;
                if (!x.a(a.this.f21362a) || a.this.k == null || a.this.e) {
                    return;
                }
                if (a.this.m) {
                    a.this.e = true;
                    return;
                }
                a.z(a.this);
                if (a.this.l > l.u(a.this.k) - 1) {
                    a.this.l = 0;
                }
                if (a.this.l < l.u(a.this.k)) {
                    a aVar = a.this;
                    aVar.t((com.xunmeng.pinduoduo.checkout_core.data.a.b) l.y(aVar.k, a.this.l), a.this.c);
                }
                if (l.u(a.this.k) > 1) {
                    a.this.u();
                }
            }
        };
        this.p = new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.a.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074WF", "0");
                Iterator V = l.V(a.this.k);
                while (V.hasNext()) {
                    Iterator V2 = l.V(((com.xunmeng.pinduoduo.checkout_core.data.a.b) V.next()).b());
                    while (V2.hasNext()) {
                        DisplayItem displayItem = (DisplayItem) V2.next();
                        if (Boolean.TRUE.equals(displayItem.getImgRound())) {
                            GlideUtils.with(a.this.f21362a).load(displayItem.getUrl()).decodeDesiredSize(displayItem.getWidth(), displayItem.getHeight()).diskCacheStrategy(DiskCacheStrategy.ALL).downloadOnly();
                        }
                    }
                }
            }
        };
        this.f21362a = context;
        H();
    }

    private void K() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Checkout, "CheckoutDeepTitleView#cacheTitleImg", this.p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void x(TextView textView, com.xunmeng.pinduoduo.checkout_core.data.a.b bVar, List list) {
        if (textView.getLineCount() > 1 && ((bVar.f13168a == 11 || bVar.f13168a == 1) && l.u(list) >= 3)) {
            l.O(textView, v.e(list.subList(0, l.u(list) - 2), -16777216, textView, true));
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    protected void d(View view) {
        this.c = (TextSwitcher) view.findViewById(R.id.pdd_res_0x7f0905a3);
        this.b = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c10);
        this.F = view.findViewById(R.id.pdd_res_0x7f0905ce);
        this.c.setOnClickListener(this);
        this.b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC0866a interfaceC0866a;
        if (view.getId() == R.id.pdd_res_0x7f090c10 && (interfaceC0866a = this.n) != null) {
            interfaceC0866a.a();
        }
    }

    public void q(int i) {
        l.T(i(), i);
    }

    public List<com.xunmeng.pinduoduo.checkout_core.data.a.b> r() {
        return this.k;
    }
}
