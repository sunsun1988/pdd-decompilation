package com.xunmeng.pinduoduo.social.common.view.switchpanel;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelStrategy;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o extends com.xunmeng.pinduoduo.widget.c {

    /* renamed from: a  reason: collision with root package name */
    public k f22206a;
    public com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e b;
    public boolean c;
    public KeyboardMonitor d;
    public com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b e;
    public com.xunmeng.pinduoduo.social.common.view.q g;
    public com.xunmeng.pinduoduo.social.common.view.q h;
    public com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b i;
    public TextWatcher j;
    private ViewGroup t;
    private String u;

    private void w() {
        Window window;
        View decorView;
        if (Build.VERSION.SDK_INT >= 23 && (window = getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        k kVar = this.f22206a;
        if (kVar != null) {
            kVar.j(true);
        }
        super.cancel();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752t", "0");
    }

    public String k() {
        EditText etInput;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.b;
        if (eVar == null || (etInput = eVar.getEtInput()) == null) {
            return null;
        }
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(etInput.getText().toString());
        etInput.setText(com.pushsdk.a.d);
        return l;
    }

    public void l(String str) {
        this.u = str;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.b;
        if (eVar != null && eVar.getEtInput() != null) {
            this.b.getEtInput().setHint(str);
        }
    }

    public int m() {
        ViewGroup viewGroup = this.t;
        if (viewGroup == null) {
            return 0;
        }
        return viewGroup.getTop();
    }

    public void n(List<CommentPostcard> list) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.b;
        if (eVar != null) {
            eVar.n(list);
        }
    }

    public void o(String str) {
        EditText etInput;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.b;
        if (eVar != null && (etInput = eVar.getEtInput()) != null && str != null) {
            etInput.setText(str);
            etInput.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        }
    }

    public void p(int i) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.b;
        if (eVar != null) {
            eVar.g(i);
        }
    }

    public o(Context context) {
        super(context, R.style.pdd_res_0x7f110263);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.BaseDialog");
        q();
        setContentView(R.layout.pdd_res_0x7f0c056b);
        v();
    }

    private void v() {
        View findViewById = findViewById(R.id.pdd_res_0x7f0913cd);
        if (findViewById != null) {
            findViewById.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.q
                private final o b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.r(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                }
            });
        }
        this.t = (ViewGroup) findViewById(R.id.pdd_res_0x7f090ea0);
        this.b = (com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e) findViewById(R.id.pdd_res_0x7f09095a);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        k kVar = this.f22206a;
        if (kVar != null) {
            kVar.j(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w();
        com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a aVar = new com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a((BottomBoardContainer) findViewById(R.id.pdd_res_0x7f090352));
        if (this.d == null) {
            this.d = new KeyboardMonitor(getContext());
        }
        if (this.b == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751Y", "0");
            dismiss();
            return;
        }
        this.f22206a = r.b(getWindow()).s(this.b).n(this.d).w(this.u).p(this.e).r(this.j).x(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.p

            /* renamed from: a  reason: collision with root package name */
            private final o f22207a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22207a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22207a = this;
            }
        }).l(this.c).t(aVar).q(this.h).o(this.g).m(this.i).u(PanelStrategy.MODE_DIALOG);
    }

    public void q() {
        if (!com.xunmeng.pinduoduo.arch.config.m.j().x("ab_social_upgrade_window_type_6570", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752N", "0");
            return;
        }
        Window window = getWindow();
        if (window == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752O", "0");
        } else {
            window.setType(99);
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.c, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        k kVar = this.f22206a;
        if (kVar != null) {
            kVar.h();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752j", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(View view) {
        cancel();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        cancel();
    }
}
