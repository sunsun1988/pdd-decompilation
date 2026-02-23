package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class TViewHolder {
    public Context context;
    private Direction direction;
    public ViewGroup parentView;
    public Object preHolderItem;
    protected View view;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum Direction {
        LEFT,
        MIDDLE,
        RIGHT
    }

    protected abstract int getResId();

    public abstract void inflate();

    public abstract void refresh(Message message);

    public View getView(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        this.view = layoutInflater.inflate(getResId(), viewGroup, false);
        inflate();
        return this.view;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Direction getDirection() {
        return this.direction;
    }
}
