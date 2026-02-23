package com.xunmeng.pinduoduo.wallet.common.a;

import android.content.Context;
import android.text.SpannableString;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static SpannableString a(CharSequence charSequence, Context context) {
        if (charSequence == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString(charSequence);
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < l.t(charSequence); i3++) {
            char charAt = charSequence.charAt(i3);
            if (i < i2) {
                if (charAt != '.' && charAt != ' ' && (charAt < '0' || charAt > '9')) {
                    i = i3 - 1;
                } else if (i3 == l.t(charSequence) - 1) {
                    i = i3;
                }
                if (i > i2) {
                    spannableString.setSpan(com.xunmeng.pinduoduo.widget.pay.a.c(context), i2, i + 1, 33);
                }
            }
            if (charAt == ImString.get(R.string.wallet_common_unit_RMB).charAt(0)) {
                i2 = i3;
            }
        }
        return spannableString;
    }
}
