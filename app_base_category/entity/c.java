package com.xunmeng.pinduoduo.app_base_category.entity;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class c {
    public static boolean a(b bVar, b bVar2) {
        if (bVar2 != null && !TextUtils.isEmpty(bVar2.getFeedsId()) && !TextUtils.isEmpty(bVar.getFeedsId())) {
            return TextUtils.equals(bVar2.getFeedsId(), bVar.getFeedsId());
        }
        return false;
    }
}
