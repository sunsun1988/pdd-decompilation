package com.xunmeng.pinduoduo.login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.login.LoginFragment;
import com.xunmeng.pinduoduo.ui.widget.PICCDialog;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends PICCDialog {

    /* renamed from: a  reason: collision with root package name */
    public final String f17118a;
    public LoginFragment.a b;

    public i(Context context, int i, LoginFragment.a aVar) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.ui.widget.PICCDialog");
        this.f17118a = "LoginPICCDialog";
        this.b = aVar;
        c(context);
    }

    private void c(Context context) {
        setContentView(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02b6, (ViewGroup) null));
        View findViewById = findViewById(R.id.pdd_res_0x7f090fbe);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f091cbd);
        l.O((TextView) findViewById(R.id.pdd_res_0x7f09194f), ImString.getStringForAop(context, R.string.app_base_ui_picc_dialog_line_1));
        l.O((TextView) findViewById(R.id.pdd_res_0x7f091950), ImString.getStringForAop(context, R.string.app_base_ui_picc_dialog_line_2));
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (i.this.isShowing()) {
                    i.this.dismiss();
                    if (i.this.b == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ph", "0");
                        return;
                    } else {
                        i.this.b.c();
                        return;
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pi", "0");
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (i.this.isShowing()) {
                    i.this.dismiss();
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pe", "0");
                }
            }
        });
    }
}
