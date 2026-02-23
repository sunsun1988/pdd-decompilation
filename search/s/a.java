package com.xunmeng.pinduoduo.search.s;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.search.s.b;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.widget.b implements View.OnClickListener {
    private final b.a d;

    private void e() {
        TextView textView = (TextView) this.n.findViewById(R.id.pdd_res_0x7f0918f2);
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_search_hint_access_contact));
        }
        TextView textView2 = (TextView) this.n.findViewById(R.id.pdd_res_0x7f0919f1);
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.b, android.app.Dialog
    public void onBackPressed() {
        if (this.K) {
            super.onBackPressed();
        }
    }

    public a(Activity activity, int i, b.a aVar) {
        super(activity, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.AbstractStandardDialog");
        setCancelable(false);
        this.d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.b
    public void c() {
        super.c();
        b.a aVar = this.d;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0919f1) {
            dismiss();
            b.a aVar = this.d;
            if (aVar != null) {
                aVar.a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.b, com.xunmeng.pinduoduo.widget.c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e();
    }

    @Override // com.xunmeng.pinduoduo.widget.b
    protected int a() {
        return R.layout.pdd_res_0x7f0c0473;
    }

    @Override // com.xunmeng.pinduoduo.widget.b
    protected int b() {
        return com.xunmeng.pinduoduo.app_search_common.b.a.Z;
    }
}
