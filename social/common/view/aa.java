package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aa extends com.xunmeng.pinduoduo.widget.a {
    private Context g;
    private String[] h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean c(int i, String[] strArr) {
        if (strArr.length > i) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean e(String[] strArr) {
        if (strArr.length > 0) {
            return true;
        }
        return false;
    }

    private String j() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).g(ab.f22175a).i(ac.f22176a).j(com.pushsdk.a.d);
    }

    private String k(final int i) {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(i) { // from class: com.xunmeng.pinduoduo.social.common.view.ad

            /* renamed from: a  reason: collision with root package name */
            private final int f22177a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return aa.c(this.f22177a, (String[]) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22177a = i;
            }
        }).i(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.social.common.view.ae

            /* renamed from: a  reason: collision with root package name */
            private final int f22178a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                com.xunmeng.pinduoduo.arch.foundation.b.f c;
                c = com.xunmeng.pinduoduo.arch.foundation.b.f.c(((String[]) obj)[this.f22178a]);
                return c;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22178a = i;
            }
        }).j(com.pushsdk.a.d);
    }

    public aa(Context context, String... strArr) {
        super(context, R.style.pdd_res_0x7f110264);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.AbstractAlertDialog");
        this.g = context;
        this.h = strArr;
    }

    private void i(Context context) {
        if (com.xunmeng.pinduoduo.util.a.c(context)) {
            dismiss();
        }
        if (getWindow() != null) {
            getWindow().setSoftInputMode(18);
            getWindow().setGravity(17);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.n.findViewById(R.id.tv_title), j());
        TextView[] textViewArr = {(TextView) this.n.findViewById(R.id.pdd_res_0x7f091649), (TextView) this.n.findViewById(R.id.pdd_res_0x7f09164a), (TextView) this.n.findViewById(R.id.pdd_res_0x7f09164b)};
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            String k = k(i2);
            if (!TextUtils.isEmpty(k)) {
                textViewArr[i].setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textViewArr[i], k);
            } else {
                textViewArr[i].setVisibility(8);
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.a, com.xunmeng.pinduoduo.widget.c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i(this.g);
    }

    @Override // com.xunmeng.pinduoduo.widget.a
    protected int a() {
        return R.layout.pdd_res_0x7f0c0552;
    }
}
