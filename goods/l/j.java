package com.xunmeng.pinduoduo.goods.l;

import android.content.Context;
import android.os.Build;
import android.support.v4.view.u;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.l.t;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j implements q, com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> {

    /* renamed from: a  reason: collision with root package name */
    public Context f16026a;
    public a b;
    private PopupWindow k;
    private View l;
    private GoodsViewModel m;
    private View n;
    private WindowManager o;
    public boolean c = false;
    private AtomicBoolean q = new AtomicBoolean(false);
    private long p = com.xunmeng.basiccomponent.titan.util.a.b(com.xunmeng.pinduoduo.apollo.a.l().y("goods.moments_dismiss_time", "3000"), 3000);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void l(String str);
    }

    public void e() {
        this.c = false;
        if (com.aimi.android.hybrid.j.a.a().checkFloatPermission(this.f16026a)) {
            v();
        } else {
            u();
        }
        this.q.set(false);
    }

    @Override // com.xunmeng.pinduoduo.goods.l.q
    public void g() {
        this.c = false;
    }

    private void s(final int[] iArr) {
        PopupWindow popupWindow = new PopupWindow();
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        this.k = popupWindow;
        popupWindow.setWidth(-2);
        this.k.setHeight(-2);
        this.k.setContentView(this.n);
        if (this.l != null && this.m != null) {
            ThreadPool.getInstance().uiTaskWithView(this.l, ThreadBiz.Goods, "GoodsMomentsPopupEmoji#showPopup#ShowPopupEmoji", new Runnable(this, iArr) { // from class: com.xunmeng.pinduoduo.goods.l.l

                /* renamed from: a  reason: collision with root package name */
                private final j f16029a;
                private final int[] b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16029a.i(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16029a = this;
                    this.b = iArr;
                }
            });
            this.m.postDelayed(this.p, new b(this.k, this));
            this.m.observeSceneEvent(this);
            this.c = true;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f16026a).b(2226089).o().p();
        }
    }

    private void t(int[] iArr) {
        int i;
        WindowManager windowManager = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(this.f16026a, "window");
        this.o = windowManager;
        if (windowManager == null) {
            return;
        }
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            if (Build.VERSION.SDK_INT >= 26) {
                i = 2038;
            } else {
                i = 2002;
            }
            layoutParams.type = i;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.gravity = 53;
            layoutParams.format = -2;
            layoutParams.flags = 8;
            layoutParams.x = 0;
            layoutParams.y = ScreenUtil.dip2px(45.0f);
            com.xunmeng.pinduoduo.sensitive_api.a.a(this.o, this.n, layoutParams, "com.xunmeng.pinduoduo.goods.moments.GoodsMomentsPopupEmoji");
            GoodsViewModel goodsViewModel = this.m;
            if (goodsViewModel != null) {
                goodsViewModel.postDelayed(this.p, new com.xunmeng.pinduoduo.goods.l.a(this.n, this));
                this.m.observeSceneEvent(this);
            }
            this.c = true;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f16026a).b(2226089).o().p();
            com.xunmeng.pinduoduo.goods.utils.b.h(this.n, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.l.m

                /* renamed from: a  reason: collision with root package name */
                private final j f16030a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16030a.h(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16030a = this;
                }
            });
        } catch (Exception e) {
            s(iArr);
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsMomentsPopupEmoji#showFloat", e);
        }
    }

    private void u() {
        PopupWindow popupWindow = this.k;
        if (popupWindow == null) {
            return;
        }
        popupWindow.dismiss();
    }

    private void v() {
        View view = this.n;
        if (view == null || this.o == null || !u.ai(view)) {
            return;
        }
        try {
            this.o.removeViewImmediate(this.n);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsMomentsPopupEmoji#dismissFloat", e);
        }
    }

    public void d(String str, List<t.a> list) {
        if (!x.a(this.f16026a) || this.l == null || TextUtils.isEmpty(str) || list == null || this.q.get()) {
            return;
        }
        GoodsViewModel fromContext = GoodsViewModel.fromContext(this.f16026a);
        this.m = fromContext;
        if (fromContext == null) {
            return;
        }
        View r = r(this.f16026a);
        this.n = r;
        if (r == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) r.findViewById(R.id.pdd_res_0x7f090ee2);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.n.findViewById(R.id.pdd_res_0x7f091be7), str);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            t.a aVar = (t.a) V.next();
            ImageView imageView = new ImageView(this.f16026a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ScreenUtil.dip2px(24.0f), ScreenUtil.dip2px(24.0f));
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
            GlideUtils.with(this.f16026a).load(aVar.c).into(imageView);
            FrameLayout frameLayout = new FrameLayout(this.f16026a);
            frameLayout.addView(imageView);
            frameLayout.setTag(aVar);
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.l.j.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Du", "0");
                    if ((view.getTag() instanceof t.a) && j.this.b != null) {
                        t.a aVar2 = (t.a) view.getTag();
                        com.xunmeng.pinduoduo.goods.utils.track.b.b(j.this.f16026a).b(2226089).f("emoji_id", aVar2.f16037a).n().p();
                        j.this.b.l(aVar2.b);
                        return;
                    }
                    Context context = j.this.f16026a;
                    com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.GoodsMomentsPopupEmoji#click", "v = " + view);
                }
            });
            final TextView textView = new TextView(this.f16026a);
            frameLayout.addView(textView, -1, -1);
            textView.setBackgroundColor(1291845632);
            textView.setVisibility(8);
            frameLayout.setOnTouchListener(new View.OnTouchListener(textView) { // from class: com.xunmeng.pinduoduo.goods.l.k

                /* renamed from: a  reason: collision with root package name */
                private final TextView f16028a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return j.j(this.f16028a, view, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16028a = textView;
                }
            });
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(ScreenUtil.dip2px(42.0f), ScreenUtil.dip2px(45.0f)));
        }
        int[] iArr = new int[2];
        this.l.getLocationOnScreen(iArr);
        this.n.findViewById(R.id.pdd_res_0x7f090b47).setTranslationX(-((ScreenUtil.getDisplayWidth(this.f16026a) - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)) - ScreenUtil.dip2px(26.0f)));
        if (com.aimi.android.hybrid.j.a.a().checkFloatPermission(this.f16026a)) {
            t(iArr);
        } else {
            s(iArr);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: f */
    public void update(com.xunmeng.pinduoduo.goods.o.a aVar) {
        if (aVar == null) {
            return;
        }
        Logger.logI("GoodsMomentsModel", "[Emoji]" + aVar.f16111a, "0");
        if (this.c && 12 == aVar.f16111a) {
            e();
        }
        if (3 == aVar.f16111a || 4 == aVar.f16111a || 11 == aVar.f16111a) {
            this.q.set(true);
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int[] iArr) {
        View view = this.l;
        if (view != null && x.b(view.getContext())) {
            this.k.showAtLocation(this.l, 53, 0, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + ScreenUtil.dip2px(45.0f));
        }
    }

    public j(Context context, View view, a aVar) {
        this.f16026a = context;
        this.l = view;
        this.b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean j(TextView textView, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                textView.setVisibility(8);
            }
        } else {
            textView.setVisibility(0);
        }
        return false;
    }

    private View r(Context context) {
        if (!x.a(context)) {
            return null;
        }
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c07be, (ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        if (aa.a()) {
            return;
        }
        e();
    }
}
