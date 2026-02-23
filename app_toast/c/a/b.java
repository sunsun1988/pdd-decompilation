package com.xunmeng.pinduoduo.app_toast.c.a;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class b {
    public static TextView a(a aVar, View view) {
        if (view instanceof TextView) {
            if (view.getId() == -1) {
                view.setId(16908299);
            } else if (view.getId() != 16908299) {
                throw new IllegalArgumentException("You must set the ID value of TextView to android.R.id.message");
            }
            return (TextView) view;
        } else if (view.findViewById(16908299) instanceof TextView) {
            return (TextView) view.findViewById(16908299);
        } else {
            throw new IllegalArgumentException("You must include a TextView with an ID value of android.R.id.message");
        }
    }
}
