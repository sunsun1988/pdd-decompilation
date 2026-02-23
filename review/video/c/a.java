package com.xunmeng.pinduoduo.review.video.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.api_review.entity.c;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f19901a;
    public String b;
    public int c;
    public int d;

    public a e(a aVar) {
        this.f19901a = aVar.f19901a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!TextUtils.equals(this.f19901a, aVar.f19901a)) {
            return false;
        }
        return TextUtils.equals(this.b, aVar.b);
    }

    public a h(c cVar) {
        this.f19901a = cVar.f6465a;
        this.b = cVar.c;
        this.c = 0;
        this.d = 0;
        return this;
    }

    public int hashCode() {
        int i;
        String str = this.f19901a;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        String str2 = this.b;
        int i3 = i * 31;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public a f(Comment.VideoEntity videoEntity) {
        this.f19901a = videoEntity.getUrl();
        this.b = videoEntity.getCoverImageUrl();
        this.c = videoEntity.getWidth();
        this.d = videoEntity.getHeight();
        return this;
    }

    public a g(PhotoBrowserItemEntity photoBrowserItemEntity) {
        this.f19901a = photoBrowserItemEntity.getVideoUrl();
        this.b = photoBrowserItemEntity.getImgUrl();
        PhotoBrowserItemConfig itemConfig = photoBrowserItemEntity.getItemConfig();
        if (itemConfig != null) {
            this.c = itemConfig.getWidth();
            this.d = itemConfig.getHeight();
        } else {
            this.c = 0;
            this.d = 0;
        }
        return this;
    }
}
