package com.xunmeng.pinduoduo.deprecated.commonChat.common.widget;

import android.text.SpannableStringBuilder;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SpannableStringBuilderAllVer extends SpannableStringBuilder {
    public SpannableStringBuilderAllVer() {
        super(a.d);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilderAllVer append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        int length = length();
        return (SpannableStringBuilderAllVer) replace(length, length, charSequence, 0, l.t(charSequence));
    }

    @Override // android.text.SpannableStringBuilder
    public SpannableStringBuilderAllVer append(CharSequence charSequence, Object obj, int i) {
        if (charSequence == null) {
            return this;
        }
        int length = length();
        append(charSequence);
        setSpan(obj, length, length(), i);
        return this;
    }

    public SpannableStringBuilderAllVer(CharSequence charSequence) {
        super(charSequence, 0, l.t(charSequence));
    }

    public SpannableStringBuilderAllVer(CharSequence charSequence, int i, int i2) {
        super(charSequence, i, i2);
    }
}
