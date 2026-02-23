package com.xunmeng.pinduoduo.app_base_ui.holder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EmptyHolder extends RecyclerView.ViewHolder {
    public static EmptyHolder create(ViewGroup viewGroup, int i) {
        return new EmptyHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
    }

    public EmptyHolder(View view) {
        super(view);
    }
}
