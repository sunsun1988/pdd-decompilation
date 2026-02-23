package com.xunmeng.pinduoduo.chat.base.lego;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class au {

    /* renamed from: a  reason: collision with root package name */
    public LegoView f9003a;
    public Fragment b;
    public Context c;
    public ao d;
    public HashMap<String, Object> e;

    public au(LegoView legoView, Fragment fragment, Context context, ao aoVar, HashMap<String, Object> hashMap) {
        this.e = new HashMap<>();
        this.f9003a = legoView;
        this.b = fragment;
        this.c = context;
        this.d = aoVar;
        if (hashMap != null) {
            this.e = hashMap;
        }
    }
}
