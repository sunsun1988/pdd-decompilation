package com.xunmeng.pinduoduo.lego.v8.component;

import android.os.Build;
import android.widget.TextView;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.IconFontTextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ah extends h<IconFontTextView> {
    static a.b b = new a.b("richtext", 2);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public ah b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new ah(cVar, node);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: c */
    public IconFontTextView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        IconFontTextView iconFontTextView = new IconFontTextView(cVar.bI());
        if (Build.VERSION.SDK_INT >= 28) {
            iconFontTextView.setFallbackLineSpacing(false);
        }
        return iconFontTextView;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.h, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        super.applyAttribute(aVar, acVar);
        ((IconFontTextView) this.mView).setIncludeFontPadding(false);
        int[] f = acVar.f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            if (b2 != 52) {
                if (b2 == 87) {
                    ((IconFontTextView) this.mView).setLineHeight((int) aVar.aN);
                }
            } else {
                ((IconFontTextView) this.mView).setEllipsize(aVar.ae);
            }
        }
        if (aVar.b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(aVar.b) != 0) {
            try {
                ((IconFontTextView) this.mView).setText(com.xunmeng.pinduoduo.lego.v8.utils.h.a(this.legoContext, aVar.b, (TextView) this.mView));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return b;
    }

    public ah(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
