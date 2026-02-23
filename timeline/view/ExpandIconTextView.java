package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.AppCompatTextView;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.tencent.mars.xlog.PLog;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ExpandIconTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    boolean f24955a;
    private int e;
    private int f;
    private SpannableString g;
    private String h;

    public ExpandIconTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void i() {
        String str = this.h;
        try {
            this.g = new SpannableString(str);
            Drawable drawable = getResources().getDrawable(R.drawable.pdd_res_0x7f070456);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.g.setSpan(new com.xunmeng.pinduoduo.rich.span.f(drawable), 0, str.length(), 33);
        } catch (Exception e) {
            this.g = null;
            PLog.i("ExpandIconTextView", "initCloseEnd error message is %s", e);
        }
    }

    private Layout j(String str) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new StaticLayout(str, getPaint(), (this.e - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), false);
        }
        return new StaticLayout(str, getPaint(), (this.e - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public void setCloseText(String str) {
        if (this.g == null) {
            i();
        }
        if (this.g == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pX", "0");
            setText(str);
            return;
        }
        if (this.f != -1) {
            Layout j = j(str);
            int lineCount = j.getLineCount();
            int i = this.f;
            if (lineCount > i) {
                String l = com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, j.getLineEnd(i - 1)));
                Layout j2 = j(com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, j.getLineEnd(this.f - 1))) + "...  " + ((Object) this.g));
                while (j2.getLineCount() > this.f) {
                    int m = com.xunmeng.pinduoduo.aop_defensor.l.m(l) - 1;
                    if (Character.isLowSurrogate(l.charAt(m))) {
                        m--;
                    }
                    if (m < 0) {
                        break;
                    }
                    l = com.xunmeng.pinduoduo.aop_defensor.i.b(l, 0, m);
                    j2 = j(l + "...  " + ((Object) this.g));
                }
                this.f24955a = true;
                str = l + "...  ";
            } else {
                this.f24955a = false;
            }
        }
        setText(str);
        if (this.f24955a) {
            append(this.g);
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        this.f = i;
        super.setMaxLines(i);
    }

    public ExpandIconTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0;
        this.f = 1;
        this.g = null;
        this.h = "cc";
        this.f24955a = false;
    }

    public void b(int i, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Layout j = j(str);
        if (i != -1 && z && j.getLineCount() > i) {
            i++;
        }
        setMaxLines(i);
        if (z) {
            setText(str);
        } else {
            setCloseText(str);
        }
    }

    public void d(int i) {
        this.e = i;
    }
}
