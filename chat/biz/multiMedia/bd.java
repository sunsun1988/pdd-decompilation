package com.xunmeng.pinduoduo.chat.biz.multiMedia;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bd {
    private final ConcurrentHashMap<String, ArrayList<Photo>> q = new ConcurrentHashMap<>();
    private final Map<String, com.xunmeng.pinduoduo.chat.biz.multiMedia.c.g> r = new HashMap();
    private final Map<String, Bitmap> s = new HashMap(2);
    private final Map<String, String> t = new HashMap(2);
    private final Map<String, ArrayList<EasyTransitionOptions.ViewAttrs>> u = new HashMap();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final bd f9634a = new bd();
    }

    public void b(String str, ArrayList<Photo> arrayList) {
        if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.chat.base.c.b.b(arrayList)) {
            com.xunmeng.pinduoduo.aop_defensor.l.J(this.q, str, arrayList);
        }
    }

    public ArrayList<Photo> c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return (ArrayList) com.xunmeng.pinduoduo.aop_defensor.l.g(this.q, str);
        }
        return null;
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.q.remove(str);
        }
    }

    public void e(String str, com.xunmeng.pinduoduo.chat.biz.multiMedia.c.g gVar) {
        if (!TextUtils.isEmpty(str) && gVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.r, str, gVar);
        }
    }

    public com.xunmeng.pinduoduo.chat.biz.multiMedia.c.g f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (com.xunmeng.pinduoduo.chat.biz.multiMedia.c.g) com.xunmeng.pinduoduo.aop_defensor.l.h(this.r, str);
    }

    public void g(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.r.remove(str);
        }
    }

    public void h(String str, Bitmap bitmap) {
        if (!TextUtils.isEmpty(str) && bitmap != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.s, str, bitmap);
        }
    }

    public Bitmap i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Bitmap) com.xunmeng.pinduoduo.aop_defensor.l.h(this.s, str);
    }

    public void j(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.s.remove(str);
        }
    }

    public void k(String str, ArrayList<EasyTransitionOptions.ViewAttrs> arrayList) {
        if (!TextUtils.isEmpty(str) && arrayList != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.u, str, arrayList);
        }
    }

    public ArrayList<EasyTransitionOptions.ViewAttrs> l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ArrayList) com.xunmeng.pinduoduo.aop_defensor.l.h(this.u, str);
    }

    public void m(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.u.remove(str);
        }
    }

    public void n(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.t, str, str2);
        }
    }

    public String o(String str) {
        if (!TextUtils.isEmpty(str)) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.t, str);
        }
        return com.pushsdk.a.d;
    }

    public void p(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.t.remove(str);
        }
    }

    public static bd a() {
        return a.f9634a;
    }
}
