package com.xunmeng.pinduoduo.review.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends o {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0809a f19912a;
    private Context j;
    private TextView k;
    private TextView l;
    private View m;
    private TextView n;
    private TextView o;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.review.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0809a {
        void w();

        void x();

        void y();
    }

    public static a b(Context context) {
        a aVar = new a(context);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.review.widget.IdiomBottomDialog");
        Window window = aVar.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.pdd_res_0x7f110220);
        }
        return aVar;
    }

    public void d(int i) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.m, i);
    }

    public void e(int i) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.o, i);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (!x.b(this.j)) {
            return;
        }
        super.show();
    }

    private a(Context context) {
        super(context, R.style.pdd_res_0x7f110214);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.j = context;
        c(context, R.layout.pdd_res_0x7f0c0458);
    }

    protected void c(Context context, int i) {
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        setContentView(inflate);
        this.k = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b14);
        this.l = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091783);
        this.m = inflate.findViewById(R.id.pdd_res_0x7f090f51);
        this.n = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b1c);
        this.o = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b4f);
        if (NewAppConfig.e()) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.m, 8);
        }
        com.xunmeng.pinduoduo.goods.utils.b.h(this.m, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.widget.b

            /* renamed from: a  reason: collision with root package name */
            private final a f19913a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19913a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19913a = this;
            }
        });
        com.xunmeng.pinduoduo.goods.utils.b.h(this.k, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.widget.c

            /* renamed from: a  reason: collision with root package name */
            private final a f19914a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19914a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19914a = this;
            }
        });
        com.xunmeng.pinduoduo.goods.utils.b.h(this.o, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.widget.d

            /* renamed from: a  reason: collision with root package name */
            private final a f19915a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19915a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19915a = this;
            }
        });
        com.xunmeng.pinduoduo.goods.utils.b.h(this.l, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.widget.e

            /* renamed from: a  reason: collision with root package name */
            private final a f19916a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19916a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19916a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        InterfaceC0809a interfaceC0809a;
        if (!aa.a() && (interfaceC0809a = this.f19912a) != null) {
            interfaceC0809a.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        InterfaceC0809a interfaceC0809a;
        if (!aa.a() && (interfaceC0809a = this.f19912a) != null) {
            interfaceC0809a.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        InterfaceC0809a interfaceC0809a;
        if (!aa.a() && (interfaceC0809a = this.f19912a) != null) {
            interfaceC0809a.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        dismiss();
    }
}
