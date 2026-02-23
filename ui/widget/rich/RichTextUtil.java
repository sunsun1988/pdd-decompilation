package com.xunmeng.pinduoduo.ui.widget.rich;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RichTextUtil {
    private static final String TAG = "RichTextUtil";

    public static SpannableStringBuilder getStyleTextFromNet(List<StyleTextEntity> list) {
        return getStyleTextAndImageFromNet(list, null);
    }

    public static SpannableStringBuilder getStyleTextAndImageFromNet(List<StyleTextEntity> list, TextView textView) {
        int dip2px;
        int dip2px2;
        if (list != null && l.u(list) > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a.d);
            Iterator V = l.V(list);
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
                            CenterLocalAndNetImageSpan centerLocalAndNetImageSpan = new CenterLocalAndNetImageSpan(textView, styleTextEntity.getImg(), ScreenUtil.dip2px(styleTextEntity.getWidth()), ScreenUtil.dip2px(styleTextEntity.getHeight()), dip2px2);
                            List<Integer> margin = styleTextEntity.getMargin();
                            if (margin != null && margin.size() > 0) {
                                int i = 0;
                                int intValue = margin.get(0).intValue();
                                if (margin.size() >= 3) {
                                    i = margin.get(2).intValue();
                                }
                                centerLocalAndNetImageSpan.setMargin(ScreenUtil.dip2px(intValue), ScreenUtil.dip2px(i));
                            }
                            spannableStringBuilder.setSpan(centerLocalAndNetImageSpan, spannableStringBuilder.length() - 17, spannableStringBuilder.length(), 33);
                        } catch (Exception unused) {
                            String str = TAG;
                            Logger.logE(str, "IllegalArgumentException img from net is unknown: " + styleTextEntity.getImg(), "0");
                        }
                    } else if (!TextUtils.isEmpty(styleTextEntity.getTxt())) {
                        spannableStringBuilder.append((CharSequence) styleTextEntity.getTxt());
                        if (!TextUtils.isEmpty(styleTextEntity.getColor())) {
                            try {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(styleTextEntity.getColor())), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                            } catch (Exception unused2) {
                                String str2 = TAG;
                                Logger.logE(str2, "IllegalArgumentException color from net is unknown: " + styleTextEntity.getColor(), "0");
                            }
                        }
                        if (styleTextEntity.getFont() > 0.0f) {
                            if (!TextUtils.isEmpty(styleTextEntity.getPointType()) && l.R("rp", styleTextEntity.getPointType())) {
                                dip2px = (int) (((styleTextEntity.getFont() * ScreenUtil.getDisplayWidth()) / 750.0f) + 0.5f);
                            } else {
                                dip2px = ScreenUtil.dip2px(styleTextEntity.getFont());
                            }
                            try {
                                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(dip2px), spannableStringBuilder.length() - styleTextEntity.getTxt().length(), spannableStringBuilder.length(), 33);
                            } catch (Exception unused3) {
                                String str3 = TAG;
                                Logger.logE(str3, "IllegalArgumentException font from net is unknown: " + styleTextEntity.getFont(), "0");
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
                            } catch (Exception unused4) {
                                String str4 = TAG;
                                Logger.logE(str4, "IllegalArgumentException textStyle from net is unknown: " + styleTextEntity.getTextStyle(), "0");
                            }
                        }
                    }
                }
            }
            return spannableStringBuilder;
        }
        return new SpannableStringBuilder(a.d);
    }
}
