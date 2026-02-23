package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.chat.foundation.widget.h;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatSuggestionResponse;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatSuggestionView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    public static final String f11394a = "ChatSuggestionView";
    private h c;
    private boolean d;

    public ChatSuggestionView(Context context) {
        this(context, null);
    }

    public ChatSuggestionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b(ChatSuggestionResponse chatSuggestionResponse) {
        if (chatSuggestionResponse != null && this.d) {
            if (chatSuggestionResponse.isValid()) {
                this.c.d(chatSuggestionResponse);
                return;
            } else {
                this.c.d(null);
                return;
            }
        }
        this.c.d(null);
    }

    private void e() {
        this.c = new h();
        setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        setAdapter(this.c);
    }

    public void setListener(h.a aVar) {
        this.c.b = aVar;
    }

    public void setScene(boolean z) {
        this.c.c = z;
    }

    public ChatSuggestionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        e();
    }

    public void setValid(boolean z) {
        this.d = z;
    }
}
