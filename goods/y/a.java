package com.xunmeng.pinduoduo.goods.y;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.l;
import com.xunmeng.pinduoduo.goods.entity.p;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.util.r;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final PddHandler f16308a = HandlerBuilder.getMainHandler(ThreadBiz.Goods);
    final an b = new an(this) { // from class: com.xunmeng.pinduoduo.goods.y.b

        /* renamed from: a  reason: collision with root package name */
        private final a f16313a;

        @Override // java.lang.Runnable
        public void run() {
            this.f16313a.n();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16313a = this;
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public String getSubName() {
            return ao.a(this);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public boolean isNoLog() {
            return ao.b(this);
        }
    };
    final an c = new an(this) { // from class: com.xunmeng.pinduoduo.goods.y.c

        /* renamed from: a  reason: collision with root package name */
        private final a f16314a;

        @Override // java.lang.Runnable
        public void run() {
            this.f16314a.o();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16314a = this;
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public String getSubName() {
            return ao.a(this);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public boolean isNoLog() {
            return ao.b(this);
        }
    };
    private Context p;
    private View q;
    private View r;
    private FlexibleConstraintLayout s;
    private ImageView t;
    private ImageView u;
    private TextView v;
    private TextView w;
    private p x;

    public static boolean i(List<l> list) {
        if (list == null) {
            return false;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            l lVar = (l) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (lVar != null && lVar.g == 4 && lVar.p > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void n() {
        if (this.f16308a != null && this.b != null) {
            p pVar = this.x;
            if (pVar != null && pVar.f() != null) {
                y(this.x.f());
                this.f16308a.postDelayed("GoodsDetail.GoodsPullDownTitle#startFirstLineCountDownAction", this.b, 50L);
                return;
            }
            this.f16308a.removeCallbacks(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void o() {
        if (this.f16308a != null && this.c != null) {
            p pVar = this.x;
            if (pVar != null && pVar.g() != null) {
                z(this.x.g());
                this.f16308a.postDelayed("GoodsDetail.GoodsPullDownTitle#startFirstLineCountDownAction", this.c, 50L);
                return;
            }
            this.f16308a.removeCallbacks(this.c);
        }
    }

    private void y(List<l> list) {
        TextView textView;
        if (this.q != null && (textView = this.v) != null && list != null) {
            ay.t(this.v, ae.h(textView, list, 16, false, 3));
            float measuredWidth = this.q.getMeasuredWidth();
            if (measuredWidth == 0.0f) {
                measuredWidth = com.xunmeng.pinduoduo.goods.utils.a.aL;
            }
            if (ay.g(this.v) > measuredWidth) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (true) {
                    if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                        if (((l) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).g == 5) {
                            break;
                        }
                        i++;
                    } else {
                        i = 0;
                        break;
                    }
                }
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add((l) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2));
                }
                ay.t(this.v, ae.h(this.v, arrayList, 14, false, 3));
            }
            int g = ay.g(this.v);
            Logger.logI("GoodsDetail.GoodsPullDownTitle", "tvFirstLine textViewWidth= " + g + " maxWidth= " + measuredWidth, "0");
            if (g > measuredWidth) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.v, 8);
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.v, 0);
            }
        }
    }

    private void z(List<l> list) {
        TextView textView;
        if (this.q != null && (textView = this.w) != null && list != null) {
            ay.t(this.w, ae.h(textView, list, 14, false, 3));
            float measuredWidth = this.q.getMeasuredWidth();
            if (measuredWidth == 0.0f) {
                measuredWidth = com.xunmeng.pinduoduo.goods.utils.a.aL;
            }
            if (ay.g(this.w) > measuredWidth) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (true) {
                    if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                        if (((l) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).g == 5) {
                            break;
                        }
                        i++;
                    } else {
                        i = 0;
                        break;
                    }
                }
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add((l) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2));
                }
                ay.t(this.w, ae.h(this.w, arrayList, 14, false, 3));
            }
            int g = ay.g(this.w);
            Logger.logI("GoodsDetail.GoodsPullDownTitle", "tvSecondLine textViewWidth= " + g + " maxWidth= " + measuredWidth, "0");
            if (g > measuredWidth) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.w, 8);
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.w, 0);
            }
        }
    }

    public void d(Context context, ViewStub viewStub, ViewStub viewStub2) {
        this.p = context;
        viewStub2.setLayoutResource(R.layout.pdd_res_0x7f0c07cc);
        this.r = viewStub2.inflate();
        viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c07cb);
        View inflate = viewStub.inflate();
        this.q = inflate;
        if (inflate != null && this.r != null) {
            this.v = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09187f);
            this.w = (TextView) this.q.findViewById(R.id.pdd_res_0x7f091b27);
            this.s = (FlexibleConstraintLayout) this.r.findViewById(R.id.pdd_res_0x7f09065c);
            this.t = (ImageView) this.r.findViewById(R.id.pdd_res_0x7f090bb1);
            this.u = (ImageView) this.r.findViewById(R.id.pdd_res_0x7f090bb2);
            ay.l(this.s, com.xunmeng.pinduoduo.goods.utils.a.W + ScreenUtil.getStatusBarHeight(context));
        }
    }

    public void e(p pVar) {
        ImageView imageView;
        this.x = pVar;
        if (this.q != null && pVar != null) {
            y(pVar.f());
            z(this.x.g());
            if (this.s != null && !TextUtils.isEmpty(this.x.f15825a)) {
                this.s.setBackgroundColor(r.b(this.x.f15825a, -1));
            }
            String str = pVar.b;
            if (!TextUtils.isEmpty(str) && (imageView = this.t) != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                GlideUtils.with(this.p).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).load(str).diskCacheStrategy(DiskCacheStrategy.RESULT).into(this.t);
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.t, 8);
            }
            if (this.u != null && this.x.c != null) {
                l lVar = this.x.c;
                ay.m(this.u, ScreenUtil.dip2px(lVar.j));
                ay.l(this.u, ScreenUtil.dip2px(lVar.i));
                ay.q(this.u, ScreenUtil.dip2px(pVar.e));
                ay.p(this.u, ScreenUtil.dip2px(pVar.d));
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.u, 0);
                GlideUtils.with(this.p).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(lVar.n).diskCacheStrategy(DiskCacheStrategy.RESULT).into(this.u);
                return;
            }
            com.xunmeng.pinduoduo.goods.utils.b.j(this.u, 8);
        }
    }

    public void f(float f) {
        com.xunmeng.pinduoduo.goods.utils.b.n(this.q, f);
        com.xunmeng.pinduoduo.goods.utils.b.n(this.r, f);
    }

    public void h() {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.q, 0);
        com.xunmeng.pinduoduo.goods.utils.b.j(this.r, 0);
        m();
    }

    public void j() {
        an anVar;
        PddHandler pddHandler = this.f16308a;
        if (pddHandler != null && (anVar = this.b) != null) {
            pddHandler.removeCallbacks(anVar);
        }
    }

    public void k() {
        an anVar;
        PddHandler pddHandler = this.f16308a;
        if (pddHandler != null && (anVar = this.c) != null) {
            pddHandler.removeCallbacks(anVar);
        }
    }

    public void m() {
        p pVar = this.x;
        if (pVar != null) {
            if (i(pVar.f())) {
                n();
            } else {
                j();
            }
        }
        p pVar2 = this.x;
        if (pVar2 != null) {
            if (i(pVar2.g())) {
                o();
            } else {
                k();
            }
        }
    }

    public void g() {
        l();
        com.xunmeng.pinduoduo.goods.utils.b.j(this.q, 8);
        com.xunmeng.pinduoduo.goods.utils.b.j(this.r, 8);
    }

    public void l() {
        j();
        k();
    }
}
