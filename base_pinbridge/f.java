package com.xunmeng.pinduoduo.base_pinbridge;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends com.xunmeng.pinduoduo.widget.b implements View.OnClickListener {
    private final com.xunmeng.pinduoduo.web.j d;

    private void e() {
        l.O((TextView) this.n.findViewById(R.id.pdd_res_0x7f0918f2), ImString.get(R.string.app_base_pinbridge_hint_access_contact));
        ((TextView) this.n.findViewById(R.id.pdd_res_0x7f0919f1)).setOnClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.widget.b
    protected int b() {
        return ScreenUtil.dip2px(298.0f);
    }

    @Override // com.xunmeng.pinduoduo.widget.b, android.app.Dialog
    public void onBackPressed() {
        if (this.K) {
            super.onBackPressed();
        }
    }

    public f(Activity activity, int i, com.xunmeng.pinduoduo.web.j jVar) {
        super(activity, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.AbstractStandardDialog");
        setCancelable(false);
        this.d = jVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.b
    public void c() {
        super.c();
        com.xunmeng.pinduoduo.web.j jVar = this.d;
        if (jVar != null) {
            jVar.e(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0919f1) {
            dismiss();
            com.xunmeng.pinduoduo.web.j jVar = this.d;
            if (jVar != null) {
                jVar.e(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.b, com.xunmeng.pinduoduo.widget.c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // com.xunmeng.pinduoduo.widget.b
    protected int a() {
        return R.layout.pdd_res_0x7f0c0729;
    }
}
