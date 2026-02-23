package com.xunmeng.pinduoduo.app_address;

import android.content.Context;
import android.content.DialogInterface;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.app_address.e;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.AreaNewEntity;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.TextTabBar;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends o implements e.a, TextTabBar.b {

    /* renamed from: a  reason: collision with root package name */
    TextTabBar f6795a;
    ViewPager b;
    View c;
    public boolean d;
    public boolean e;
    private e o;
    private com.xunmeng.pinduoduo.app_address.a.a p;
    private final boolean q;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private Context j;
        private List<AreaNewEntity> k;
        private AreaNewEntity l;
        private AreaNewEntity m;
        private AreaNewEntity n;
        private d o;
        private com.xunmeng.pinduoduo.app_address.a.a p;
        private DialogInterface.OnDismissListener q;
        private String r;
        private String s;
        private boolean t;

        public a b(AreaNewEntity areaNewEntity, AreaNewEntity areaNewEntity2, AreaNewEntity areaNewEntity3) {
            this.l = areaNewEntity;
            this.m = areaNewEntity2;
            this.n = areaNewEntity3;
            return this;
        }

        public void f() {
            d dVar = new d(this.j);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.app_address.d_0");
            this.o = dVar;
            Window window = dVar.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (com.aimi.android.common.build.a.s) {
                window.setLayout(-1, -1);
                window.setBackgroundDrawableResource(17170445);
            } else {
                double displayHeight = ScreenUtil.getDisplayHeight();
                Double.isNaN(displayHeight);
                window.setLayout(-1, (int) (displayHeight * 0.63d));
            }
            attributes.dimAmount = 0.8f;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            this.o.l(this.k, this.r, this.s);
            this.o.g(this.l, this.m, this.n);
            this.o.m(this.p);
            this.o.setOnDismissListener(this.q);
            this.o.setCanceledOnTouchOutside(this.t);
            this.o.show();
        }

        public boolean g() {
            d dVar = this.o;
            if (dVar != null && dVar.isShowing()) {
                return true;
            }
            return false;
        }

        public a(Context context) {
            this.j = context;
        }

        public a a(List<AreaNewEntity> list) {
            this.k = list;
            return this;
        }

        public a c(String str) {
            this.r = str;
            return this;
        }

        public a d(String str) {
            this.s = str;
            return this;
        }

        public a e(com.xunmeng.pinduoduo.app_address.a.a aVar) {
            this.p = aVar;
            return this;
        }

        public a h(DialogInterface.OnDismissListener onDismissListener) {
            this.q = onDismissListener;
            return this;
        }

        public void i(boolean z) {
            this.t = z;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d(android.content.Context r2) {
        /*
            r1 = this;
            boolean r0 = com.aimi.android.common.build.a.s
            if (r0 == 0) goto L8
            r0 = 2131821092(0x7f110224, float:1.9274917E38)
            goto Lb
        L8:
            r0 = 2131821091(0x7f110223, float:1.9274915E38)
        Lb:
            r1.<init>(r2, r0)
            java.lang.String r2 = "android.app.Dialog"
            com.xunmeng.pinduoduo.router.h.a.c(r2)
            boolean r2 = com.xunmeng.pinduoduo.app_address.b.d()
            r1.q = r2
            r1.r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_address.d.<init>(android.content.Context):void");
    }

    public static a f(Context context) {
        return new a(context);
    }

    private void r() {
        int i;
        if (com.aimi.android.common.build.a.s) {
            i = R.layout.pdd_res_0x7f0c0088;
        } else {
            i = R.layout.pdd_res_0x7f0c0086;
        }
        setContentView(i);
        this.f6795a = (TextTabBar) findViewById(R.id.pdd_res_0x7f091615);
        this.b = (ViewPager) findViewById(R.id.pdd_res_0x7f091127);
        this.c = findViewById(R.id.pdd_res_0x7f0913e6);
        if (com.aimi.android.common.build.a.s) {
            double displayHeight = ScreenUtil.getDisplayHeight();
            Double.isNaN(displayHeight);
            ((ViewGroup.MarginLayoutParams) this.c.getLayoutParams()).setMargins(0, (int) (displayHeight * 0.37d), 0, 0);
        }
        this.f6795a.setViewPager(this.b);
        this.f6795a.setFillViewport(false);
        e eVar = new e();
        this.o = eVar;
        eVar.k(this);
        this.b.setAdapter(this.o);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_address.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d.this.cancel();
            }
        };
        IconView iconView = (IconView) findViewById(R.id.pdd_res_0x7f091783);
        iconView.setContentDescription(ImString.get(R.string.app_address_talk_back_close));
        iconView.setOnClickListener(onClickListener);
        this.c.setOnClickListener(onClickListener);
        u();
    }

    private void s(List<AreaNewEntity> list) {
        List<AreaNewEntity> children;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                AreaNewEntity areaNewEntity = (AreaNewEntity) V.next();
                if (areaNewEntity != null && (children = areaNewEntity.getChildren()) != null && !children.isEmpty()) {
                    Iterator V2 = l.V(children);
                    while (V2.hasNext()) {
                        AreaNewEntity areaNewEntity2 = (AreaNewEntity) V2.next();
                        if (areaNewEntity2 != null && areaNewEntity2.getIs_hide() == 1) {
                            List<AreaNewEntity> children2 = areaNewEntity2.getChildren();
                            Iterator V3 = l.V(children2);
                            while (V3.hasNext()) {
                                AreaNewEntity areaNewEntity3 = (AreaNewEntity) V3.next();
                                if (areaNewEntity3 != null) {
                                    areaNewEntity3.setHideCityEntity(areaNewEntity2);
                                    if (areaNewEntity3.getIs_hide() == 1) {
                                        children2.remove(areaNewEntity3);
                                    }
                                }
                            }
                            areaNewEntity2.setChildren(null);
                            children.remove(areaNewEntity2);
                            children.addAll(children2);
                        }
                    }
                }
            }
        }
    }

    private void t(List<AreaNewEntity> list, String str, String str2) {
        AreaNewEntity areaNewEntity;
        if (list != null && !TextUtils.isEmpty(str)) {
            Iterator V = l.V(list);
            while (true) {
                areaNewEntity = null;
                if (!V.hasNext()) {
                    break;
                }
                AreaNewEntity areaNewEntity2 = (AreaNewEntity) V.next();
                if (areaNewEntity2 != null && TextUtils.equals(areaNewEntity2.getId(), str)) {
                    t(areaNewEntity2.getChildren(), str2, null);
                    V.remove();
                    areaNewEntity = areaNewEntity2;
                    break;
                }
            }
            if (areaNewEntity != null) {
                l.C(list, 0, areaNewEntity);
            }
        }
    }

    private void u() {
        this.f6795a.j(this.o.i(), this);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.d) {
            return;
        }
        this.d = true;
        com.xunmeng.pinduoduo.app_base_ui.c.a.b(this.c, new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.app_address.d.3
            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                d.super.dismiss();
                d.this.e = false;
            }
        });
    }

    public void g(AreaNewEntity areaNewEntity, AreaNewEntity areaNewEntity2, AreaNewEntity areaNewEntity3) {
        this.o.j(areaNewEntity, areaNewEntity2, areaNewEntity3);
        u();
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void h(int i, TextView textView) {
        this.b.setCurrentItem(i);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Y4", "0");
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void i(int i, TextView textView) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Y5", "0");
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void j(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Y7", "0");
    }

    public void l(List<AreaNewEntity> list, String str, String str2) {
        if (this.q) {
            s(list);
        }
        t(list, str, str2);
        this.o.g(list);
        this.o.notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (this.e) {
            return;
        }
        this.e = true;
        super.show();
        com.xunmeng.pinduoduo.app_base_ui.c.a.a(this.c, new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.app_address.d.4
            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                d.this.d = false;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_address.e.a
    public void k(AreaNewEntity areaNewEntity, final int i) {
        com.xunmeng.pinduoduo.app_address.a.a aVar;
        u();
        if (i != 1 && i != 2) {
            if (i == 3 && (aVar = this.p) != null) {
                aVar.a(this.o.h(1), this.o.h(2), this.o.h(3));
                dismiss();
            }
        } else if (this.q && areaNewEntity != null && ((areaNewEntity.getChildren() == null || areaNewEntity.getChildren().isEmpty()) && areaNewEntity.getHideCityEntity() != null)) {
            com.xunmeng.pinduoduo.app_address.a.a aVar2 = this.p;
            if (aVar2 != null) {
                aVar2.a(this.o.h(1), areaNewEntity.getHideCityEntity(), this.o.h(2));
                dismiss();
            }
        } else {
            this.b.post(new Runnable() { // from class: com.xunmeng.pinduoduo.app_address.d.2
                @Override // java.lang.Runnable
                public void run() {
                    d.this.b.setCurrentItem(i, true);
                }
            });
        }
    }

    public void m(com.xunmeng.pinduoduo.app_address.a.a aVar) {
        this.p = aVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        dismiss();
    }
}
