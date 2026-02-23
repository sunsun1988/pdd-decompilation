package com.xunmeng.pinduoduo.goods.entity;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BasePriceSection {
    @SerializedName("after_coupon_jump_url")
    private String afterCouponJumpUrl;
    @SerializedName("after_coupon_tag_desc")
    private String afterCouponTagDesc;
    @SerializedName("after_coupon_tag_rich")
    private List<AfterCouponTagRich> afterCouponTagRichList;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class AfterCouponTagRich {
        @SerializedName("color")
        private String color;
        @SerializedName("font")
        private int font;
        @SerializedName("space")
        private int space;
        @SerializedName("txt")
        private String txt;
        @SerializedName("type")
        private int type;

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public interface Type {
        }

        public static SpannableStringBuilder getTagContentRich(List<AfterCouponTagRich> list, int i) {
            int m;
            int space;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i2 = 0;
            while (V.hasNext()) {
                AfterCouponTagRich afterCouponTagRich = (AfterCouponTagRich) V.next();
                int type = afterCouponTagRich.getType();
                if (type == 1) {
                    String txt = afterCouponTagRich.getTxt();
                    if (!TextUtils.isEmpty(txt)) {
                        spannableStringBuilder.append((CharSequence) txt);
                        m = com.xunmeng.pinduoduo.aop_defensor.l.m(txt) + i2;
                        String color = afterCouponTagRich.getColor();
                        if (!TextUtils.isEmpty(color)) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(color, -1)), i2, m, 33);
                        }
                        int font = afterCouponTagRich.getFont();
                        if (font > 0) {
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(font - i)), i2, m, 33);
                        }
                        i2 = m;
                    }
                } else if (type == 2 && (space = afterCouponTagRich.getSpace()) > 0) {
                    spannableStringBuilder.append((CharSequence) " ");
                    m = i2 + 1;
                    spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(space)), i2, m, 33);
                    i2 = m;
                }
            }
            return spannableStringBuilder;
        }

        public static SpannableStringBuilder getTagContentRichAlignBottom(List<AfterCouponTagRich> list, int i, int i2) {
            float f;
            int space;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i3 = 0;
            while (V.hasNext()) {
                AfterCouponTagRich afterCouponTagRich = (AfterCouponTagRich) V.next();
                int type = afterCouponTagRich.getType();
                if (type == 1) {
                    String txt = afterCouponTagRich.getTxt();
                    if (!TextUtils.isEmpty(txt)) {
                        spannableStringBuilder.append((CharSequence) txt);
                        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(txt) + i3;
                        String color = afterCouponTagRich.getColor();
                        if (!TextUtils.isEmpty(color)) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(color, -1)), i3, m, 33);
                        }
                        int font = afterCouponTagRich.getFont();
                        boolean contains = txt.contains("/");
                        int i4 = 0;
                        while (i4 < com.xunmeng.pinduoduo.aop_defensor.l.m(txt)) {
                            int i5 = font - i;
                            if (i5 < i2) {
                                i5 = i2;
                            }
                            if (isCharNeedOffset(txt.charAt(i4))) {
                                int dip2px = ScreenUtil.dip2px(i5);
                                if (contains) {
                                    f = com.xunmeng.pinduoduo.goods.utils.a.d;
                                } else {
                                    f = 0.0f;
                                }
                                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.goods.v.f(dip2px, f), i3, i3 + 1, 33);
                            } else {
                                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(i5)), i3, i3 + 1, 33);
                            }
                            i4++;
                            i3++;
                        }
                        i3 = m;
                    }
                } else if (type == 2 && (space = afterCouponTagRich.getSpace()) > 0) {
                    spannableStringBuilder.append((CharSequence) " ");
                    int i6 = i3 + 1;
                    spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(space)), i3, i6, 33);
                    i3 = i6;
                }
            }
            return spannableStringBuilder;
        }

        public static boolean isCharNeedOffset(char c) {
            if ((c >= 19968 && c <= 40869) || c == '/') {
                return true;
            }
            return false;
        }

        public String getContentDescription() {
            String str = this.txt;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String toString() {
            return "AfterCouponTagRich{txt='" + this.txt + "', color='" + this.color + "', font=" + this.font + ", type=" + this.type + ", space=" + this.space + '}';
        }

        public void setColor(String str) {
            this.color = str;
        }

        public void setFont(int i) {
            this.font = i;
        }

        public void setSpace(int i) {
            this.space = i;
        }

        public void setTxt(String str) {
            this.txt = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getColor() {
            return this.color;
        }

        public int getFont() {
            return this.font;
        }

        public int getSpace() {
            return this.space;
        }

        public String getTxt() {
            return this.txt;
        }

        public int getType() {
            return this.type;
        }
    }

    public void setAfterCouponJumpUrl(String str) {
        this.afterCouponJumpUrl = str;
    }

    public void setAfterCouponTagDesc(String str) {
        this.afterCouponTagDesc = str;
    }

    public void setAfterCouponTagRichList(List<AfterCouponTagRich> list) {
        this.afterCouponTagRichList = list;
    }

    public String getAfterCouponJumpUrl() {
        return this.afterCouponJumpUrl;
    }

    public String getAfterCouponTagDesc() {
        return this.afterCouponTagDesc;
    }

    public List<AfterCouponTagRich> getAfterCouponTagRichList() {
        return this.afterCouponTagRichList;
    }
}
