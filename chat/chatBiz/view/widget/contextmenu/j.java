package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu;

import android.content.Context;
import android.text.Layout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatPrivacyTextView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(Layout layout, int i) {
        return i > 0 && layout.getLineForOffset(i) == layout.getLineForOffset(i - 1) + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float e(TextView textView, int i) {
        if (textView == null) {
            return 0.0f;
        }
        Layout layout = textView.getLayout();
        if (i > textView.length()) {
            i = textView.length();
        }
        int lineForOffset = layout.getLineForOffset(i);
        if (c(layout, i)) {
            return layout.getLineRight(lineForOffset - 1);
        }
        return layout.getPrimaryHorizontal(i);
    }

    public static int a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int b(ChatPrivacyTextView chatPrivacyTextView, int i, int i2, int i3, String str) {
        Layout layout = chatPrivacyTextView.getLayout();
        if (layout == null) {
            return -1;
        }
        int lineForVertical = layout.getLineForVertical(i2);
        if (c(layout, i3)) {
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if (i > lineRight - ((lineRight - ((int) layout.getPrimaryHorizontal(i3 - 1))) / 2)) {
                i3--;
            }
        }
        int lineForOffset = layout.getLineForOffset(i3);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineBottom = layout.getLineBottom(lineForOffset);
        int i4 = (lineBottom - lineTop) / 2;
        if ((lineForVertical == lineForOffset + 1 && i2 - lineBottom < i4) || (lineForVertical == lineForOffset - 1 && lineTop - i2 < i4)) {
            lineForVertical = lineForOffset;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i);
        if (i > ((int) layout.getLineRight(lineForVertical))) {
            offsetForHorizontal = layout.getLineEnd(lineForVertical);
        }
        if (offsetForHorizontal < l.t(chatPrivacyTextView.a(str)) - 1) {
            int i5 = offsetForHorizontal + 1;
            if (c(layout, i5)) {
                int lineRight2 = (int) layout.getLineRight(lineForVertical);
                if (i > lineRight2 - ((lineRight2 - ((int) layout.getPrimaryHorizontal(offsetForHorizontal))) / 2)) {
                    return i5;
                }
                return offsetForHorizontal;
            }
            return offsetForHorizontal;
        }
        return offsetForHorizontal;
    }

    public static int d(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(Layout layout, int i) {
        int lineForOffset = layout.getLineForOffset(i);
        if (c(layout, i)) {
            return layout.getLineBottom(lineForOffset - 1);
        }
        return layout.getLineBottom(lineForOffset);
    }

    public static boolean g(Layout layout, int i) {
        int lineCount = layout.getLineCount() - 1;
        if (lineCount == layout.getLineForOffset(i) && lineCount == layout.getLineForOffset(i - 1)) {
            return true;
        }
        return false;
    }

    public static boolean h(Layout layout, int i) {
        if (layout.getLineCount() - 1 == layout.getLineForOffset(i)) {
            return true;
        }
        return false;
    }
}
