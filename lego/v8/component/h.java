package com.xunmeng.pinduoduo.lego.v8.component;

import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.widget.TextView;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.parser.FontStyle;
import com.xunmeng.pinduoduo.lego.v8.parser.WordBreak;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class h<T extends TextView> extends a<T> {
    private static int b = com.xunmeng.pinduoduo.aop_defensor.h.a("#151516");

    private void c(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        ((TextView) this.mView).setShadowLayer(aVar.dX, aVar.dV, aVar.dW, aVar.dU);
    }

    private void d(int i) {
        TextPaint paint = ((TextView) this.mView).getPaint();
        if ((i & 1) != 0) {
            paint.setUnderlineText(true);
        }
        if ((i & 2) != 0) {
            paint.setStrikeThruText(true);
        }
    }

    private void e() {
        TextPaint paint = ((TextView) this.mView).getPaint();
        paint.setUnderlineText(false);
        paint.setStrikeThruText(false);
    }

    private void f(WordBreak wordBreak) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (wordBreak == WordBreak.BREAK_WORD) {
                ((TextView) this.mView).setBreakStrategy(0);
            } else if (wordBreak == WordBreak.BREAK_ALL) {
                ((TextView) this.mView).setBreakStrategy(1);
                ((TextView) this.mView).setHyphenationFrequency(2);
            } else {
                ((TextView) this.mView).setBreakStrategy(0);
            }
        }
    }

    private void g() {
        if (Build.VERSION.SDK_INT >= 23) {
            ((TextView) this.mView).setBreakStrategy(0);
            ((TextView) this.mView).setHyphenationFrequency(0);
        }
    }

    private void i(FontStyle fontStyle, int i) {
        int i2;
        TextPaint paint = ((TextView) this.mView).getPaint();
        if (fontStyle == FontStyle.ITALIC) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        if (com.xunmeng.pinduoduo.lego.v8.parser.z.a(i)) {
            i2 |= 1;
        } else if (i == 500) {
            ((TextView) this.mView).getPaint().setFakeBoldText(true);
        }
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, i2));
    }

    private boolean j() {
        ((TextView) this.mView).getPaint().setTypeface(Typeface.DEFAULT);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        FontStyle fontStyle;
        int i;
        FontStyle fontStyle2;
        int i2;
        super.applyAttribute(aVar, acVar);
        int[] f = acVar.f();
        int length = f.length;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < length; i3++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i3);
            if (b2 != 49) {
                float f2 = 1.0f;
                float f3 = 0.0f;
                if (b2 != 86) {
                    if (b2 != 101) {
                        if (b2 != 53) {
                            if (b2 != 54) {
                                switch (b2) {
                                    case 39:
                                        ((TextView) this.mView).setTextSize(0, aVar.R);
                                        break;
                                    case 40:
                                        ((TextView) this.mView).setTextColor(aVar.S);
                                        break;
                                    case 41:
                                        if (z) {
                                            break;
                                        } else {
                                            if (aVar.fO.d(49)) {
                                                fontStyle2 = aVar.ab;
                                            } else {
                                                fontStyle2 = FontStyle.NORMAL;
                                            }
                                            if (aVar.fO.d(41)) {
                                                i2 = aVar.T;
                                            } else {
                                                i2 = 0;
                                            }
                                            i(fontStyle2, i2);
                                            z = true;
                                            break;
                                        }
                                    default:
                                        switch (b2) {
                                            case 88:
                                                d(aVar.aO);
                                                continue;
                                            case 89:
                                                f(aVar.aP);
                                                continue;
                                            case 90:
                                                ((TextView) this.mView).setGravity(aVar.aQ | 16);
                                                continue;
                                            default:
                                                switch (b2) {
                                                    case 250:
                                                    case 251:
                                                    case 252:
                                                    case 253:
                                                        if (!z3) {
                                                            c(aVar);
                                                            z3 = true;
                                                            break;
                                                        } else {
                                                            continue;
                                                            continue;
                                                        }
                                                }
                                        }
                                }
                            } else {
                                ((TextView) this.mView).setMaxLines(aVar.ag);
                            }
                        } else {
                            ((TextView) this.mView).setLines(aVar.af);
                        }
                    } else if (!z2) {
                        if (aVar.fO.d(86)) {
                            f3 = aVar.aM;
                        }
                        if (aVar.fO.d(101)) {
                            f2 = aVar.bb;
                        }
                        ((TextView) this.mView).setLineSpacing(f3, f2);
                        z2 = true;
                    }
                } else if (!z2) {
                    if (aVar.fO.d(86)) {
                        f3 = aVar.aM;
                    }
                    if (aVar.fO.d(101)) {
                        f2 = aVar.bb;
                    }
                    ((TextView) this.mView).setLineSpacing(f3, f2);
                    z2 = true;
                }
            } else if (!z) {
                if (aVar.fO.d(49)) {
                    fontStyle = aVar.ab;
                } else {
                    fontStyle = FontStyle.NORMAL;
                }
                if (aVar.fO.d(41)) {
                    i = aVar.T;
                } else {
                    i = 0;
                }
                i(fontStyle, i);
                z = true;
            }
        }
    }

    public h(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        ((TextView) this.mView).setTextColor(b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
        if (j() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bf, code lost:
        if (j() == false) goto L33;
     */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac r13, com.xunmeng.pinduoduo.lego.v8.parser.ac r14) {
        /*
            r12 = this;
            super.clearAttribute(r13, r14)
            int[] r13 = r13.f()
            int r0 = r13.length
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        Ld:
            if (r2 >= r0) goto Lc6
            int r6 = com.xunmeng.pinduoduo.aop_defensor.l.b(r13, r2)
            r7 = 49
            r8 = 1
            if (r6 == r7) goto Lb1
            r9 = 86
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            if (r6 == r9) goto La6
            r9 = 101(0x65, float:1.42E-43)
            if (r6 == r9) goto L9c
            r9 = 53
            r10 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r9) goto L94
            r9 = 54
            if (r6 == r9) goto L8c
            switch(r6) {
                case 39: goto L81;
                case 40: goto L77;
                case 41: goto L64;
                default: goto L31;
            }
        L31:
            switch(r6) {
                case 88: goto L60;
                case 89: goto L5b;
                case 90: goto L50;
                default: goto L34;
            }
        L34:
            switch(r6) {
                case 250: goto L39;
                case 251: goto L39;
                case 252: goto L39;
                case 253: goto L39;
                default: goto L37;
            }
        L37:
            goto Lc2
        L39:
            if (r5 != 0) goto Lc2
            T extends android.view.View r5 = r12.mView
            android.widget.TextView r5 = (android.widget.TextView) r5
            r5.setShadowLayer(r11, r11, r11, r1)
            T extends android.view.View r5 = r12.mView
            android.widget.TextView r5 = (android.widget.TextView) r5
            android.text.TextPaint r5 = r5.getPaint()
            r5.clearShadowLayer()
            r5 = 1
            goto Lc2
        L50:
            T extends android.view.View r6 = r12.mView
            android.widget.TextView r6 = (android.widget.TextView) r6
            r7 = 19
            r6.setGravity(r7)
            goto Lc2
        L5b:
            r12.g()
            goto Lc2
        L60:
            r12.e()
            goto Lc2
        L64:
            if (r3 != 0) goto Lc2
            boolean r3 = r14.d(r7)
            if (r3 != 0) goto L75
            boolean r3 = r12.j()
            if (r3 == 0) goto L73
            goto L75
        L73:
            r3 = 0
            goto Lc2
        L75:
            r3 = 1
            goto Lc2
        L77:
            T extends android.view.View r6 = r12.mView
            android.widget.TextView r6 = (android.widget.TextView) r6
            r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r6.setTextColor(r7)
            goto Lc2
        L81:
            T extends android.view.View r6 = r12.mView
            android.widget.TextView r6 = (android.widget.TextView) r6
            int r7 = com.xunmeng.pinduoduo.lego.v8.view.TextWrapperView.f16963a
            float r7 = (float) r7
            r6.setTextSize(r1, r7)
            goto Lc2
        L8c:
            T extends android.view.View r6 = r12.mView
            android.widget.TextView r6 = (android.widget.TextView) r6
            r6.setMaxLines(r10)
            goto Lc2
        L94:
            T extends android.view.View r6 = r12.mView
            android.widget.TextView r6 = (android.widget.TextView) r6
            r6.setMaxLines(r10)
            goto Lc2
        L9c:
            if (r4 != 0) goto Lc2
            T extends android.view.View r4 = r12.mView
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4.setLineSpacing(r11, r10)
            goto Laf
        La6:
            if (r4 != 0) goto Lc2
            T extends android.view.View r4 = r12.mView
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4.setLineSpacing(r11, r10)
        Laf:
            r4 = 1
            goto Lc2
        Lb1:
            if (r3 != 0) goto Lc2
            r3 = 41
            boolean r3 = r14.d(r3)
            if (r3 != 0) goto L75
            boolean r3 = r12.j()
            if (r3 == 0) goto L73
            goto L75
        Lc2:
            int r2 = r2 + 1
            goto Ld
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.component.h.clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac, com.xunmeng.pinduoduo.lego.v8.parser.ac):void");
    }
}
