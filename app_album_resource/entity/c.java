package com.xunmeng.pinduoduo.app_album_resource.entity;

import android.net.Uri;
import com.xunmeng.pinduoduo.entity.BaseMedia;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends BaseMedia {

    /* renamed from: a  reason: collision with root package name */
    public String f6927a;
    public Uri b;

    @Override // com.xunmeng.pinduoduo.entity.BaseMedia
    public String getUriPath() {
        if (this.b != null && !Uri.EMPTY.equals(this.b)) {
            return this.b.toString();
        }
        return this.path;
    }

    public c(String str, String str2, long j) {
        this.path = str;
        this.f6927a = str2;
        this.time = j;
    }
}
