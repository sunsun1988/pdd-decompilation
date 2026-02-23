package com.xunmeng.pinduoduo.login.d;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.login.View.ProtocolView;
import com.xunmeng.pinduoduo.login.d.b;
import com.xunmeng.pinduoduo.login.entity.LoginChannel;
import com.xunmeng.pinduoduo.login.h;
import com.xunmeng.pinduoduo.ui.widget.PICCDialog;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Activity f17090a;
    public InterfaceC0709a b;
    public View c;
    private Context e;
    private List<com.xunmeng.pinduoduo.api_login.entity.b> f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0709a {
        void a(LoginChannel loginChannel, com.xunmeng.pinduoduo.api_login.entity.b bVar);

        void b();
    }

    private void g(Context context) {
        List<com.xunmeng.pinduoduo.api_login.entity.b> list = this.f;
        if (list != null && l.u(list) != 0) {
            View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02cd, (ViewGroup) null);
            this.c = inflate;
            setContentView(inflate);
            getWindow().setLayout(-1, -1);
            getWindow().setSoftInputMode(16);
            getWindow().setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.pdd_res_0x7f060089)));
            getWindow().setGravity(80);
            inflate.findViewById(R.id.pdd_res_0x7f0900b5).setOnClickListener(this);
            inflate.findViewById(R.id.pdd_res_0x7f090032).setOnClickListener(this);
            inflate.findViewById(R.id.pdd_res_0x7f090dd8).setOnClickListener(this);
            if (h.c()) {
                ((ProtocolView) inflate.findViewById(R.id.pdd_res_0x7f090fab)).setVisibility(0);
                inflate.findViewById(R.id.pdd_res_0x7f091c46).setOnClickListener(this);
            }
            Iterator V = l.V(this.f);
            while (V.hasNext()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073PP\u0005\u0007%s", "0", ((com.xunmeng.pinduoduo.api_login.entity.b) V.next()).e());
            }
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f09147e);
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f17090a));
            recyclerView.setAdapter(new b(this.f, new b.c() { // from class: com.xunmeng.pinduoduo.login.d.a.1
                @Override // com.xunmeng.pinduoduo.login.d.b.c
                public void b(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
                    if (a.this.b == null) {
                        return;
                    }
                    if (a.this.isShowing()) {
                        a.this.dismiss();
                    }
                    a.this.b.a(LoginChannel.SAVEDACCOUNT, bVar);
                }

                @Override // com.xunmeng.pinduoduo.login.d.b.c
                public void c() {
                    if (a.this.b == null) {
                        return;
                    }
                    if (a.this.isShowing()) {
                        a.this.dismiss();
                    }
                    a.this.b.a(LoginChannel.WX, null);
                }

                @Override // com.xunmeng.pinduoduo.login.d.b.c
                public void d() {
                    if (a.this.b == null) {
                        return;
                    }
                    if (a.this.isShowing()) {
                        a.this.dismiss();
                    }
                    a.this.b.a(LoginChannel.QQ, null);
                }

                @Override // com.xunmeng.pinduoduo.login.d.b.c
                public void e() {
                    if (a.this.b == null) {
                        return;
                    }
                    if (a.this.isShowing()) {
                        a.this.dismiss();
                    }
                    a.this.b.a(LoginChannel.PHONE, null);
                }

                @Override // com.xunmeng.pinduoduo.login.d.b.c
                public void f() {
                    PICCDialog pICCDialog = new PICCDialog(a.this.f17090a, R.style.pdd_res_0x7f11028a);
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.ui.widget.PICCDialog");
                    if (!a.this.f17090a.isFinishing()) {
                        pICCDialog.show();
                    }
                }
            }));
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073PA", "0");
    }

    public a(Context context, List<com.xunmeng.pinduoduo.api_login.entity.b> list) {
        super(context, R.style.pdd_res_0x7f110204);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.f17090a = (Activity) context;
        this.e = context;
        this.f = list;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC0709a interfaceC0709a;
        if (aa.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073PQ", "0");
            return;
        }
        int id = view.getId();
        if (id != R.id.pdd_res_0x7f0900b5 && id != R.id.pdd_res_0x7f090032) {
            if (id == R.id.pdd_res_0x7f091c46 && (interfaceC0709a = this.b) != null) {
                interfaceC0709a.b();
            }
        } else if (isShowing()) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(this.e);
    }

    public void d(InterfaceC0709a interfaceC0709a) {
        this.b = interfaceC0709a;
    }
}
