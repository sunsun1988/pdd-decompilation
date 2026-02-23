package com.xunmeng.pinduoduo.web_util;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.StyleTextEntity;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RichTextUtil {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum FontFamily {
        WALLET("wallet");
        
        public String name;

        FontFamily(String str) {
            this.name = str;
        }
    }

    public static SpannableStringBuilder a(List<StyleTextEntity> list, TextView textView, Context context) {
        int dip2px;
        int dip2px2;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.pushsdk.a.d);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                StyleTextEntity styleTextEntity = (StyleTextEntity) V.next();
                if (styleTextEntity != null) {
                    if (!TextUtils.isEmpty(styleTextEntity.getImg()) && textView != null) {
                        try {
                            spannableStringBuilder.append((CharSequence) "image_placeholder");
                            if (!TextUtils.isEmpty(styleTextEntity.getPointType()) && "rp".equals(styleTextEntity.getPointType())) {
                                dip2px2 = (int) (((styleTextEntity.getFont() * ScreenUtil.getDisplayWidth()) / 750.0f) + 0.5f);
                            } else {
                                dip2px2 = ScreenUtil.dip2px(styleTextEntity.getFont());
                            }
                            com.xunmeng.pinduoduo.web.meepo.ui.m mVar = new com.xunmeng.pinduoduo.web.meepo.ui.m(textView, styleTextEntity, ScreenUtil.dip2px(styleTextEntity.getWidth()), ScreenUtil.dip2px(styleTextEntity.getHeight()), dip2px2);
                            List<Integer> margin = styleTextEntity.getMargin();
                            if (margin != null && margin.size() > 0) {
                                int i = 0;
                                int intValue = margin.get(0).intValue();
                                if (margin.size() >= 3) {
                                    i = margin.get(2).intValue();
                                }
                                mVar.b(ScreenUtil.dip2px(intValue), ScreenUtil.dip2px(i));
                            }
                            spannableStringBuilder.setSpan(mVar, spannableStringBuilder.length() - 17, spannableStringBuilder.length(), 33);
                        } catch (Exception e) {
                            PLog.logE("Uno.RichTextUtil", "IllegalArgumentException img from net is unknown: " + styleTextEntity.getImg(), "0");
                            ThrowableExtension.printStackTrace(e);
                        }
                    } else if (!TextUtils.isEmpty(styleTextEntity.getTxt())) {
                        spannableStringBuilder.append((CharSequence) styleTextEntity.getTxt());
                        if (TextUtils.equals(styleTextEntity.getFontFamily(), FontFamily.WALLET.name) && context != null) {
                            spannableStringBuilder.setSpan(com.xunmeng.pinduoduo.widget.pay.a.c(context), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(styleTextEntity.getTxt()), spannableStringBuilder.length(), 33);
                        }
                        if (!TextUtils.isEmpty(styleTextEntity.getColor())) {
                            try {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(styleTextEntity.getColor())), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                            } catch (Exception e2) {
                                PLog.logE("Uno.RichTextUtil", "IllegalArgumentException color from net is unknown: " + styleTextEntity.getColor(), "0");
                                ThrowableExtension.printStackTrace(e2);
                            }
                        }
                        if (styleTextEntity.getFont() > 0.0f) {
                            if (!TextUtils.isEmpty(styleTextEntity.getPointType()) && com.xunmeng.pinduoduo.aop_defensor.l.R("rp", styleTextEntity.getPointType())) {
                                dip2px = (int) (((styleTextEntity.getFont() * ScreenUtil.getDisplayWidth()) / 750.0f) + 0.5f);
                            } else {
                                dip2px = ScreenUtil.dip2px(styleTextEntity.getFont());
                            }
                            try {
                                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(dip2px), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                            } catch (Exception e3) {
                                PLog.logE("Uno.RichTextUtil", "IllegalArgumentException font from net is unknown: " + styleTextEntity.getFont(), "0");
                                ThrowableExtension.printStackTrace(e3);
                            }
                        }
                        if (!TextUtils.isEmpty(styleTextEntity.getTextStyle())) {
                            try {
                                String textStyle = styleTextEntity.getTextStyle();
                                if (textStyle.contains("bold")) {
                                    spannableStringBuilder.setSpan(new StyleSpan(1), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                                }
                                if (textStyle.contains("italic")) {
                                    spannableStringBuilder.setSpan(new StyleSpan(2), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                                }
                                if (textStyle.contains("strike")) {
                                    spannableStringBuilder.setSpan(new StrikethroughSpan(), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                                }
                                if (textStyle.contains("underline")) {
                                    spannableStringBuilder.setSpan(new UnderlineSpan(), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                                }
                            } catch (Exception e4) {
                                PLog.logE("Uno.RichTextUtil", "IllegalArgumentException textStyle from net is unknown: " + styleTextEntity.getTextStyle(), "0");
                                ThrowableExtension.printStackTrace(e4);
                            }
                        }
                    }
                }
            }
            return spannableStringBuilder;
        }
        return new SpannableStringBuilder(com.pushsdk.a.d);
    }
}
