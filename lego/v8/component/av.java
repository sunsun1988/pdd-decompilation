package com.xunmeng.pinduoduo.lego.v8.component;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.at;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.parser.FontStyle;
import com.xunmeng.pinduoduo.lego.v8.parser.WordBreak;
import com.xunmeng.pinduoduo.lego.v8.view.LegoTextView2;
import com.xunmeng.pinduoduo.lego.v8.view.TextWrapperView;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class av extends com.xunmeng.pinduoduo.lego.v8.component.a<LegoTextView2> {
    private at.b g;
    private static int e = com.xunmeng.pinduoduo.aop_defensor.h.a("#151516");
    private static Typeface f = null;
    static a.b b = new a.b(PayChannel.IconContentVO.TYPE_TEXT, 28);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public av b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new av(cVar, node);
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
            bz.f(cVar, bI, 1002, "TextWraperComponent2 CanScrollDelegate callback exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
            return false;
        }
    }

    private com.xunmeng.pinduoduo.lego.v8.view.d i(final Parser.Node node) {
        return new com.xunmeng.pinduoduo.lego.v8.view.d(this, node) { // from class: com.xunmeng.pinduoduo.lego.v8.component.aw
            private final av b;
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
        ((LegoTextView2) this.mView).setShadowLayer(aVar.dX, aVar.dV, aVar.dW, aVar.dU);
    }

    private boolean l() {
        ((LegoTextView2) this.mView).setTextSize(0, TextWrapperView.f16963a);
        android.support.v4.widget.q.e((TextView) this.mView, 0);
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
        if (f2 != Float.MIN_VALUE) {
            ((LegoTextView2) this.mView).setTextSize(0, f2);
        }
        if (i == Integer.MIN_VALUE) {
            return;
        }
        int textSize = (int) ((LegoTextView2) this.mView).getTextSize();
        if (i > 0 && i < textSize) {
            android.support.v4.widget.q.f((TextView) this.mView, i, textSize, 1, 0);
        } else {
            android.support.v4.widget.q.e((TextView) this.mView, 0);
        }
    }

    private boolean n(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        if (!acVar.d(87) && !acVar.d(8) && !acVar.d(10) && !acVar.d(204) && !acVar.d(54)) {
            return false;
        }
        return true;
    }

    private void o(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (aVar.fW(204) && aVar.da == 1) {
            ((LegoTextView2) this.mView).setMaxLines(1);
        } else if (aVar.fW(54)) {
            ((LegoTextView2) this.mView).setMaxLines(aVar.ag);
        } else if (aVar.fW(87) && aVar.fW(8)) {
            ((LegoTextView2) this.mView).setMaxLines(Math.max(1, (int) (aVar.m / aVar.aN)));
        } else if (aVar.fW(87) && aVar.fW(10)) {
            ((LegoTextView2) this.mView).setMaxLines(Math.max(1, (int) (aVar.o / aVar.aN)));
        } else {
            ((LegoTextView2) this.mView).setMaxLines(Integer.MAX_VALUE);
        }
    }

    private void p() {
        TextPaint paint = ((LegoTextView2) this.mView).getPaint();
        paint.setUnderlineText(false);
        paint.setStrikeThruText(false);
    }

    private void q(int i) {
        TextPaint paint = ((LegoTextView2) this.mView).getPaint();
        if ((i & 1) != 0) {
            paint.setUnderlineText(true);
        }
        if ((i & 2) != 0) {
            paint.setStrikeThruText(true);
        }
    }

    private void r() {
        if (Build.VERSION.SDK_INT >= 23) {
            ((LegoTextView2) this.mView).setBreakStrategy(0);
            ((LegoTextView2) this.mView).setHyphenationFrequency(0);
        }
    }

    private void s(WordBreak wordBreak) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (wordBreak == WordBreak.BREAK_WORD) {
                ((LegoTextView2) this.mView).setBreakStrategy(0);
            } else if (wordBreak == WordBreak.BREAK_ALL) {
                ((LegoTextView2) this.mView).setBreakStrategy(1);
                ((LegoTextView2) this.mView).setHyphenationFrequency(2);
            } else {
                ((LegoTextView2) this.mView).setBreakStrategy(0);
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
        ((LegoTextView2) this.mView).setTypeface(Typeface.DEFAULT, 0);
        return true;
    }

    private void v() {
        if (f == null) {
            try {
                f = com.xunmeng.pinduoduo.lego.dependency.a.g().c(this.legoContext.bI());
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
                com.xunmeng.pinduoduo.lego.v8.core.a bz = this.legoContext.bz();
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.legoContext;
                Context bI = this.legoContext.bI();
                bz.f(cVar, bI, 1002, "Text component, load iconfontTf failed: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
            }
        }
        if (f != null) {
            ((LegoTextView2) this.mView).getPaint().setTypeface(f);
        }
    }

    private void x(FontStyle fontStyle, int i, Object obj) {
        ((LegoTextView2) this.mView).getPaint().setFakeBoldText(false);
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
            ((LegoTextView2) this.mView).getPaint().setFakeBoldText(true);
        }
        if (obj instanceof String[]) {
            Typeface create = Typeface.create(Typeface.DEFAULT, i2);
            String[] strArr = (String[]) obj;
            for (int i3 = 0; i3 < strArr.length; i3++) {
                Typeface H = com.xunmeng.pinduoduo.lego.dependency.a.g().H(this.legoContext, strArr[i3]);
                if (H != null) {
                    ((LegoTextView2) this.mView).getPaint().setTypeface(H);
                    return;
                }
                Typeface create2 = Typeface.create(strArr[i3], i2);
                ((LegoTextView2) this.mView).getPaint().setTypeface(create2);
                if (create2 != create) {
                    return;
                }
            }
            return;
        }
        ((LegoTextView2) this.mView).setTypeface(Typeface.DEFAULT, i2);
        if (i == 500) {
            ((LegoTextView2) this.mView).getPaint().setFakeBoldText(true);
        }
    }

    private boolean y() {
        ((LegoTextView2) this.mView).setText((CharSequence) null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.text.Spanned] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.xunmeng.pinduoduo.lego.v8.component.at$b] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.xunmeng.pinduoduo.lego.v8.component.at$b] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.xunmeng.pinduoduo.lego.v8.view.LegoTextView2] */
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
        if (!aVar.fW(232) && aVar.fO.d(87)) {
            f2 = aVar.aN;
        } else {
            f2 = -1.0f;
        }
        if (f2 > 0.0f) {
            if (this.g == null) {
                this.g = new at.b();
            }
            if (r0 != 0) {
                this.g.a(r0, f2);
            }
            if (aVar.fO.d(314)) {
                LeadingMarginSpan.Standard standard = new LeadingMarginSpan.Standard((int) aVar.ff, 0);
                at.b bVar = this.g;
                bVar.setSpan(standard, 0, Math.min(1, bVar.length()), 17);
            }
            ((LegoTextView2) this.mView).setText(this.g);
        } else if (aVar.fO.d(314)) {
            if (this.g == null) {
                this.g = new at.b();
            }
            if (r0 != 0) {
                this.g.b(r0);
            }
            LeadingMarginSpan.Standard standard2 = new LeadingMarginSpan.Standard((int) aVar.ff, 0);
            at.b bVar2 = this.g;
            bVar2.setSpan(standard2, 0, Math.min(1, bVar2.length()), 17);
            ((LegoTextView2) this.mView).setText(this.g);
        } else {
            ((LegoTextView2) this.mView).setText(r0);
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
                                                    ((LegoTextView2) this.mView).setTextColor(aVar.S);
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
                                                            ((LegoTextView2) this.mView).setEllipsize(aVar.ae);
                                                            break;
                                                        case 53:
                                                            ((LegoTextView2) this.mView).setLines(aVar.af);
                                                            break;
                                                        case 54:
                                                            ((LegoTextView2) this.mView).setMaxLines(aVar.ag);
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
                                                                        ((LegoTextView2) this.mView).setLineSpacing(f5, f3);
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
                                                                    ((LegoTextView2) this.mView).setGravity(aVar.aQ);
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
                                            LegoTextView2 legoTextView2 = (LegoTextView2) this.mView;
                                            if (aVar.db == 1) {
                                                truncateAt = TextUtils.TruncateAt.END;
                                            } else {
                                                truncateAt = null;
                                            }
                                            legoTextView2.setEllipsize(truncateAt);
                                        }
                                    } else {
                                        LegoTextView2 legoTextView22 = (LegoTextView2) this.mView;
                                        if (aVar.da != 1) {
                                            i2 = Integer.MAX_VALUE;
                                        }
                                        legoTextView22.setMaxLines(i2);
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
                                ((LegoTextView2) this.mView).setLineSpacing(f5, f2);
                                z4 = true;
                            }
                        } else {
                            ((LegoTextView2) this.mView).setCanScrollDelegate(i(aVar.fy));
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
        if (((LegoTextView2) this.mView).getParent() instanceof YogaLayoutV8) {
            ((YogaLayoutV8) ((LegoTextView2) this.mView).getParent()).P(this.mView);
            ((LegoTextView2) this.mView).requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x019f, code lost:
        if (u() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
        if (y() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00db, code lost:
        if (u() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00de, code lost:
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
        if (l() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0100, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x011a, code lost:
        if (y() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0148, code lost:
        if (y() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0170, code lost:
        if (l() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0187, code lost:
        if (u() == false) goto L64;
     */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac r18, com.xunmeng.pinduoduo.lego.v8.parser.ac r19) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.component.av.clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac, com.xunmeng.pinduoduo.lego.v8.parser.ac):void");
    }

    public av(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        ((LegoTextView2) this.mView).setTextColor(e);
    }

    private void w() {
        com.xunmeng.pinduoduo.lego.dependency.a.g().b((TextView) this.mView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: c */
    public LegoTextView2 createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        LegoTextView2 legoTextView2;
        if (isEnableUseComponentViewPool()) {
            legoTextView2 = com.xunmeng.pinduoduo.lego.v8.c.b.p().w(cVar);
        } else {
            legoTextView2 = new LegoTextView2(cVar.bI());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            legoTextView2.setFallbackLineSpacing(false);
        }
        legoTextView2.setIncludeFontPadding(false);
        legoTextView2.setTextSize(0, TextWrapperView.f16963a);
        return legoTextView2;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return b;
    }
}
