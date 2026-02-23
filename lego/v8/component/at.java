package com.xunmeng.pinduoduo.lego.v8.component;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.parser.FontStyle;
import com.xunmeng.pinduoduo.lego.v8.parser.WordBreak;
import com.xunmeng.pinduoduo.lego.v8.view.TextWrapperView;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class at extends com.xunmeng.pinduoduo.lego.v8.component.a<TextWrapperView> {
    private b g;
    private static int e = com.xunmeng.pinduoduo.aop_defensor.h.a("#151516");
    private static Typeface f = null;
    static a.b b = new a.b(PayChannel.IconContentVO.TYPE_TEXT, 28);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public at b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new at(cVar, node);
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
            int i5 = fontMetricsInt.descent - fontMetricsInt.ascent;
            if (i5 <= 0) {
                return;
            }
            fontMetricsInt.descent = Math.round(fontMetricsInt.descent + ((this.b - i5) / 2.0f));
            fontMetricsInt.ascent = fontMetricsInt.descent - this.b;
        }

        public c(float f) {
            this.b = (int) Math.ceil(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean d(Parser.Node node, int i, int i2) {
        try {
            return this.legoContext.cf().s(node, Arrays.asList(new Parser.Node(i), new Parser.Node(i2))).toBool();
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.legoContext.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.legoContext;
            Context bI = this.legoContext.bI();
            bz.f(cVar, bI, 1002, "TextWraperComponent CanScrollDelegate callback exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b extends SpannableStringBuilder {
        private c c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(CharSequence charSequence, float f) {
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

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b(CharSequence charSequence) {
            clear();
            clearSpans();
            append(charSequence);
        }
    }

    private com.xunmeng.pinduoduo.lego.v8.view.d i(final Parser.Node node) {
        return new com.xunmeng.pinduoduo.lego.v8.view.d(this, node) { // from class: com.xunmeng.pinduoduo.lego.v8.component.au
            private final at b;
            private final Parser.Node c;

            @Override // com.xunmeng.pinduoduo.lego.v8.view.d
            public boolean a(int i, int i2) {
                return this.b.d(this.c, i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = node;
            }
        };
    }

    private void j(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        ((TextWrapperView) this.mView).b(aVar.dX, aVar.dV, aVar.dW, aVar.dU);
    }

    private boolean l() {
        ((TextWrapperView) this.mView).f();
        return true;
    }

    private void m(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        int i;
        float f2;
        if (aVar.fW(232)) {
            i = aVar.dC;
        } else {
            i = Integer.MIN_VALUE;
        }
        if (aVar.fW(39)) {
            f2 = aVar.R;
        } else {
            f2 = Float.MIN_VALUE;
        }
        ((TextWrapperView) this.mView).e(f2, i);
    }

    private boolean n(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        if (!acVar.d(87) && !acVar.d(8) && !acVar.d(10) && !acVar.d(204) && !acVar.d(54)) {
            return false;
        }
        return true;
    }

    private void o(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (aVar.fW(204) && aVar.da == 1) {
            ((TextWrapperView) this.mView).setMaxLines(1);
        } else if (aVar.fW(54)) {
            ((TextWrapperView) this.mView).setMaxLines(aVar.ag);
        } else if (aVar.fW(87) && aVar.fW(8)) {
            ((TextWrapperView) this.mView).setMaxLines(Math.max(1, (int) (aVar.m / aVar.aN)));
        } else if (aVar.fW(87) && aVar.fW(10)) {
            ((TextWrapperView) this.mView).setMaxLines(Math.max(1, (int) (aVar.o / aVar.aN)));
        } else {
            ((TextWrapperView) this.mView).setMaxLines(Integer.MAX_VALUE);
        }
    }

    private void p() {
        TextPaint paint = ((TextWrapperView) this.mView).getPaint();
        paint.setUnderlineText(false);
        paint.setStrikeThruText(false);
    }

    private void q(int i) {
        TextPaint paint = ((TextWrapperView) this.mView).getPaint();
        if ((i & 1) != 0) {
            paint.setUnderlineText(true);
        }
        if ((i & 2) != 0) {
            paint.setStrikeThruText(true);
        }
    }

    private void r() {
        if (Build.VERSION.SDK_INT >= 23) {
            ((TextWrapperView) this.mView).setBreakStrategy(0);
            ((TextWrapperView) this.mView).setHyphenationFrequency(0);
        }
    }

    private void s(WordBreak wordBreak) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (wordBreak == WordBreak.BREAK_WORD) {
                ((TextWrapperView) this.mView).setBreakStrategy(0);
            } else if (wordBreak == WordBreak.BREAK_ALL) {
                ((TextWrapperView) this.mView).setBreakStrategy(1);
                ((TextWrapperView) this.mView).setHyphenationFrequency(2);
            } else {
                ((TextWrapperView) this.mView).setBreakStrategy(0);
            }
        }
    }

    private void t(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        FontStyle fontStyle;
        int i;
        int i2;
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
        if (aVar.fO.d(196)) {
            i2 = aVar.cS;
        } else {
            i2 = 0;
        }
        x(fontStyle, i, i2);
    }

    private boolean u() {
        ((TextWrapperView) this.mView).c(Typeface.DEFAULT, 0);
        return true;
    }

    private void v() {
        if (f == null) {
            try {
                f = com.xunmeng.pinduoduo.lego.dependency.a.g().c(this.legoContext.bI());
            } catch (Exception e2) {
                PLog.e("TAG", "读取iconfont失败了，", e2);
                com.xunmeng.pinduoduo.lego.v8.core.a bz = this.legoContext.bz();
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.legoContext;
                Context bI = this.legoContext.bI();
                bz.f(cVar, bI, 1002, "Text component, load iconfontTf failed: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
            }
        }
        if (f != null) {
            ((TextWrapperView) this.mView).getPaint().setTypeface(f);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Nn", "0");
        }
    }

    private void w() {
        ((TextWrapperView) this.mView).h();
    }

    private void x(FontStyle fontStyle, int i, Object obj) {
        ((TextWrapperView) this.mView).getPaint().setFakeBoldText(false);
        boolean z = obj instanceof Integer;
        if (z && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) obj) == 1) {
            v();
            return;
        }
        int i2 = 2;
        if (z && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) obj) == 2) {
            w();
            return;
        }
        if (fontStyle != FontStyle.ITALIC) {
            i2 = 0;
        }
        if (com.xunmeng.pinduoduo.lego.v8.parser.z.a(i)) {
            i2 |= 1;
        } else if (i == 500) {
            ((TextWrapperView) this.mView).getPaint().setFakeBoldText(true);
        }
        if (obj instanceof String[]) {
            Typeface create = Typeface.create(Typeface.DEFAULT, i2);
            String[] strArr = (String[]) obj;
            for (int i3 = 0; i3 < strArr.length; i3++) {
                Typeface H = com.xunmeng.pinduoduo.lego.dependency.a.g().H(this.legoContext, strArr[i3]);
                if (H != null) {
                    ((TextWrapperView) this.mView).getPaint().setTypeface(H);
                    return;
                }
                Typeface create2 = Typeface.create(strArr[i3], i2);
                ((TextWrapperView) this.mView).getPaint().setTypeface(create2);
                if (create2 != create) {
                    return;
                }
            }
            return;
        }
        ((TextWrapperView) this.mView).c(Typeface.DEFAULT, i2);
        if (i == 500) {
            ((TextWrapperView) this.mView).getPaint().setFakeBoldText(true);
        }
    }

    private boolean y() {
        ((TextWrapperView) this.mView).setText(null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.text.Spanned] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.xunmeng.pinduoduo.lego.v8.component.at$b] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.xunmeng.pinduoduo.lego.v8.component.at$b] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.xunmeng.pinduoduo.lego.v8.view.TextWrapperView] */
    private void z(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        ?? r0;
        boolean z;
        float f2;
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
            f2 = aVar.aN;
        } else {
            f2 = -1.0f;
        }
        if (f2 > 0.0f) {
            if (this.g == null) {
                this.g = new b();
            }
            if (r0 != 0) {
                this.g.a(r0, f2);
            }
            if (aVar.fO.d(314)) {
                LeadingMarginSpan.Standard standard = new LeadingMarginSpan.Standard((int) aVar.ff, 0);
                b bVar = this.g;
                bVar.setSpan(standard, 0, Math.min(1, bVar.length()), 17);
            }
            ((TextWrapperView) this.mView).setText(this.g);
        } else if (aVar.fO.d(314)) {
            if (this.g == null) {
                this.g = new b();
            }
            if (r0 != 0) {
                this.g.b(r0);
            }
            LeadingMarginSpan.Standard standard2 = new LeadingMarginSpan.Standard((int) aVar.ff, 0);
            b bVar2 = this.g;
            bVar2.setSpan(standard2, 0, Math.min(1, bVar2.length()), 17);
            ((TextWrapperView) this.mView).setText(this.g);
        } else {
            ((TextWrapperView) this.mView).setText(r0);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        float f2;
        TextUtils.TruncateAt truncateAt;
        float f3;
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        int[] f4 = acVar.f();
        int length = f4.length;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f4, i);
            int i2 = 1;
            if (b2 != 49) {
                if (b2 != 196) {
                    if (b2 != 232) {
                        if (b2 != 333) {
                            float f5 = 0.0f;
                            if (b2 != 101) {
                                if (b2 != 102) {
                                    if (b2 != 204) {
                                        if (b2 != 205) {
                                            switch (b2) {
                                                case 38:
                                                    if (z) {
                                                        break;
                                                    } else {
                                                        z(aVar);
                                                        z = true;
                                                        break;
                                                    }
                                                case 39:
                                                    if (z2) {
                                                        break;
                                                    } else {
                                                        m(aVar);
                                                        z2 = true;
                                                        break;
                                                    }
                                                case 40:
                                                    ((TextWrapperView) this.mView).setTextColor(aVar.S);
                                                    break;
                                                case 41:
                                                    if (z3) {
                                                        break;
                                                    } else {
                                                        t(aVar);
                                                        z3 = true;
                                                        break;
                                                    }
                                                default:
                                                    switch (b2) {
                                                        case 52:
                                                            ((TextWrapperView) this.mView).setEllipsize(aVar.ae);
                                                            break;
                                                        case 53:
                                                            ((TextWrapperView) this.mView).setLines(aVar.af);
                                                            break;
                                                        case 54:
                                                            ((TextWrapperView) this.mView).setMaxLines(aVar.ag);
                                                            break;
                                                        default:
                                                            switch (b2) {
                                                                case SocialConsts.IUgcType.INFLATED_COUPON /* 86 */:
                                                                    if (z4) {
                                                                        break;
                                                                    } else {
                                                                        if (aVar.fO.d(86)) {
                                                                            f5 = aVar.aM;
                                                                        }
                                                                        if (aVar.fO.d(101)) {
                                                                            f3 = aVar.bb;
                                                                        } else {
                                                                            f3 = 1.0f;
                                                                        }
                                                                        ((TextWrapperView) this.mView).g(f5, f3);
                                                                        z4 = true;
                                                                        break;
                                                                    }
                                                                case 87:
                                                                    if (z) {
                                                                        break;
                                                                    } else {
                                                                        z(aVar);
                                                                        z = true;
                                                                        break;
                                                                    }
                                                                case 88:
                                                                    q(aVar.aO);
                                                                    break;
                                                                case 89:
                                                                    s(aVar.aP);
                                                                    break;
                                                                case 90:
                                                                    ((TextWrapperView) this.mView).setGravity(aVar.aQ);
                                                                    break;
                                                                default:
                                                                    switch (b2) {
                                                                        case 250:
                                                                        case 251:
                                                                        case 252:
                                                                        case 253:
                                                                            if (!z5) {
                                                                                j(aVar);
                                                                                z5 = true;
                                                                                break;
                                                                            } else {
                                                                                continue;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                        } else {
                                            TextWrapperView textWrapperView = (TextWrapperView) this.mView;
                                            if (aVar.db == 1) {
                                                truncateAt = TextUtils.TruncateAt.END;
                                            } else {
                                                truncateAt = null;
                                            }
                                            textWrapperView.setEllipsize(truncateAt);
                                        }
                                    } else {
                                        TextWrapperView textWrapperView2 = (TextWrapperView) this.mView;
                                        if (aVar.da != 1) {
                                            i2 = Integer.MAX_VALUE;
                                        }
                                        textWrapperView2.setMaxLines(i2);
                                    }
                                } else if (!z) {
                                    z(aVar);
                                    z = true;
                                }
                            } else if (!z4) {
                                if (aVar.fO.d(86)) {
                                    f5 = aVar.aM;
                                }
                                if (aVar.fO.d(101)) {
                                    f2 = aVar.bb;
                                } else {
                                    f2 = 1.0f;
                                }
                                ((TextWrapperView) this.mView).g(f5, f2);
                                z4 = true;
                            }
                        } else {
                            ((TextWrapperView) this.mView).setCanScroll(i(aVar.fy));
                        }
                    } else if (!z2) {
                        m(aVar);
                        z2 = true;
                    }
                } else if (!z3) {
                    t(aVar);
                    z3 = true;
                }
            } else if (!z3) {
                t(aVar);
                z3 = true;
            }
        }
        if (n(acVar)) {
            o(aVar);
        }
        if (((TextWrapperView) this.mView).getParent() instanceof YogaLayoutV8) {
            ((YogaLayoutV8) ((TextWrapperView) this.mView).getParent()).P(this.mView);
            ((TextWrapperView) this.mView).i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0191, code lost:
        if (u() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
        if (y() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cf, code lost:
        if (u() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d2, code lost:
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f1, code lost:
        if (l() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f4, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x010e, code lost:
        if (y() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x013c, code lost:
        if (y() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0162, code lost:
        if (l() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0179, code lost:
        if (u() == false) goto L64;
     */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac r18, com.xunmeng.pinduoduo.lego.v8.parser.ac r19) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.component.at.clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac, com.xunmeng.pinduoduo.lego.v8.parser.ac):void");
    }

    public at(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        ((TextWrapperView) this.mView).setTextColor(e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: c */
    public TextWrapperView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        if (isEnableUseComponentViewPool()) {
            return com.xunmeng.pinduoduo.lego.v8.c.b.p().x(cVar);
        }
        return new TextWrapperView(cVar.bI());
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return b;
    }
}
