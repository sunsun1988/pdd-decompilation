package com.xunmeng.pinduoduo.comment.j;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l implements View.OnClickListener {
    private View b;
    private TextView c;
    private Context d;

    public void a(boolean z) {
        int i;
        View view = this.b;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
    }

    public l(View view) {
        this.b = view.findViewById(R.id.pdd_res_0x7f0913f6);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f090399);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.b, 8);
        this.c.setOnClickListener(this);
        Context context = view.getContext();
        this.d = context;
        if ((context instanceof Activity) && (this.b.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
            int dip2px = ScreenUtil.dip2px(193.0f);
            marginLayoutParams.topMargin = ((com.xunmeng.pinduoduo.comment_base.c.d.a((Activity) this.d) - dip2px) / 2) - ScreenUtil.dip2px(46.0f);
            this.b.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.a() && view.getId() == R.id.pdd_res_0x7f090399) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073a6", "0");
            PermissionManager.goPermissionSettings(this.d);
        }
    }
}
