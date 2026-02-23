package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PriceView extends TextView {

    /* renamed from: a  reason: collision with root package name */
    private String f11398a;
    private float b;

    public PriceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public String getTemplate() {
        String str = this.f11398a;
        if (str == null) {
            return "¥${price}";
        }
        return str;
    }

    public PriceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cf);
        this.f11398a = obtainStyledAttributes.getString(1);
        this.b = obtainStyledAttributes.getFloat(0, getTextSize());
    }

    public void setPrice(long j) {
        setPrice(SourceReFormat.regularFormatPrice(j));
    }

    public void setPrice(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String replace = getTemplate().replace("${price}", str);
        int indexOf = getTemplate().indexOf("${price}");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(this.b)), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str) + indexOf, 18);
        setText(spannableStringBuilder);
    }

    public void setTemplate(String str) {
        this.f11398a = str;
    }
}
