package com.xunmeng.pinduoduo.amui.ellipsize;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EllipsizeTextView extends FlexibleTextView {

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f6393a;
    private CharSequence b;
    private int d;
    private int e;
    private boolean f;
    private boolean g;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class a<T extends Comparable<? super T>> {
        private final T c;
        private final T d;

        public boolean b(T t) {
            boolean z;
            boolean z2;
            if (t.compareTo(this.c) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (t.compareTo(this.d) < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2) {
                return true;
            }
            return false;
        }

        public a(T t, T t2) {
            this.c = t;
            this.d = t2;
            if (t.compareTo(t2) <= 0) {
                return;
            }
            throw new IllegalArgumentException("lower must be less than or equal to upper");
        }

        public T a() {
            return this.c;
        }
    }

    private a<Integer> m(List<a<Integer>> list, int i) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                a<Integer> aVar = (a) V.next();
                if (aVar.b(Integer.valueOf(i))) {
                    return aVar;
                }
            }
        }
        return null;
    }

    private void j(Layout layout) {
        CharSequence charSequence = this.b;
        CharSequence c = i.c(charSequence, l.t(charSequence) - this.d, l.t(charSequence));
        int width = (layout.getWidth() - getPaddingLeft()) - getPaddingRight();
        int max = Math.max(1, k(layout)) - 1;
        int lineWidth = (int) layout.getLineWidth(max);
        int lineEnd = layout.getLineEnd(max);
        while (true) {
            int i = lineEnd - 1;
            if (charSequence.toString().charAt(i) != '\n') {
                break;
            }
            lineEnd = i;
        }
        this.g = false;
        int desiredWidth = lineWidth + ((int) (Layout.getDesiredWidth(this.f6393a, getPaint()) + Layout.getDesiredWidth(c, getPaint()))) + 1;
        if (desiredWidth > width) {
            setText(i.c(charSequence, 0, lineEnd - l(desiredWidth - width, i.c(charSequence, 0, lineEnd))));
        } else {
            setText(i.c(charSequence, 0, lineEnd));
        }
        append(this.f6393a);
        append(c);
        this.g = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        setText(this.b);
        super.onMeasure(i, i2);
        try {
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
            Layout layout = getLayout();
            if (layout != null) {
                if (h(layout) || i(layout)) {
                    j(layout);
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (this.e != i) {
            super.setMaxLines(i);
            this.e = i;
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.g) {
            this.b = charSequence;
        }
        super.setText(charSequence, bufferType);
        if (this.f) {
            requestLayout();
        }
    }

    private boolean h(Layout layout) {
        int lineCount = layout.getLineCount();
        int i = this.e;
        if (lineCount > i && i > 0) {
            return true;
        }
        return false;
    }

    private boolean i(Layout layout) {
        if (layout.getHeight() > (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop()) {
            return true;
        }
        return false;
    }

    private int k(Layout layout) {
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        for (int i = 0; i < layout.getLineCount(); i++) {
            if (measuredHeight < layout.getLineBottom(i)) {
                return i;
            }
        }
        return layout.getLineCount();
    }

    private int l(int i, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        List<a<Integer>> n = n(charSequence);
        String charSequence2 = charSequence.toString();
        l.t(charSequence);
        int codePointCount = charSequence2.codePointCount(0, l.t(charSequence));
        int i2 = 0;
        while (codePointCount > 0 && i > i2) {
            codePointCount--;
            int offsetByCodePoints = charSequence2.offsetByCodePoints(0, codePointCount);
            a<Integer> m = m(n, offsetByCodePoints);
            if (m != null) {
                offsetByCodePoints = p.b(m.a());
                codePointCount = charSequence2.codePointCount(0, offsetByCodePoints);
            }
            i2 = (int) Layout.getDesiredWidth(i.c(charSequence, offsetByCodePoints, l.t(charSequence)), getPaint());
        }
        return l.t(charSequence) - charSequence2.offsetByCodePoints(0, codePointCount);
    }

    private List<a<Integer>> n(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) valueOf.getSpans(0, valueOf.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (CharacterStyle characterStyle : characterStyleArr) {
                arrayList.add(new a(Integer.valueOf(valueOf.getSpanStart(characterStyle)), Integer.valueOf(valueOf.getSpanEnd(characterStyle))));
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }
}
