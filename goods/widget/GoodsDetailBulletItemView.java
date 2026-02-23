package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.bubble.a;
import com.xunmeng.pinduoduo.goods.entity.e;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsDetailBulletItemView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    final PddHandler f16242a;
    final com.xunmeng.pinduoduo.threadpool.an b;
    private View f;
    private NearbyViewWithText g;
    private TextView h;
    private List<a.C0663a> i;
    private int j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void e() {
        this.f16242a.removeCallbacks(this.b);
        List<a.C0663a> list = this.i;
        if (list == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, com.xunmeng.pinduoduo.goods.util.b.a(list, this.h, true, false));
        this.h.setSingleLine();
        this.f16242a.postDelayed("GoodsDetailBulletItemView#countDownAction", this.b, 300L);
    }

    public void c(e.a aVar) {
        boolean z;
        int i;
        int i2;
        if (aVar == null) {
            return;
        }
        List<String> a2 = aVar.a();
        List<a.C0663a> b = aVar.b();
        if (a2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(a2) > 0) {
            this.g.o(a2, null);
            this.g.setVisibility(0);
            i = (com.xunmeng.pinduoduo.goods.utils.a.l * (com.xunmeng.pinduoduo.aop_defensor.l.u(a2) + 1)) + com.xunmeng.pinduoduo.goods.utils.a.f;
            z = true;
        } else {
            this.g.setVisibility(8);
            z = false;
            i = 0;
        }
        this.h.setMaxWidth(((ScreenUtil.getDisplayWidth() - com.xunmeng.pinduoduo.goods.utils.a.Y) - i) - this.j);
        if (this.h.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
            if (z) {
                i2 = com.xunmeng.pinduoduo.goods.utils.a.d;
            } else {
                i2 = com.xunmeng.pinduoduo.goods.utils.a.k;
            }
            marginLayoutParams.leftMargin = i2;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, com.xunmeng.pinduoduo.goods.util.b.a(b, this.h, true, false));
        if (com.xunmeng.pinduoduo.goods.util.b.b(b)) {
            this.i = b;
            e();
            return;
        }
        this.i = null;
        d();
    }

    public void d() {
        this.f16242a.removeCallbacks(this.b);
    }

    public GoodsDetailBulletItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16242a = HandlerBuilder.getMainHandler(ThreadBiz.Goods);
        this.b = new com.xunmeng.pinduoduo.threadpool.an(this) { // from class: com.xunmeng.pinduoduo.goods.widget.r

            /* renamed from: a  reason: collision with root package name */
            private final GoodsDetailBulletItemView f16295a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16295a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16295a = this;
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return com.xunmeng.pinduoduo.threadpool.ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return com.xunmeng.pinduoduo.threadpool.ao.b(this);
            }
        };
        k(context, attributeSet);
    }

    public GoodsDetailBulletItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f16242a = HandlerBuilder.getMainHandler(ThreadBiz.Goods);
        this.b = new com.xunmeng.pinduoduo.threadpool.an(this) { // from class: com.xunmeng.pinduoduo.goods.widget.s

            /* renamed from: a  reason: collision with root package name */
            private final GoodsDetailBulletItemView f16296a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16296a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16296a = this;
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return com.xunmeng.pinduoduo.threadpool.ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return com.xunmeng.pinduoduo.threadpool.ao.b(this);
            }
        };
        k(context, attributeSet);
    }

    private void k(Context context, AttributeSet attributeSet) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c07ed, (ViewGroup) this, true);
        this.f = inflate;
        this.g = (NearbyViewWithText) inflate.findViewById(R.id.pdd_res_0x7f0903b8);
        this.h = (TextView) this.f.findViewById(R.id.pdd_res_0x7f0903b6);
        this.g.q(18, 0, 0, false);
    }

    public void setExtraSpace(int i) {
        this.j = i;
    }
}
