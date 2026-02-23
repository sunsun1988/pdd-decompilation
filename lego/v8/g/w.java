package com.xunmeng.pinduoduo.lego.v8.g;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.parser.FontStyle;
import com.xunmeng.pinduoduo.lego.v8.parser.WordBreak;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class w {
    private static Typeface t;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends MetricAffectingSpan {

        /* renamed from: a  reason: collision with root package name */
        private final Typeface f16899a;

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            b(textPaint, this.f16899a);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            b(textPaint, this.f16899a);
        }

        a(Typeface typeface) {
            this.f16899a = typeface;
        }

        private static void b(TextPaint textPaint, Typeface typeface) {
            textPaint.setTypeface(typeface);
        }
    }

    public static void j(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ah ahVar;
        ah ahVar2;
        ah ahVar3;
        int i;
        ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(cVar);
        aVar.fS(n, cVar);
        Layout n2 = n(aVar);
        ah ahVar4 = new ah();
        ahVar4.aF = 5;
        ahVar4.ar = 21;
        int lineCount = n2.getLineCount();
        ah ahVar5 = new ah(lineCount);
        ah ahVar6 = new ah(s(cVar, fVar.Z(), Integer.valueOf(n2.getHeight()).floatValue()));
        if (lineCount > 0) {
            if (aVar.fW(314)) {
                i = (int) aVar.ff;
            } else {
                i = 0;
            }
            ahVar = new ah(s(cVar, fVar.Z(), Float.valueOf(n2.getLineMax(0) - i).floatValue()));
            int i2 = lineCount - 1;
            ahVar3 = new ah(s(cVar, fVar.Z(), Float.valueOf(n2.getLineMax(i2)).floatValue()));
            ahVar2 = new ah(s(cVar, fVar.Z(), Integer.valueOf(n2.getLineTop(lineCount) - n2.getLineTop(i2)).floatValue()));
        } else {
            ahVar = new ah(0L);
            ah ahVar7 = new ah(0L);
            ahVar2 = new ah(0L);
            ahVar3 = ahVar7;
        }
        ahVar4.aE = new ah[]{ahVar5, ahVar, ahVar6, ahVar3, ahVar2};
        ahVar4.aJ = 5;
        ar.h(ahVar4, fVar);
    }

    public static Parser.Node l(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(cVar);
        aVar.fR((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0), cVar);
        Object[] o = o(aVar, false, cVar);
        String str = aVar.Q;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Parser.Node(PayChannel.IconContentVO.TYPE_TEXT));
        arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, ((Number) o[2]).intValue())));
        arrayList.add(new Parser.Node("width"));
        arrayList.add(new Parser.Node(s(cVar, fVar.Z(), ((Number) o[0]).floatValue())));
        arrayList.add(new Parser.Node("height"));
        arrayList.add(new Parser.Node(s(cVar, fVar.Z(), ((Number) o[1]).floatValue())));
        return Parser.Node.a((List<Parser.Node>) arrayList);
    }

    private static Typeface A(FontStyle fontStyle, int i) {
        int i2;
        if (FontStyle.ITALIC == fontStyle) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        if (com.xunmeng.pinduoduo.lego.v8.parser.z.a(i)) {
            i2 |= 1;
        }
        try {
            return Typeface.create(Typeface.DEFAULT, i2);
        } catch (Exception unused) {
            return Typeface.DEFAULT;
        }
    }

    public static int e(String str, int i, int i2, boolean z) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(i);
        int i3 = 0;
        if (z) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            float[] fArr = new float[m];
            textPaint.getTextWidths(str, 0, m, fArr);
            float f = 0.0f;
            while (i3 < m) {
                f += com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, i3);
                if (f >= i2) {
                    break;
                }
                i3++;
            }
            return i3;
        }
        return new StaticLayout(str, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineEnd(0);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        boolean z;
        int intValue;
        float floatValue;
        char c = 0;
        ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(cVar);
        aVar.fS(n, cVar);
        if (ar.m(fVar) > 1) {
            z = ar.n(1, fVar).bq();
        } else {
            z = false;
        }
        Object[] o = o(aVar, z, cVar);
        String str = aVar.Q;
        HashMap hashMap = new HashMap();
        char c2 = 2;
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, PayChannel.IconContentVO.TYPE_TEXT, new ah(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, ((Number) o[2]).intValue())));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "width", new ah(s(cVar, fVar.Z(), ((Number) o[0]).floatValue())));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "height", new ah(s(cVar, fVar.Z(), ((Number) o[1]).floatValue())));
        if (z && o.length > 3 && (o[3] instanceof Object[][])) {
            Object[][] objArr = (Object[][]) o[3];
            ah be = ah.be(objArr.length);
            int i = 0;
            while (i < objArr.length) {
                ah aZ = ah.aZ();
                if (i == 0) {
                    intValue = 0;
                } else {
                    intValue = ((Number) objArr[i - 1][c2]).intValue();
                }
                aZ.N(PayChannel.IconContentVO.TYPE_TEXT, new ah(com.xunmeng.pinduoduo.aop_defensor.i.b(str, intValue, ((Number) objArr[i][c2]).intValue())));
                ah ahVar = be;
                aZ.N("width", new ah(s(cVar, fVar.Z(), ((Number) objArr[i][c]).floatValue())));
                boolean Z = fVar.Z();
                float floatValue2 = ((Number) objArr[i][1]).floatValue();
                if (i == 0) {
                    floatValue = 0.0f;
                } else {
                    floatValue = ((Number) objArr[i - 1][1]).floatValue();
                }
                aZ.N("height", new ah(s(cVar, Z, floatValue2 - floatValue)));
                ahVar.bN(aZ);
                i++;
                be = ahVar;
                objArr = objArr;
                c = 0;
                c2 = 2;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "lines", be);
        }
        ar.g(hashMap, fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        boolean z;
        int intValue;
        float floatValue;
        if (ar.m(fVar) < 1) {
            fVar.ad(967, null, new IllegalArgumentException("arrayList.get(0) is not Parser.Node"));
            ar.k(fVar);
            return;
        }
        char c = 0;
        ah n = ar.n(0, fVar);
        if (!(n.az instanceof Node)) {
            List<?> asList = Arrays.asList(n);
            fVar.ad(967, asList, new IllegalArgumentException("node.objectValue invalid: " + n.az));
            ar.k(fVar);
            return;
        }
        Node node = (Node) n.az;
        if (ar.m(fVar) > 1) {
            z = ar.n(1, fVar).bq();
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.lego.v8.parser.a attributeModel = node.getAttributeModel();
        Object[] o = o(attributeModel, z, cVar);
        String str = attributeModel.Q;
        HashMap hashMap = new HashMap();
        char c2 = 2;
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, PayChannel.IconContentVO.TYPE_TEXT, new ah(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, ((Number) o[2]).intValue())));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "width", new ah(s(cVar, fVar.Z(), ((Number) o[0]).floatValue())));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "height", new ah(s(cVar, fVar.Z(), ((Number) o[1]).floatValue())));
        if (z && o.length > 3 && (o[3] instanceof Object[][])) {
            Object[][] objArr = (Object[][]) o[3];
            ah be = ah.be(objArr.length);
            int i = 0;
            while (i < objArr.length) {
                ah aZ = ah.aZ();
                if (i == 0) {
                    intValue = 0;
                } else {
                    intValue = ((Number) objArr[i - 1][c2]).intValue();
                }
                aZ.N(PayChannel.IconContentVO.TYPE_TEXT, new ah(com.xunmeng.pinduoduo.aop_defensor.i.b(str, intValue, ((Number) objArr[i][c2]).intValue())));
                String str2 = str;
                aZ.N("width", new ah(s(cVar, fVar.Z(), ((Number) objArr[i][c]).floatValue())));
                boolean Z = fVar.Z();
                float floatValue2 = ((Number) objArr[i][1]).floatValue();
                if (i == 0) {
                    floatValue = 0.0f;
                } else {
                    floatValue = ((Number) objArr[i - 1][1]).floatValue();
                }
                aZ.N("height", new ah(s(cVar, Z, floatValue2 - floatValue)));
                be.bN(aZ);
                i++;
                str = str2;
                c = 0;
                c2 = 2;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "lines", be);
        }
        ar.g(hashMap, fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.text.Layout n(com.xunmeng.pinduoduo.lego.v8.parser.a r18) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.g.w.n(com.xunmeng.pinduoduo.lego.v8.parser.a):android.text.Layout");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] p(com.xunmeng.pinduoduo.lego.v8.core.c r15, java.lang.String r16, int r17, float r18, float r19, com.xunmeng.pinduoduo.lego.v8.parser.FontStyle r20, int r21, java.lang.Object r22, com.xunmeng.pinduoduo.lego.v8.parser.WordBreak r23) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.g.w.p(com.xunmeng.pinduoduo.lego.v8.core.c, java.lang.String, int, float, float, com.xunmeng.pinduoduo.lego.v8.parser.FontStyle, int, java.lang.Object, com.xunmeng.pinduoduo.lego.v8.parser.WordBreak):java.lang.Object[]");
    }

    public static double s(com.xunmeng.pinduoduo.lego.v8.core.c cVar, boolean z, double d) {
        if (z) {
            return com.xunmeng.pinduoduo.lego.v8.utils.b.w(cVar, (int) Math.ceil(d));
        }
        return com.xunmeng.pinduoduo.lego.v8.utils.b.v(cVar.bI(), (int) Math.ceil(d));
    }

    private static Typeface v(FontStyle fontStyle, int i) {
        int i2;
        if (FontStyle.ITALIC == fontStyle) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        if (com.xunmeng.pinduoduo.lego.v8.parser.z.a(i)) {
            i2 |= 1;
        }
        return Typeface.create(Typeface.DEFAULT, i2);
    }

    private static Typeface w(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (t == null) {
            try {
                t = com.xunmeng.pinduoduo.lego.dependency.a.g().c(cVar.bI());
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                com.xunmeng.pinduoduo.lego.v8.core.a bz = cVar.bz();
                Context bI = cVar.bI();
                bz.f(cVar, bI, 1002, "Text component, load iconfontTf failed: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        }
        return t;
    }

    private static Typeface x(com.xunmeng.pinduoduo.lego.v8.core.c cVar, FontStyle fontStyle, int i, Object obj) {
        int i2;
        if ((obj instanceof Integer) && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) obj) == 1) {
            return w(cVar);
        }
        if (FontStyle.ITALIC == fontStyle) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        if (com.xunmeng.pinduoduo.lego.v8.parser.z.a(i)) {
            i2 |= 1;
        }
        if (obj instanceof String[]) {
            Typeface create = Typeface.create(Typeface.DEFAULT, i2);
            for (String str : (String[]) obj) {
                Typeface create2 = Typeface.create(str, i2);
                if (create2 != create) {
                    return create2;
                }
            }
        }
        return Typeface.create(Typeface.DEFAULT, i2);
    }

    private static String[] y(ah ahVar) {
        if (ahVar != null && ahVar.aE != null) {
            String[] strArr = new String[ahVar.aJ];
            for (int i = 0; i < ahVar.aJ; i++) {
                strArr[i] = ((ah) ahVar.aE[i]).aO();
            }
            return strArr;
        }
        return null;
    }

    private static Object z(ah ahVar) {
        if (ahVar.aF == 5) {
            return y(ahVar);
        }
        return Integer.valueOf(ahVar.bt());
    }

    public static Parser.Node a(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 3) {
            return Parser.Node.undefinedNode();
        }
        String string = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getString();
        return new Parser.Node(com.xunmeng.pinduoduo.aop_defensor.i.b(string, 0, e(string, u(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).c(), fVar), u(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2)).c(), fVar), false)));
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        String aO = ar.n(0, fVar).aO();
        ar.e(com.xunmeng.pinduoduo.aop_defensor.i.b(aO, 0, e(aO, u(ar.n(1, fVar).br(), fVar), u(ar.n(2, fVar).br(), fVar), false)), fVar);
    }

    public static Parser.Node c(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 4) {
            return Parser.Node.undefinedNode();
        }
        String string = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getString();
        boolean z = true;
        int u = u(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).c(), fVar);
        int u2 = u(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2)).c(), fVar);
        if (com.xunmeng.pinduoduo.lego.v8.parser.l.a(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 3)).toInt()) != WordBreak.BREAK_ALL) {
            z = false;
        }
        return new Parser.Node(com.xunmeng.pinduoduo.aop_defensor.i.b(string, 0, e(string, u, u2, z)));
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 4) {
            ar.k(fVar);
            return;
        }
        String aO = ar.n(0, fVar).aO();
        boolean z = true;
        int u = u(ar.n(1, fVar).br(), fVar);
        int u2 = u(ar.n(2, fVar).br(), fVar);
        if (com.xunmeng.pinduoduo.lego.v8.parser.l.a(ar.n(3, fVar).bt()) != WordBreak.BREAK_ALL) {
            z = false;
        }
        ar.e(com.xunmeng.pinduoduo.aop_defensor.i.b(aO, 0, e(aO, u, u2, z)), fVar);
    }

    public static Parser.Node f(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return Parser.Node.undefinedNode();
        }
        return new Parser.Node(s(cVar, fVar.Z(), ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).n));
    }

    public static Parser.Node g(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 1) {
            fVar.ad(499, list, new IllegalArgumentException("arrayList.get(0) is not Parser.Node"));
            return Parser.Node.undefinedNode();
        }
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (!(node.l instanceof Node)) {
            fVar.ad(499, list, new IllegalArgumentException("node.objectValue invalid: " + node.l));
            return Parser.Node.undefinedNode();
        }
        Object[] r = r((Node) node.l);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Parser.Node("width"));
        arrayList.add(new Parser.Node(s(cVar, fVar.Z(), ((Number) r[0]).floatValue())));
        arrayList.add(new Parser.Node("height"));
        arrayList.add(new Parser.Node(s(cVar, fVar.Z(), ((Number) r[1]).floatValue())));
        arrayList.add(new Parser.Node("lineCount"));
        arrayList.add(new Parser.Node(((Number) r[2]).intValue()));
        return Parser.Node.a((List<Parser.Node>) arrayList);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 1) {
            fVar.ad(499, null, new IllegalArgumentException("arrayList.get(0) is not Parser.Node"));
            ar.k(fVar);
            return;
        }
        ah n = ar.n(0, fVar);
        if (!(n.az instanceof Node)) {
            List<?> asList = Arrays.asList(n);
            fVar.ad(499, asList, new IllegalArgumentException("node.objectValue invalid: " + n.az));
            ar.k(fVar);
            return;
        }
        Object[] r = r((Node) n.az);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "width", new ah(s(cVar, fVar.Z(), ((Number) r[0]).floatValue())));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "height", new ah(s(cVar, fVar.Z(), ((Number) r[1]).floatValue())));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "lineCount", new ah(((Number) r[2]).intValue()));
        ar.g(hashMap, fVar);
    }

    public static Parser.Node m(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 1) {
            fVar.ad(787, list, new IllegalArgumentException("arrayList.get(0) is not Parser.Node"));
            return Parser.Node.undefinedNode();
        }
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (!(node.l instanceof Node)) {
            fVar.ad(787, list, new IllegalArgumentException("node.objectValue invalid: " + node.l));
            return Parser.Node.undefinedNode();
        }
        com.xunmeng.pinduoduo.lego.v8.parser.a attributeModel = ((Node) node.l).getAttributeModel();
        Object[] o = o(attributeModel, false, cVar);
        String str = attributeModel.Q;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Parser.Node(PayChannel.IconContentVO.TYPE_TEXT));
        arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, ((Number) o[2]).intValue())));
        arrayList.add(new Parser.Node("width"));
        arrayList.add(new Parser.Node(s(cVar, fVar.Z(), ((Number) o[0]).floatValue())));
        arrayList.add(new Parser.Node("height"));
        arrayList.add(new Parser.Node(s(cVar, fVar.Z(), ((Number) o[1]).floatValue())));
        return Parser.Node.a((List<Parser.Node>) arrayList);
    }

    public static Object[] o(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, boolean z, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        float f;
        Layout n = n(aVar);
        int lineCount = n.getLineCount();
        float f2 = 0.0f;
        if (lineCount >= 0) {
            f2 = n.getLineMax(0);
            f = n.getLineTop(1);
        } else {
            f = 0.0f;
        }
        if (z || cVar.aS()) {
            f2 = Math.max(f2, n.getWidth());
        }
        if (!z || lineCount < 0) {
            return new Object[]{Float.valueOf(f2), Float.valueOf(f), Integer.valueOf(n.getLineEnd(0))};
        }
        Object[][] objArr = (Object[][]) Array.newInstance(Object.class, lineCount, 3);
        int i = 0;
        while (i < lineCount) {
            Object[] objArr2 = new Object[3];
            objArr2[0] = Float.valueOf(n.getLineMax(i));
            int i2 = i + 1;
            objArr2[1] = Integer.valueOf(n.getLineTop(i2));
            objArr2[2] = Integer.valueOf(n.getLineEnd(i));
            objArr[i] = objArr2;
            i = i2;
        }
        return new Object[]{Float.valueOf(f2), Float.valueOf(f), Integer.valueOf(n.getLineEnd(0)), objArr};
    }

    public static void q(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 8) {
            ar.k(fVar);
            return;
        }
        Object[] p = p(cVar, ar.n(0, fVar).aO(), u(ar.n(1, fVar).br(), fVar), u(ar.n(2, fVar).br(), fVar), u(ar.n(3, fVar).br(), fVar), com.xunmeng.pinduoduo.lego.v8.parser.y.a(ar.n(4, fVar).bt()), ar.n(5, fVar).bt(), z(ar.n(6, fVar)), com.xunmeng.pinduoduo.lego.v8.parser.l.a(ar.n(7, fVar).bt()));
        ah ahVar = new ah();
        ahVar.aF = 5;
        ahVar.ar = 21;
        ahVar.aE = new ah[]{new ah(s(cVar, fVar.Z(), ((Number) p[0]).floatValue())), new ah(s(cVar, fVar.Z(), ((Number) p[1]).floatValue()))};
        ahVar.aJ = 2;
        ar.h(ahVar, fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] r(com.xunmeng.pinduoduo.lego.v8.node.Node r17) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.g.w.r(com.xunmeng.pinduoduo.lego.v8.node.Node):java.lang.Object[]");
    }

    private static int u(double d, com.xunmeng.el.v8.core.f fVar) {
        return com.xunmeng.pinduoduo.lego.v8.parser.d.a(d, fVar.K());
    }
}
