package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Looper;
import android.support.v7.widget.AppCompatImageView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.router.ModuleService;
import com.xunmeng.router.Router;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class IconSVGView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26188a;
    public static IconSVGHelper b;
    private static Map<String, TextPaint> c = new WeakHashMap();
    private String d;
    private String e;
    private float f;
    private String g;
    private boolean h;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface IconSVGHelper extends ModuleService {
        boolean setSVG(IconSVGView iconSVGView, int i, float f, int i2, int i3);

        boolean setSVG(IconSVGView iconSVGView, String str, float f, String str2, String str3);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class a {
        private String h;
        private String i;
        private String j;
        private float k;

        public a(IconSVGView iconSVGView) {
            this.h = iconSVGView.g;
            this.i = iconSVGView.d;
            this.j = iconSVGView.e;
            this.k = iconSVGView.f;
        }

        public a b(String str) {
            if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 1) {
                str = Integer.toHexString(str.charAt(0));
            }
            this.h = str;
            return this;
        }

        public boolean g() {
            return IconSVGView.this.setSVG(this.h, this.k, this.i, this.j);
        }

        public a d(int i) {
            this.i = IconSVGView.toHexEncodingString(i);
            return this;
        }

        public a e(int i) {
            this.j = IconSVGView.toHexEncodingString(i);
            return this;
        }

        public a c(String str) {
            this.i = str;
            return this;
        }

        public a f(float f) {
            this.k = f;
            return this;
        }
    }

    public IconSVGView(Context context) {
        this(context, null);
    }

    public IconSVGView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private TextPaint getMainThreadIconPaint() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f26188a, false, 24028);
        if (c2.f1422a) {
            return (TextPaint) c2.b;
        }
        String iconFontPath = getIconFontPath();
        if (this.h) {
            iconFontPath = "iconfont/iconfont.ttf";
        }
        TextPaint textPaint = (TextPaint) com.xunmeng.pinduoduo.aop_defensor.l.h(c, iconFontPath);
        if (textPaint == null) {
            textPaint = new TextPaint(65);
            try {
                Typeface createFromAsset = Typeface.createFromAsset(getContext().getAssets(), iconFontPath);
                if (createFromAsset != null) {
                    textPaint.setTypeface(createFromAsset);
                }
            } catch (Exception e) {
                Logger.logE("Pdd.IconSVGView", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
            textPaint.setStyle(Paint.Style.FILL);
            textPaint.setTextAlign(Paint.Align.CENTER);
            com.xunmeng.pinduoduo.aop_defensor.l.I(c, iconFontPath, textPaint);
        }
        return textPaint;
    }

    private static IconSVGHelper getSVGHelper() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f26188a, true, 24026);
        if (c2.f1422a) {
            return (IconSVGHelper) c2.b;
        }
        if (b == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076c2", "0");
            if (Router.hasRoute("IconSVGView.IconSVGHelper")) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076c3", "0");
                b = (IconSVGHelper) Router.build("IconSVGView.IconSVGHelper").getModuleService(IconSVGHelper.class);
            }
        }
        return b;
    }

    private void init(Context context, AttributeSet attributeSet) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{context, attributeSet}, this, f26188a, false, 24008).f1422a) {
            return;
        }
        setScaleType(ImageView.ScaleType.CENTER);
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bi);
        if (obtainStyledAttributes != null) {
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(0);
            this.e = obtainStyledAttributes.getString(3);
            if (colorStateList != null) {
                this.d = toHexEncodingString(colorStateList.getDefaultColor());
                if (TextUtils.isEmpty(this.e)) {
                    this.e = toHexEncodingString(colorStateList.getColorForState(new int[]{16842919}, 0));
                }
            }
            this.f = obtainStyledAttributes.getDimensionPixelSize(1, 10);
            this.g = obtainStyledAttributes.getString(2);
            this.h = obtainStyledAttributes.getBoolean(4, false);
            obtainStyledAttributes.recycle();
        }
        if (!setSVG(this.g, this.f, this.d, this.e)) {
            StringBuilder sb = new StringBuilder();
            sb.append("set SVG resource failed with svgCode = ");
            sb.append(this.g);
            sb.append(", fontSize = ");
            sb.append(this.f);
            sb.append(", normalColor = ");
            sb.append(this.d);
            sb.append(", pressedColor = ");
            sb.append(this.e);
            sb.append(", SVGHelper is null ? :");
            if (b == null) {
                z = true;
            }
            sb.append(z);
            Logger.logE("Pdd.IconSVGView", sb.toString(), "0");
        }
        com.xunmeng.pinduoduo.app_base_ui.helper.d.a(this.g, getRootView());
    }

    public static String toHexEncodingString(int i) {
        String hexString;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i)}, null, f26188a, true, 24030);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (i == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String hexString2 = Integer.toHexString(Color.red(i));
        String hexString3 = Integer.toHexString(Color.green(i));
        String hexString4 = Integer.toHexString(Color.blue(i));
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(Integer.toHexString(i)) == 6) {
            hexString = "FF";
        } else {
            hexString = Integer.toHexString(Color.alpha(i));
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(hexString2) == 1) {
            hexString2 = "0" + hexString2;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(hexString3) == 1) {
            hexString3 = "0" + hexString3;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(hexString4) == 1) {
            hexString4 = "0" + hexString4;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(hexString) == 1) {
            hexString = "0" + hexString;
        }
        sb.append("#");
        sb.append(hexString);
        sb.append(hexString2);
        sb.append(hexString3);
        sb.append(hexString4);
        return sb.toString();
    }

    public a edit() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f26188a, false, 24025);
        if (c2.f1422a) {
            return (a) c2.b;
        }
        return new a(this);
    }

    public TextPaint getIconPaint() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f26188a, false, 24027);
        if (c2.f1422a) {
            return (TextPaint) c2.b;
        }
        if (AbTest.instance().isFlowControl("ab_personal_async_load_view_5440", true)) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                return getMainThreadIconPaint();
            }
            TextPaint textPaint = new TextPaint(65);
            try {
                Typeface createFromAsset = Typeface.createFromAsset(getContext().getAssets(), getIconFontPath());
                if (createFromAsset != null) {
                    textPaint.setTypeface(createFromAsset);
                }
            } catch (Exception unused) {
            }
            textPaint.setStyle(Paint.Style.FILL);
            textPaint.setTextAlign(Paint.Align.CENTER);
            return textPaint;
        }
        return getMainThreadIconPaint();
    }

    public boolean setFontSize(float f) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Float(f)}, this, f26188a, false, 24009);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (Float.compare(f, this.f) == 0) {
            return true;
        }
        return setSVG(this.g, f, this.d, this.e);
    }

    public boolean setSVG(int i, float f, int i2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i), new Float(f), new Integer(i2)}, this, f26188a, false, 24021);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        IconSVGHelper sVGHelper = getSVGHelper();
        if (sVGHelper == null || !sVGHelper.setSVG(this, i, f, i2, 0)) {
            return false;
        }
        return true;
    }

    public boolean setSVG(int i, float f, int i2, int i3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i), new Float(f), new Integer(i2), new Integer(i3)}, this, f26188a, false, 24024);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        IconSVGHelper sVGHelper = getSVGHelper();
        if (sVGHelper == null || !sVGHelper.setSVG(this, i, f, i2, i3)) {
            return false;
        }
        return true;
    }

    public boolean setSVG(int i, float f, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i), new Float(f), str}, this, f26188a, false, 24022);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        IconSVGHelper sVGHelper = getSVGHelper();
        if (sVGHelper == null || !sVGHelper.setSVG(this, Integer.toHexString(i), f, str, (String) null)) {
            return false;
        }
        return true;
    }

    public boolean setSVG(int i, float f, String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i), new Float(f), str, str2}, this, f26188a, false, 24023);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        IconSVGHelper sVGHelper = getSVGHelper();
        if (sVGHelper == null || !sVGHelper.setSVG(this, Integer.toHexString(i), f, str, str2)) {
            return false;
        }
        return true;
    }

    public boolean setSVG(String str, float f, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Float(f), str2}, this, f26188a, false, 24019);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.app_base_ui.helper.d.a(this.g, getRootView());
        IconSVGHelper sVGHelper = getSVGHelper();
        if (sVGHelper == null || !sVGHelper.setSVG(this, str, f, str2, (String) null)) {
            return false;
        }
        return true;
    }

    public boolean setSVG(String str, float f, String str2, String str3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Float(f), str2, str3}, this, f26188a, false, 24020);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.app_base_ui.helper.d.a(this.g, getRootView());
        IconSVGHelper sVGHelper = getSVGHelper();
        if (sVGHelper == null || !sVGHelper.setSVG(this, str, f, str2, str3)) {
            return false;
        }
        return true;
    }

    public boolean setText(int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f26188a, false, 24016);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return setText(Integer.toHexString(i));
    }

    public boolean setText(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f26188a, false, 24015);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (TextUtils.equals(str, this.g)) {
            return true;
        }
        return setSVG(str, this.f, this.d);
    }

    public boolean setTextAndColor(String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2}, this, f26188a, false, 24017);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return setTextAndColor(str, str2, null);
    }

    public boolean setTextAndColor(String str, String str2, String str3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2, str3}, this, f26188a, false, 24018);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (TextUtils.equals(str, this.g) && TextUtils.equals(str2, this.d) && TextUtils.equals(str3, this.e)) {
            return true;
        }
        return setSVG(str, this.f, str2, str3);
    }

    public boolean setTextColor(int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f26188a, false, 24011);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return setTextColor(i, 0);
    }

    public boolean setTextColor(int i, int i2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f26188a, false, 24014);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return setTextColor(toHexEncodingString(i), toHexEncodingString(i2));
    }

    public boolean setTextColor(ColorStateList colorStateList) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{colorStateList}, this, f26188a, false, 24012);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return setTextColor(toHexEncodingString(colorStateList.getDefaultColor()), toHexEncodingString(colorStateList.getColorForState(new int[]{16842919}, 0)));
    }

    public boolean setTextColor(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f26188a, false, 24010);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return setTextColor(str, (String) null);
    }

    public boolean setTextColor(String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2}, this, f26188a, false, 24013);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (TextUtils.equals(str, this.d) && TextUtils.equals(str2, this.e)) {
            return true;
        }
        return setSVG(this.g, this.f, str, str2);
    }

    public void updateAttrs(String str, String str2, float f, String str3) {
        this.d = str;
        this.e = str2;
        this.f = f;
        this.g = str3;
    }

    public IconSVGView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = false;
        init(context, attributeSet);
    }

    public static void init(IconSVGHelper iconSVGHelper) {
        b = iconSVGHelper;
    }

    public void setUseNormalSVG(boolean z) {
        this.h = z;
    }

    public String getIconFontPath() {
        return "iconfont/iconfont.ttf";
    }

    public String getNormalColor() {
        return this.d;
    }

    public String getSvgCodeStr() {
        return this.g;
    }
}
