package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u extends com.xunmeng.pinduoduo.aop_defensor.o {

    /* renamed from: a  reason: collision with root package name */
    public a f16298a;
    private Context m;
    private TextView n;
    private TextView o;
    private TextView p;
    private View q;
    private TextView r;
    private View s;
    private String t;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void e();

        void f();

        void g();

        void h();
    }

    protected void b(Context context, int i, int i2) {
        this.m = context;
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        setContentView(inflate);
        this.n = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b14);
        this.o = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b15);
        this.p = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091783);
        this.q = inflate.findViewById(R.id.pdd_res_0x7f090f51);
        this.r = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b1c);
        this.s = inflate.findViewById(R.id.pdd_res_0x7f091b4f);
        if (NewAppConfig.e()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.q, 8);
        } else {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(3253696).h("goods_id", this.t).o().p();
        }
        this.q.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.widget.v

            /* renamed from: a  reason: collision with root package name */
            private final u f16299a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16299a.l(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16299a = this;
            }
        });
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.widget.w

            /* renamed from: a  reason: collision with root package name */
            private final u f16300a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16300a.k(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16300a = this;
            }
        });
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.m).b(673600).h("goods_id", this.t).o().p();
        this.o.setVisibility(0);
        String format = ImString.format(R.string.goods_detail_picture_save_all, Integer.valueOf(i2));
        com.xunmeng.pinduoduo.rich.g.a(format).f(com.xunmeng.pinduoduo.aop_defensor.l.m(format) - (com.xunmeng.pinduoduo.aop_defensor.l.m(String.valueOf(i2)) + 3), com.xunmeng.pinduoduo.aop_defensor.l.m(format), -2085340).q(this.o);
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.widget.x

            /* renamed from: a  reason: collision with root package name */
            private final u f16301a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16301a.j(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16301a = this;
            }
        });
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.widget.y

            /* renamed from: a  reason: collision with root package name */
            private final u f16302a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16302a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16302a = this;
            }
        });
        this.p.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.widget.z

            /* renamed from: a  reason: collision with root package name */
            private final u f16303a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16303a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16303a = this;
            }
        });
    }

    public void c(int i) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.n, i);
    }

    public void d(int i) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.o, i);
    }

    public void e(int i) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.q, i);
    }

    public void f(int i) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.s, i);
    }

    public void g(String str) {
        com.xunmeng.pinduoduo.goods.utils.b.r(this.r, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        a aVar = this.f16298a;
        if (aVar != null) {
            aVar.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.m).b(673600).h("goods_id", this.t).n().p();
        a aVar = this.f16298a;
        if (aVar != null) {
            aVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.m).b(3237573).h("goods_id", this.t).n().p();
        a aVar = this.f16298a;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        a aVar = this.f16298a;
        if (aVar != null) {
            aVar.h();
        }
    }

    public u(Context context, int i, String str) {
        super(context, R.style.pdd_res_0x7f110214);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.t = str;
        b(context, R.layout.pdd_res_0x7f0c07cd, i);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (!com.xunmeng.pinduoduo.util.x.a(getContext())) {
            return;
        }
        super.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        dismiss();
    }
}
