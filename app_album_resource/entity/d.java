package com.xunmeng.pinduoduo.app_album_resource.entity;

import android.net.Uri;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.util.ad;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends BaseMedia<d> {

    /* renamed from: a  reason: collision with root package name */
    public String f6928a;
    public String b;
    public Uri c;

    public long f() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(this.f6928a);
    }

    public String g() {
        try {
            return ad.a(com.xunmeng.pinduoduo.basekit.commonutil.b.b(this.f6928a));
        } catch (NumberFormatException unused) {
            return "0:00";
        }
    }

    @Override // com.xunmeng.pinduoduo.entity.BaseMedia
    public String getUriPath() {
        if (this.c != null && !Uri.EMPTY.equals(this.c)) {
            return this.c.toString();
        }
        return this.path;
    }

    public d d(String str) {
        this.b = str;
        return this;
    }

    public d e(String str) {
        this.f6928a = str;
        return this;
    }
}
