package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.OverseasOrderInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends a<OverseasOrderInfo> {
    private View g;
    private TextView h;
    private TextView i;
    private TextView j;

    public void e(OverseasOrderInfo overseasOrderInfo) {
        String string;
        int paintFlags;
        if (overseasOrderInfo == null) {
            c(this.g, false);
        } else if (!overseasOrderInfo.isValid()) {
            c(this.g, false);
        } else {
            TextView textView = this.h;
            if (overseasOrderInfo.isUnderline) {
                string = ImString.getString((int) R.string.wallet_pay_oversea_order_amount_origin);
            } else {
                string = ImString.getString((int) R.string.wallet_pay_oversea_order_amount_content);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, string);
            if (overseasOrderInfo.isUnderline) {
                paintFlags = this.i.getPaintFlags() | 16;
            } else {
                paintFlags = this.i.getPaintFlags() & (-17);
            }
            this.i.setPaintFlags(paintFlags);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, overseasOrderInfo.orderAmountContent);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, overseasOrderInfo.rateContent);
            c(this.g, true);
        }
    }

    public boolean f() {
        View view = this.g;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void d(View view) {
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091a19);
        this.g = view.findViewById(R.id.pdd_res_0x7f090cc5);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091108);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f0912e8);
    }

    public g(Fragment fragment) {
        super(fragment);
    }
}
