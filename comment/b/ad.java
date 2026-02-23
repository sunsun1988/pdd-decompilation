package com.xunmeng.pinduoduo.comment.b;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ad extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public FlexibleTextView f13418a;
    public boolean b;
    private String g;

    public void d(boolean z) {
        String str;
        this.b = z;
        this.f13418a.setSelected(z);
        com.xunmeng.pinduoduo.amui.flexibleview.a.b render = this.f13418a.getRender();
        if (this.b) {
            str = "#E02E24";
        } else {
            str = "#E2E2E2";
        }
        render.ab(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, com.xunmeng.pinduoduo.comment.interfaces.a aVar, View view) {
        Logger.logI("Comment.PhraseItemHolder", "onClick.comment phrase:" + this.g, "0");
        if (!TextUtils.isEmpty(this.g)) {
            if (i == 3) {
                if (!this.b) {
                    aVar.L(this.g, true);
                }
            } else if (i == 0) {
                aVar.K(this.g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(com.xunmeng.pinduoduo.comment.interfaces.a aVar, View view) {
        Logger.logI("Comment.PhraseItemHolder", "onClick.comment phrase:" + this.g, "0");
        if (!TextUtils.isEmpty(this.g)) {
            aVar.K(this.g);
        }
    }

    public ad(View view, final int i, final com.xunmeng.pinduoduo.comment.interfaces.a aVar) {
        super(view);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0917c6);
        this.f13418a = flexibleTextView;
        flexibleTextView.setOnClickListener(new View.OnClickListener(this, i, aVar) { // from class: com.xunmeng.pinduoduo.comment.b.af

            /* renamed from: a  reason: collision with root package name */
            private final ad f13420a;
            private final int b;
            private final com.xunmeng.pinduoduo.comment.interfaces.a c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f13420a.e(this.b, this.c, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13420a = this;
                this.b = i;
                this.c = aVar;
            }
        });
    }

    public ad(View view, final com.xunmeng.pinduoduo.comment.interfaces.a aVar) {
        super(view);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0917c6);
        this.f13418a = flexibleTextView;
        flexibleTextView.setOnClickListener(new View.OnClickListener(this, aVar) { // from class: com.xunmeng.pinduoduo.comment.b.ae

            /* renamed from: a  reason: collision with root package name */
            private final ad f13419a;
            private final com.xunmeng.pinduoduo.comment.interfaces.a b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f13419a.f(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13419a = this;
                this.b = aVar;
            }
        });
    }

    public void c(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.g = str;
        this.f13418a.setText(str);
        if (i == 3) {
            com.xunmeng.pinduoduo.amui.flexibleview.a.b render = this.f13418a.getRender();
            render.ad(com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
            render.V(com.xunmeng.pinduoduo.aop_defensor.h.a("#FDEFEE"));
            render.aJ(com.xunmeng.pinduoduo.aop_defensor.h.a("#C51E14"));
            render.aK(com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
        }
    }
}
