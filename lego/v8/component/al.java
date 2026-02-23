package com.xunmeng.pinduoduo.lego.v8.component;

import android.graphics.Paint;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.LineHeightSpan;
import android.widget.TextView;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class al extends h<TextView> {
    static a.b b = new a.b(PayChannel.IconContentVO.TYPE_TEXT, 3);
    private b d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public al b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new al(cVar, node);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class b extends SpannableStringBuilder {
        private c c;

        b() {
        }

        void b(CharSequence charSequence, float f) {
            clear();
            clearSpans();
            c cVar = this.c;
            if (cVar == null) {
                this.c = new c(f);
            } else {
                cVar.a(f);
            }
            append(charSequence);
            setSpan(this.c, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence), 17);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c implements LineHeightSpan {
        private int b;

        public void a(float f) {
            this.b = (int) Math.ceil(f);
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            int i5 = fontMetricsInt.descent;
            int i6 = this.b;
            if (i5 > i6) {
                int min = Math.min(i6, fontMetricsInt.descent);
                fontMetricsInt.descent = min;
                fontMetricsInt.bottom = min;
                fontMetricsInt.ascent = 0;
                fontMetricsInt.top = 0;
            } else if ((-fontMetricsInt.ascent) + fontMetricsInt.descent > this.b) {
                fontMetricsInt.bottom = fontMetricsInt.descent;
                int i7 = (-this.b) + fontMetricsInt.descent;
                fontMetricsInt.ascent = i7;
                fontMetricsInt.top = i7;
            } else if ((-fontMetricsInt.ascent) + fontMetricsInt.bottom > this.b) {
                fontMetricsInt.top = fontMetricsInt.ascent;
                fontMetricsInt.bottom = fontMetricsInt.ascent + this.b;
            } else {
                int i8 = (-fontMetricsInt.top) + fontMetricsInt.bottom;
                int i9 = this.b;
                if (i8 > i9) {
                    fontMetricsInt.top = fontMetricsInt.bottom - this.b;
                    return;
                }
                int i10 = i9 - ((-fontMetricsInt.top) + fontMetricsInt.bottom);
                double d = fontMetricsInt.top;
                double d2 = i10 / 2.0f;
                double ceil = Math.ceil(d2);
                Double.isNaN(d);
                fontMetricsInt.top = (int) (d - ceil);
                double d3 = fontMetricsInt.bottom;
                double floor = Math.floor(d2);
                Double.isNaN(d3);
                fontMetricsInt.bottom = (int) (d3 + floor);
                fontMetricsInt.ascent = fontMetricsInt.top;
                fontMetricsInt.descent = fontMetricsInt.bottom;
            }
        }

        c(float f) {
            this.b = (int) Math.ceil(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.text.Spanned] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.xunmeng.pinduoduo.lego.v8.component.al$b] */
    private void e(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        ?? r0;
        boolean z;
        float f;
        if (aVar.fO.d(38)) {
            r0 = aVar.Q;
        } else {
            r0 = 0;
        }
        if (aVar.fO.d(102)) {
            z = aVar.bc;
        } else {
            z = false;
        }
        if (z) {
            r0 = Html.fromHtml(r0);
        }
        if (aVar.fO.d(87)) {
            f = aVar.aN;
        } else {
            f = -1.0f;
        }
        if (f > 0.0f) {
            if (this.d == null) {
                this.d = new b();
            }
            if (r0 != 0) {
                this.d.b(r0, f);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.mView, this.d);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.mView, r0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: c */
    public TextView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        TextView textView = new TextView(cVar.bI());
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setTextSize(0, com.xunmeng.pinduoduo.lego.v8.utils.b.s(cVar, 16.0d));
        return textView;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.h, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        TextUtils.TruncateAt truncateAt;
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        int[] f = acVar.f();
        int length = f.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            int i2 = 1;
            if (b2 != 38) {
                if (b2 != 52) {
                    if (b2 != 87) {
                        if (b2 != 102) {
                            if (b2 != 204) {
                                if (b2 == 205) {
                                    TextView textView = (TextView) this.mView;
                                    if (aVar.db == 1) {
                                        truncateAt = TextUtils.TruncateAt.END;
                                    } else {
                                        truncateAt = null;
                                    }
                                    textView.setEllipsize(truncateAt);
                                }
                            } else {
                                TextView textView2 = (TextView) this.mView;
                                if (aVar.da != 1) {
                                    i2 = Integer.MAX_VALUE;
                                }
                                textView2.setMaxLines(i2);
                            }
                        } else if (!z) {
                            e(aVar);
                            z = true;
                        }
                    } else if (!z) {
                        e(aVar);
                        z = true;
                    }
                } else {
                    ((TextView) this.mView).setEllipsize(aVar.ae);
                }
            } else if (!z) {
                e(aVar);
                z = true;
            }
        }
        if (((TextView) this.mView).getParent() instanceof YogaLayoutV8) {
            ((YogaLayoutV8) ((TextView) this.mView).getParent()).P(this.mView);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return b;
    }

    public al(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
