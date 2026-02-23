package com.xunmeng.pinduoduo.lego.v8.view.b;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.lego.log.d;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends o {
    private YogaLayoutV8 g;
    private com.xunmeng.pinduoduo.lego.v8.component.a h;
    private InterfaceC0706a i;
    private float j;
    private boolean k;
    private boolean l;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.view.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0706a {
        boolean a();
    }

    private void m() {
        com.xunmeng.pinduoduo.lego.v8.component.a aVar;
        if (this.g != null && (aVar = this.h) != null && aVar.getView() != null && this.h.getView().getParent() == null) {
            this.g.removeAllViews();
            YogaFlexLayout.a cacheLayoutParams = this.h.getCacheLayoutParams();
            n(cacheLayoutParams);
            this.g.addView(this.h.getView(), cacheLayoutParams);
        }
    }

    public void c(float f) {
        this.j = f;
        Window window = getWindow();
        if (window != null) {
            try {
                window.setDimAmount(this.j);
            } catch (Exception unused) {
                d.f("LegoDialog", "setDimAmount failed");
            }
        }
    }

    public void d(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        this.h = aVar;
        if (this.g != null) {
            m();
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC0706a interfaceC0706a = this.i;
        if (interfaceC0706a == null) {
            super.dismiss();
        } else if (interfaceC0706a.a()) {
        } else {
            super.dismiss();
        }
    }

    public a(Context context, float f) {
        super(context, R.style.pdd_res_0x7f110270);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.k = true;
        this.l = true;
        this.j = f;
    }

    private void n(YogaFlexLayout.a aVar) {
        if (!aVar.g()) {
            aVar.e(55, "100%");
        }
        if (!aVar.h()) {
            aVar.e(20, "100%");
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        YogaLayoutV8 yogaLayoutV8 = new YogaLayoutV8(getContext());
        this.g = yogaLayoutV8;
        yogaLayoutV8.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (this.h != null) {
            m();
        }
        setContentView(this.g);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.height = -1;
            attributes.width = com.xunmeng.pinduoduo.lego.v8.utils.b.l(getContext());
            window.setWindowAnimations(0);
            window.setDimAmount(this.j);
            if (this.k && Build.VERSION.SDK_INT >= 19) {
                window.addFlags(67108864);
            }
            if (this.l && Build.VERSION.SDK_INT >= 19) {
                window.addFlags(134217728);
            }
        }
        setCanceledOnTouchOutside(false);
    }

    public void a(boolean z) {
        this.k = z;
    }

    public void b(boolean z) {
        this.l = z;
    }

    public void f(InterfaceC0706a interfaceC0706a) {
        this.i = interfaceC0706a;
    }

    public void e() {
        super.dismiss();
    }
}
