package com.xunmeng.pinduoduo.chat.mallsdk.entity;

import android.graphics.Color;
import com.xunmeng.pinduoduo.aop_defensor.h;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommonCardText implements Serializable {
    private static final String DEFAULT_COLOR = "#151516";
    public static final int SIZE_LARGE = 3;
    public static final int SIZE_NORMAL = 2;
    public static final int SIZE_SMALL = 1;
    public static final int WEIGHT_BOLD = 2;
    public static final int WEIGHT_NORMAL = 1;
    private String text;
    private TextIcon text_icon;
    private int size = 2;
    private String color = DEFAULT_COLOR;
    private int weight = 1;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class TextIcon implements Serializable {
        public int height;
        public String url;
        public int width;

        public TextIcon() {
        }
    }

    public int getColor() {
        try {
            return Color.parseColor(this.color);
        } catch (Exception unused) {
            return h.a(DEFAULT_COLOR);
        }
    }

    public int getSize() {
        int i = this.size;
        if (i == 1) {
            return 12;
        }
        if (i == 3) {
            return 16;
        }
        return 14;
    }

    public int getWeight() {
        if (this.weight == 2) {
            return 1;
        }
        return 0;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public String getText() {
        return this.text;
    }

    public TextIcon getTextIcon() {
        return this.text_icon;
    }
}
