package com.xunmeng.pinduoduo.chat.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.rich.emoji.EmojiEditText;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MonitorContextMenuEditText extends EmojiEditText {
    private int chatLineHeight;
    private a mContextMenuListener;
    private b mSizeChangeListener;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a();
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bI);
        this.chatLineHeight = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        obtainStyledAttributes.recycle();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_menu_text_line_height_5830", true) && this.chatLineHeight != -1 && Build.VERSION.SDK_INT >= 28) {
            setLineHeight(this.chatLineHeight);
        }
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        a aVar = this.mContextMenuListener;
        if (aVar != null) {
            aVar.a(i);
        }
        return super.onTextContextMenuItem(i);
    }

    public MonitorContextMenuEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public MonitorContextMenuEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    public void insertAtCursor(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_insert_at_cursor_6140", true)) {
            int selectionStart = getSelectionStart();
            int selectionEnd = getSelectionEnd();
            Editable editableText = getEditableText();
            if (selectionStart >= 0 && selectionStart < editableText.length()) {
                if (selectionStart == selectionEnd) {
                    editableText.insert(selectionStart, str);
                    return;
                }
                editableText.replace(selectionStart, selectionEnd, str);
                Selection.setSelection(editableText, selectionStart + l.m(str));
                return;
            }
            editableText.append((CharSequence) str);
            return;
        }
        append(str);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b bVar = this.mSizeChangeListener;
        if (bVar != null && i4 > 0 && i4 != i2) {
            bVar.a();
        }
    }

    public MonitorContextMenuEditText(Context context) {
        super(context);
    }

    public void addSizeChangedListener(b bVar) {
        this.mSizeChangeListener = bVar;
    }

    public void setContextMenuListener(a aVar) {
        this.mContextMenuListener = aVar;
    }
}
