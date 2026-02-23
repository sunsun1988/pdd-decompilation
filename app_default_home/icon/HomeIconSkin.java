package com.xunmeng.pinduoduo.app_default_home.icon;

import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeIconSkin extends SkinConfig {
    public SkinIndicatorConfig indicator;
    public SkinMarginConfig margin;
    public OuterMargin outer_margin;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class OuterMargin {
        public int margin_top;
        public String margin_top_bg_color;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class SkinIndicatorConfig {
        public String bg_color;
        public String color;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class SkinMarginConfig {
        public int margin_bottom;
        public int margin_left;
        public int margin_right;
        public int margin_top;
    }

    public static boolean hasOuterMargin(HomeIconSkin homeIconSkin) {
        OuterMargin outerMargin;
        if (homeIconSkin != null && (outerMargin = homeIconSkin.outer_margin) != null && outerMargin.margin_top > 0) {
            return true;
        }
        return false;
    }
}
