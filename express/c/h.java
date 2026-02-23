package com.xunmeng.pinduoduo.express.c;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.express.entry.NewTrace;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends RecyclerView.ViewHolder {
    private LinearLayout c;
    private TextView d;
    private IconSVGView e;

    public void a(List<NewTrace> list, final com.xunmeng.pinduoduo.express.interfaces.e eVar, int i, boolean z) {
        String str;
        float f;
        if (eVar != null && list != null && z) {
            com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
            final String string = ImString.getString((int) R.string.app_express_expand_text);
            final String string2 = ImString.getString((int) R.string.app_express_close_text);
            TextView textView = this.d;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > i) {
                str = string2;
            } else {
                str = string;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            ViewPropertyAnimator animate = this.e.animate();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > i) {
                f = 270.0f;
            } else {
                f = 90.0f;
            }
            animate.rotation(f).setDuration(0L).start();
            this.c.setOnClickListener(new View.OnClickListener(this, string, eVar, string2) { // from class: com.xunmeng.pinduoduo.express.c.i

                /* renamed from: a  reason: collision with root package name */
                private final h f14752a;
                private final String b;
                private final com.xunmeng.pinduoduo.express.interfaces.e c;
                private final String d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f14752a.b(this.b, this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14752a = this;
                    this.b = string;
                    this.c = eVar;
                    this.d = string2;
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(String str, com.xunmeng.pinduoduo.express.interfaces.e eVar, String str2, View view) {
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(this.d.getText().toString());
        PLog.logI("ExpressFoldHolder", "click " + l, "0");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, l)) {
            eVar.H(1);
            NewEventTrackerUtils.with(view.getContext()).pageElSn(303818).click().track();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, l)) {
            eVar.H(2);
            NewEventTrackerUtils.with(view.getContext()).pageElSn(312811).click().track();
        }
    }

    public h(View view) {
        super(view);
        this.c = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e4b);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091860);
        this.e = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a76);
    }
}
