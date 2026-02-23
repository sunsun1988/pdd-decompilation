package com.xunmeng.pinduoduo.goods.q.c;

import android.content.Context;
import android.os.Message;
import android.support.v4.view.u;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.business_ui.components.btn.PddButtonDesign;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.k;
import com.xunmeng.pinduoduo.goods.entity.l;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.am;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends g implements PddHandler.e {
    public static com.android.efix.a i;
    private final PddHandler O;
    public int j;
    private com.xunmeng.pinduoduo.goods.entity.b r;
    private final m s;
    private CountTextView t;
    private List<l> u;
    private int v;
    private CountTextView w;
    private List<l> x;
    private boolean y;
    private boolean z;

    private boolean P(a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, i, false, 22025);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return aVar != null && aVar.f16133a > 0 && TextUtils.equals(SimpleDateFormat.getDateInstance().format(Long.valueOf(aVar.f16133a)), SimpleDateFormat.getDateInstance().format(Long.valueOf(System.currentTimeMillis())));
    }

    private CountTextView.a Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, i, false, 22030);
        if (c.f1422a) {
            return (CountTextView.a) c.b;
        }
        return new CountTextView.a(this) { // from class: com.xunmeng.pinduoduo.goods.q.c.d
            private final b b;

            @Override // com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView.a
            public void a(int i2) {
                this.b.n(i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
    }

    private boolean R() {
        CountTextView countTextView;
        CountTextView countTextView2;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, i, false, 22033);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<l> list = this.u;
        if (list != null && (countTextView2 = this.t) != null) {
            this.t.setText(ae.i(countTextView2, list, 15, false, 0, 15 - this.v));
            z = true;
        }
        List<l> list2 = this.x;
        if (list2 != null && (countTextView = this.w) != null) {
            this.w.setText(ae.i(countTextView, list2, 13, false, 0, 0));
            return true;
        }
        return z;
    }

    private boolean S(List<l> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, i, false, 22034);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (list == null) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            if (((l) V.next()).g == 4) {
                return true;
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, i, false, 22013);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        m mVar = this.s;
        if (mVar == null || TextUtils.isEmpty(mVar.u())) {
            return true;
        }
        String u = this.s.u();
        a aVar = (a) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.goods.helper.c.e().g(), a.class);
        if (P(aVar)) {
            List<String> b = aVar.b();
            if (b == null || !b.contains(u)) {
                return b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(b) >= this.j;
            }
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void c() {
        m mVar;
        if (!com.android.efix.d.c(new Object[0], this, i, false, 22019).f1422a && (mVar = this.s) != null && !TextUtils.isEmpty(mVar.u())) {
            String u = this.s.u();
            a aVar = (a) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.goods.helper.c.e().g(), a.class);
            if (P(aVar)) {
                List<String> b = aVar.b();
                if (b != null) {
                    b.add(u);
                }
                com.xunmeng.pinduoduo.goods.helper.c.e().h(JSONFormatUtils.toJson(new a(b, System.currentTimeMillis())));
                return;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(u);
            com.xunmeng.pinduoduo.goods.helper.c.e().h(JSONFormatUtils.toJson(new a(arrayList, System.currentTimeMillis())));
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void e(String str) {
        List<l> list;
        if (!com.android.efix.d.c(new Object[]{str}, this, i, false, 22000).f1422a && this.D != null && this.E != null && this.r != null && this.F != null) {
            this.t = (CountTextView) this.F.findViewById(R.id.pdd_res_0x7f09164f);
            CountTextView countTextView = (CountTextView) this.F.findViewById(R.id.pdd_res_0x7f09164e);
            this.w = countTextView;
            if (this.t != null && countTextView != null) {
                this.u = this.r.d();
                this.x = this.r.e();
                List<l> list2 = this.u;
                if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0 && (list = this.x) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                    this.y = S(this.u);
                    this.z = S(this.x);
                    this.t.setText(ae.i(this.t, this.u, 15, false, 0, 0));
                    this.w.setText(ae.i(this.w, this.x, 13, false, 0, 0));
                    int displayWidth = ((ScreenUtil.getDisplayWidth() - com.xunmeng.pinduoduo.goods.utils.a.A) - com.xunmeng.pinduoduo.goods.utils.a.K) - ScreenUtil.dip2px(98.0f);
                    int D = ay.D(displayWidth, this.t, 15, 12);
                    int D2 = ay.D(displayWidth, this.w, 13, 12);
                    if (D >= 13 && D2 >= 13) {
                        if (D < 15) {
                            this.t.setText(ae.i(this.t, this.u, 15, false, 0, 15 - D));
                            this.v = D;
                        }
                        ThreadPool.getInstance().uiTaskDelayWithView(this.D, ThreadBiz.Goods, "GoodsDetail.GoodsGoFrontTip#showPopup", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.q.c.c

                            /* renamed from: a  reason: collision with root package name */
                            private final b f16134a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f16134a.o();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16134a = this;
                            }
                        }, this.G);
                        this.E.observeSceneEvent(this);
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 22012).f1422a || this.B == null) {
            return;
        }
        this.B.dismiss();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (!com.android.efix.d.c(new Object[]{message}, this, i, false, 22031).f1422a && message.what == 0) {
            if (this.O.hasMessages(0)) {
                this.O.removeMessages(0);
            }
            if (R()) {
                this.O.sendEmptyMessageDelayed("GoodsGoFrontTip#mCountDownStart", 0, 500L);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public View k(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, i, false, 21998);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (!x.a(context)) {
            return null;
        }
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0765, (ViewGroup) null);
    }

    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public int l(int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, i, false, 22009);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i2 - ScreenUtil.dip2px(80.0f);
    }

    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void m() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 22039).f1422a) {
            return;
        }
        super.m();
        this.O.removeMessages(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(int i2) {
        if (i2 == 0) {
            this.O.sendEmptyMessageDelayed("GoodsGoFrontTip#mCountDownStart", 0, 500L);
        } else if (this.O.hasMessages(0)) {
            this.O.removeMessages(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        String str;
        if (this.D != null && this.F != null && this.E != null && x.b(this.D.getContext()) && u.ai(this.D)) {
            if (!this.I && !this.J.get() && this.r != null) {
                PopupWindow popupWindow = new PopupWindow();
                com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
                this.B = popupWindow;
                this.B.setWidth(-1);
                this.B.setHeight(ScreenUtil.dip2px(71.0f));
                this.B.setContentView(this.F);
                int[] iArr = new int[2];
                this.D.getLocationOnScreen(iArr);
                k kVar = this.r.f15794a;
                ImageView imageView = (ImageView) this.F.findViewById(R.id.pdd_res_0x7f09164d);
                if (kVar != null && !TextUtils.isEmpty(kVar.f15811a) && imageView != null) {
                    GlideUtils.with(this.C).load(kVar.f15811a).into(imageView);
                    if (kVar.c > 0 && kVar.b > 0) {
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.height = ScreenUtil.dip2px(kVar.c);
                        layoutParams.width = ScreenUtil.dip2px(kVar.b);
                        imageView.setLayoutParams(layoutParams);
                    }
                }
                ImageView imageView2 = (ImageView) this.F.findViewById(R.id.pdd_res_0x7f0904eb);
                k kVar2 = this.r.c;
                if (kVar2 != null && !TextUtils.isEmpty(kVar2.f15811a) && imageView2 != null) {
                    GlideUtils.with(this.C).load(this.r.c.f15811a).into(imageView2);
                    imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.q.c.e

                        /* renamed from: a  reason: collision with root package name */
                        private final b f16135a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f16135a.q(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16135a = this;
                        }
                    });
                }
                CountTextView countTextView = this.t;
                if (countTextView != null && this.y) {
                    countTextView.setCountListener(Q());
                }
                CountTextView countTextView2 = this.w;
                if (countTextView2 != null && this.z) {
                    countTextView2.setCountListener(Q());
                }
                PddButtonDesign pddButtonDesign = (PddButtonDesign) this.F.findViewById(R.id.pdd_res_0x7f09164c);
                if (pddButtonDesign != null) {
                    pddButtonDesign.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.q.c.f

                        /* renamed from: a  reason: collision with root package name */
                        private final b f16136a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f16136a.p(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16136a = this;
                        }
                    });
                    if (TextUtils.isEmpty(this.r.b)) {
                        str = ImString.getString((int) R.string.goods_detail_text_join_group);
                    } else {
                        str = this.r.b;
                    }
                    pddButtonDesign.setText(str);
                }
                c();
                try {
                    this.B.showAtLocation(this.D, 53, 0, l(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)));
                    this.E.postDelayedMustExecute(this.H, new com.xunmeng.pinduoduo.goods.l.b(this.B, this));
                    this.I = true;
                    a();
                    return;
                } catch (Exception e) {
                    Logger.logE("GoodsDetail.GoodsGoFrontTip", "showPopup(), e = " + e, "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.a(54411, "GoodsMomentsPopupTip Exception", com.pushsdk.a.d + e);
                    return;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lj", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074k7", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(View view) {
        am.e(this.s, null);
    }

    public b(Context context, View view, m mVar, com.xunmeng.pinduoduo.goods.entity.b bVar) {
        super(context, view);
        this.j = 3;
        this.v = 15;
        this.y = false;
        this.z = false;
        this.O = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);
        this.s = mVar;
        this.K = false;
        this.H = 5000L;
        this.r = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        m();
    }
}
