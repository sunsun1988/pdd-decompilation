package com.xunmeng.pinduoduo.timeline.remindlist.constant;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.remindlist.d.d;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RemindListConsts {

    /* renamed from: a  reason: collision with root package name */
    public static final int f24613a = ScreenUtil.dip2px(54.0f);
    public static final int b = ScreenUtil.dip2px(40.0f);
    public static final int c = ScreenUtil.dip2px(40.0f);
    public static final int d = ScreenUtil.dip2px(12.0f);
    public static final int e = ScreenUtil.dip2px(8.0f);
    public static final int f = ScreenUtil.dip2px(10.0f);
    public static final int g = ScreenUtil.dip2px(8.0f);
    public static final int h = ScreenUtil.dip2px(12.0f);
    public static final int i = ScreenUtil.dip2px(2.0f);
    public static final int j = ScreenUtil.dip2px(12.0f);
    public static final int k = ScreenUtil.dip2px(7.0f);
    public static final int l;
    public static final int m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public static final int s;
    public static final int t;
    public static final int u;
    public static final int v;
    public static final int w;
    public static final int x;
    public static final int y;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface InteractionJumpStyle {
        @Deprecated
        public static final int JUMP_TYPE_KEYBOARD_TOPIC = 5;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface NotificationShowType {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface QuickCommentState {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface RemindAdditionModuleType {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface RemindEntranceSource {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface RemindListFooterStyle {
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum RemindListLoadMoreStyle {
        LOAD_MORE_FAILED
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface RemindListViewType {
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum RemindUniversalTemplateQuickCommentType {
        VIEW_TYPE_UNIVERSAL_TEMPLATE_NORMAL,
        VIEW_TYPE_UNIVERSAL_TEMPLATE_QUICK
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum RemindUniversalTemplateRightPartType {
        UNKNOWN,
        IMAGE,
        TEXT,
        BUTTON,
        TAG;

        public static int convertToBitType(int i) {
            RemindUniversalTemplateRightPartType remindUniversalTemplateRightPartType = UNKNOWN;
            if (i != remindUniversalTemplateRightPartType.ordinal()) {
                return i - 1;
            }
            return remindUniversalTemplateRightPartType.ordinal();
        }

        public static RemindUniversalTemplateRightPartType getByValue(int i) {
            RemindUniversalTemplateRightPartType[] values;
            for (RemindUniversalTemplateRightPartType remindUniversalTemplateRightPartType : values()) {
                if (remindUniversalTemplateRightPartType.ordinal() == i) {
                    return remindUniversalTemplateRightPartType;
                }
            }
            return UNKNOWN;
        }
    }

    static {
        int l2 = d.l(RemindUniversalTemplateQuickCommentType.values().length);
        l = l2;
        int l3 = d.l(RemindUniversalTemplateRightPartType.values().length - 1);
        m = l3;
        n = 1 << (l2 + l3);
        o = ScreenUtil.dip2px(48.0f);
        p = ScreenUtil.dip2px(30.0f);
        q = ScreenUtil.dip2px(80.0f);
        r = ScreenUtil.dip2px(100.0f);
        s = ScreenUtil.dip2px(185.0f);
        t = ScreenUtil.dip2px(215.0f);
        u = ScreenUtil.dip2px(191.0f);
        v = ScreenUtil.dip2px(48.0f);
        w = ScreenUtil.dip2px(98.0f);
        x = ScreenUtil.dip2px(72.0f);
        y = ScreenUtil.dip2px(8.0f);
    }

    public static int A(int i2) {
        return w * i2;
    }

    public static int z(int i2, int i3, int i4, int i5) {
        int i6;
        int min = (o * Math.min(i2, 1)) + (q * Math.min(i2, 1));
        if (i2 > 3) {
            i6 = p;
        } else {
            i6 = 0;
        }
        return min + i6 + (r * Math.min(i2, 3)) + (s * i3) + (t * i4) + (u * i5) + v;
    }
}
