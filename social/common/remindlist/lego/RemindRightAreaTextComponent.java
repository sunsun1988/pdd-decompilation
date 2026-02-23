package com.xunmeng.pinduoduo.social.common.remindlist.lego;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.e;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RemindRightAreaTextComponent extends e<FrameLayout> {
    static final a.b nodeDescription = new a.b("com.xunmeng.pinduoduo.social.common.remindlist.lego.RemindRightAreaTextComponent", -1);
    private TextView tvRight;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.remindlist.lego.RemindRightAreaTextComponent$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f22092a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[YogaAlign.values().length];
            b = iArr;
            try {
                iArr[YogaAlign.FLEX_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[YogaAlign.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[YogaAlign.FLEX_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[YogaJustify.values().length];
            f22092a = iArr2;
            try {
                iArr2[YogaJustify.FLEX_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22092a[YogaJustify.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22092a[YogaJustify.FLEX_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static e.a createComponentBuilder() {
        return new e.a() { // from class: com.xunmeng.pinduoduo.social.common.remindlist.lego.RemindRightAreaTextComponent.1
            @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
            public a<?> b(c cVar, Node node) {
                return new RemindRightAreaTextComponent(cVar, node);
            }

            @Override // com.xunmeng.pinduoduo.lego.v8.component.e.a
            public Class<?> a() {
                return RemindRightAreaTextComponent.class;
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x018b, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r11, "left") != false) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ae  */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void applyCustomProperty(org.json.JSONObject r10, com.xunmeng.pinduoduo.lego.v8.parser.a r11) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.remindlist.lego.RemindRightAreaTextComponent.applyCustomProperty(org.json.JSONObject, com.xunmeng.pinduoduo.lego.v8.parser.a):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public FrameLayout createView(c cVar, Node node) {
        int i;
        FrameLayout frameLayout = new FrameLayout(cVar.bI());
        this.tvRight = new TextView(cVar.bI());
        int i2 = -2;
        if (node.getAttributeModel().gd() > 0.0f) {
            i = ScreenUtil.dip2px(node.getAttributeModel().gd());
        } else {
            i = -2;
        }
        if (node.getAttributeModel().ge() > 0.0f) {
            i2 = ScreenUtil.dip2px(node.getAttributeModel().ge());
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        layoutParams.gravity = 17;
        int i3 = 0;
        if (node.getAttributeModel().gg() == YogaFlexDirection.ROW) {
            int b = l.b(AnonymousClass2.f22092a, node.getAttributeModel().gh().ordinal());
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        i3 = 5;
                    }
                } else {
                    i3 = 1;
                }
            } else {
                i3 = 3;
            }
            int b2 = l.b(AnonymousClass2.b, node.getAttributeModel().gf().ordinal());
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 == 3) {
                        i3 |= 80;
                    }
                } else {
                    i3 |= 16;
                }
            } else {
                i3 |= 48;
            }
        } else if (node.getAttributeModel().gg() == YogaFlexDirection.COLUMN) {
            int b3 = l.b(AnonymousClass2.f22092a, node.getAttributeModel().gh().ordinal());
            if (b3 != 1) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        i3 = 80;
                    }
                } else {
                    i3 = 16;
                }
            } else {
                i3 = 48;
            }
            int b4 = l.b(AnonymousClass2.b, node.getAttributeModel().gf().ordinal());
            if (b4 != 1) {
                if (b4 != 2) {
                    if (b4 == 3) {
                        i3 |= 5;
                    }
                } else {
                    i3 |= 1;
                }
            } else {
                i3 |= 3;
            }
        }
        this.tvRight.setGravity(i3);
        frameLayout.addView(this.tvRight, layoutParams);
        return frameLayout;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    public Parser.Node onDomAction(String str, List<Parser.Node> list) {
        return Parser.Node.undefinedNode();
    }

    public RemindRightAreaTextComponent(c cVar, Node node) {
        super(cVar, node);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return nodeDescription;
    }
}
