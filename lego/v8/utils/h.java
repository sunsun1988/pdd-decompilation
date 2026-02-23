package com.xunmeng.pinduoduo.lego.v8.utils;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.lego.v8.parser.y;
import com.xunmeng.pinduoduo.lego.v8.parser.z;
import com.xunmeng.pinduoduo.lego.v8.view.e;
import com.xunmeng.pinduoduo.lego.v8.view.m;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.ui.widget.rich.CenterLocalAndNetImageSpan;
import com.xunmeng.pinduoduo.ui.widget.rich.RichTextUtil;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    private static final String c = RichTextUtil.class.getSimpleName();

    public static SpannableStringBuilder a(com.xunmeng.pinduoduo.lego.v8.core.c cVar, List<StyleTextEntityV8> list, TextView textView) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            if (textView != null) {
                textView.getContext();
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.pushsdk.a.d);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                StyleTextEntityV8 styleTextEntityV8 = (StyleTextEntityV8) V.next();
                if (styleTextEntityV8 != null) {
                    if (!TextUtils.isEmpty(styleTextEntityV8.getImg()) && textView != null) {
                        try {
                            spannableStringBuilder.append((CharSequence) "image_placeholder");
                            int font = styleTextEntityV8.getFont();
                            CenterLocalAndNetImageSpan centerLocalAndNetImageSpan = new CenterLocalAndNetImageSpan(textView, e(styleTextEntityV8.getImg()), styleTextEntityV8.getWidth(), styleTextEntityV8.getHeight(), font);
                            List<Integer> margin = styleTextEntityV8.getMargin();
                            if (margin != null && margin.size() > 0) {
                                int i = 0;
                                int intValue = margin.get(0).intValue();
                                if (margin.size() >= 3) {
                                    i = margin.get(2).intValue();
                                }
                                centerLocalAndNetImageSpan.setMargin(intValue, i);
                            }
                            spannableStringBuilder.setSpan(centerLocalAndNetImageSpan, spannableStringBuilder.length() - 17, spannableStringBuilder.length(), 33);
                        } catch (Exception e) {
                            String str = c;
                            com.xunmeng.pinduoduo.lego.log.d.b(str, "IllegalArgumentException img from net is unknown: " + styleTextEntityV8.getImg());
                            ThrowableExtension.printStackTrace(e);
                        }
                    } else if (!TextUtils.isEmpty(styleTextEntityV8.getTxt())) {
                        if (d(styleTextEntityV8)) {
                            spannableStringBuilder.append((CharSequence) styleTextEntityV8.getTxt());
                            spannableStringBuilder.setSpan(new e.a().k(p.b(styleTextEntityV8.getTxtBackgroudColor())).l((int) styleTextEntityV8.getTxtCornerRadius()).m(p.b(styleTextEntityV8.getColor())).n(styleTextEntityV8.getFont()).o(y.b(styleTextEntityV8.getTextStyle())).t(styleTextEntityV8.getFontWeight()).s(styleTextEntityV8.getTextDecorationLine()).p((int) styleTextEntityV8.getY_offset()).q(styleTextEntityV8.getMarginLeft()).r(styleTextEntityV8.getMarginRight()).u(), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(styleTextEntityV8.getTxt()), spannableStringBuilder.length(), 33);
                        } else {
                            if (styleTextEntityV8.getMarginLeft() > 0) {
                                spannableStringBuilder.append((CharSequence) " ");
                                spannableStringBuilder.setSpan(new c(styleTextEntityV8.getMarginLeft()), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(" "), spannableStringBuilder.length(), 33);
                            }
                            spannableStringBuilder.append((CharSequence) styleTextEntityV8.getTxt());
                            if (styleTextEntityV8.getColor() != null) {
                                try {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(styleTextEntityV8.getColor().intValue()), spannableStringBuilder.length() - styleTextEntityV8.getTxt().length(), spannableStringBuilder.length(), 33);
                                } catch (Exception e2) {
                                    String str2 = c;
                                    com.xunmeng.pinduoduo.lego.log.d.b(str2, "IllegalArgumentException color from net is unknown: " + styleTextEntityV8.getColor());
                                    ThrowableExtension.printStackTrace(e2);
                                }
                            }
                            if (styleTextEntityV8.getFont() > 0) {
                                try {
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(styleTextEntityV8.getFont()), spannableStringBuilder.length() - styleTextEntityV8.getTxt().length(), spannableStringBuilder.length(), 33);
                                } catch (Exception e3) {
                                    String str3 = c;
                                    com.xunmeng.pinduoduo.lego.log.d.b(str3, "IllegalArgumentException font from net is unknown: " + styleTextEntityV8.getFont());
                                    ThrowableExtension.printStackTrace(e3);
                                }
                            }
                            if (styleTextEntityV8.getTextStyle() != null) {
                                try {
                                    String b = y.b(styleTextEntityV8.getTextStyle());
                                    if (b.contains("bold")) {
                                        spannableStringBuilder.setSpan(new StyleSpan(1), spannableStringBuilder.length() - styleTextEntityV8.getTxt().length(), spannableStringBuilder.length(), 33);
                                    }
                                    if (b.contains("italic")) {
                                        spannableStringBuilder.setSpan(new StyleSpan(2), spannableStringBuilder.length() - styleTextEntityV8.getTxt().length(), spannableStringBuilder.length(), 33);
                                    }
                                    if (b.contains("strike")) {
                                        spannableStringBuilder.setSpan(new StrikethroughSpan(), spannableStringBuilder.length() - styleTextEntityV8.getTxt().length(), spannableStringBuilder.length(), 33);
                                    }
                                    if (b.contains("underline")) {
                                        spannableStringBuilder.setSpan(new UnderlineSpan(), spannableStringBuilder.length() - styleTextEntityV8.getTxt().length(), spannableStringBuilder.length(), 33);
                                    }
                                } catch (Exception e4) {
                                    String str4 = c;
                                    com.xunmeng.pinduoduo.lego.log.d.b(str4, "IllegalArgumentException textStyle from net is unknown: " + styleTextEntityV8.getTextStyle());
                                    ThrowableExtension.printStackTrace(e4);
                                }
                            }
                            if (styleTextEntityV8.getY_offset() != 0.0f) {
                                spannableStringBuilder.setSpan(new m(b.s(cVar, styleTextEntityV8.getY_offset())), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(styleTextEntityV8.getTxt()), spannableStringBuilder.length(), 33);
                            }
                            int textDecorationLine = styleTextEntityV8.getTextDecorationLine();
                            if ((textDecorationLine & 1) != 0) {
                                spannableStringBuilder.setSpan(new UnderlineSpan(), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(styleTextEntityV8.getTxt()), spannableStringBuilder.length(), 33);
                            }
                            if ((textDecorationLine & 2) != 0) {
                                spannableStringBuilder.setSpan(new StrikethroughSpan(), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(styleTextEntityV8.getTxt()), spannableStringBuilder.length(), 33);
                            }
                            if (z.a(styleTextEntityV8.getFontWeight())) {
                                spannableStringBuilder.setSpan(new StyleSpan(1), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(styleTextEntityV8.getTxt()), spannableStringBuilder.length(), 33);
                            }
                            if (styleTextEntityV8.getMarginRight() > 0) {
                                spannableStringBuilder.append((CharSequence) " ");
                                spannableStringBuilder.setSpan(new c(styleTextEntityV8.getMarginRight()), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(" "), spannableStringBuilder.length(), 33);
                            }
                        }
                    }
                }
            }
            return spannableStringBuilder;
        }
        return new SpannableStringBuilder(com.pushsdk.a.d);
    }

    public static SpannableStringBuilder b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new SpannableStringBuilder(com.pushsdk.a.d);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.pushsdk.a.d);
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                if (jSONObject != null && jSONObject.has(PayChannel.IconContentVO.TYPE_TEXT)) {
                    String string = jSONObject.getString(PayChannel.IconContentVO.TYPE_TEXT);
                    spannableStringBuilder.append((CharSequence) string);
                    if (jSONObject.has("color")) {
                        try {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(jSONObject.getInt("color")), spannableStringBuilder.length() - string.length(), spannableStringBuilder.length(), 33);
                        } catch (Exception e) {
                            String str = c;
                            com.xunmeng.pinduoduo.lego.log.d.b(str, "IllegalArgumentException color from net is unknown: " + jSONObject.getInt("color"));
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                }
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.lego.log.d.b(c, "getRichText style parse error");
                ThrowableExtension.printStackTrace(e2);
            }
        }
        return spannableStringBuilder;
    }

    private static boolean d(StyleTextEntityV8 styleTextEntityV8) {
        if (styleTextEntityV8.getTxtCornerRadius() <= 0.0f && styleTextEntityV8.getTxtBackgroudColor() == null) {
            return false;
        }
        return true;
    }

    private static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://") && !str.startsWith("local://")) {
            if (str.startsWith("//")) {
                return "https:" + str;
            }
            return "https://" + str;
        }
        return str;
    }
}
