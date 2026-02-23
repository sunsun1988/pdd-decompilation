package com.xunmeng.pinduoduo.app_widget.stub.entity;

import android.graphics.RectF;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TemplateDataWidget {
    private Attributes attributes;
    private List<ElementsItem> elements;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class Attributes {
        private boolean isFlash;
        private Style style;

        int getHeight() {
            Style style = this.style;
            if (style == null) {
                return 0;
            }
            return style.height;
        }

        int getLeft() {
            Style style = this.style;
            if (style == null) {
                return 0;
            }
            return style.left;
        }

        int getTop() {
            Style style = this.style;
            if (style == null) {
                return 0;
            }
            return style.top;
        }

        int getWidth() {
            Style style = this.style;
            if (style == null) {
                return 0;
            }
            return style.width;
        }

        private Attributes() {
        }
    }

    public RectF getFlashPadding() {
        List<ElementsItem> list = this.elements;
        if (list == null) {
            return null;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ElementsItem elementsItem = (ElementsItem) V.next();
            if (elementsItem != null) {
                Attributes attributes = elementsItem.attributes;
                if (attributes.isFlash) {
                    int width = attributes.getWidth();
                    int height = attributes.getHeight();
                    RectF rectF = new RectF();
                    rectF.top = Math.max(0, attributes.getTop());
                    rectF.left = Math.max(0, attributes.getLeft());
                    rectF.right = Math.max(0.0f, (getTotalWidth() - rectF.left) - width);
                    rectF.bottom = Math.max(0.0f, (getTotalHeight() - rectF.top) - height);
                    return rectF;
                }
            }
        }
        return null;
    }

    public float getTotalHeight() {
        Attributes attributes = this.attributes;
        if (attributes == null) {
            return 0.0f;
        }
        return attributes.getHeight();
    }

    public float getTotalWidth() {
        Attributes attributes = this.attributes;
        if (attributes == null) {
            return 0.0f;
        }
        return attributes.getWidth();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class ElementsItem {
        private Attributes attributes;

        private ElementsItem() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class Style {
        private int height;
        private int left;
        private int top;
        private int width;

        private Style() {
        }
    }
}
