package com.xunmeng.pinduoduo.review.d;

import com.xunmeng.pinduoduo.api_review.entity.Comment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.review.entity.h f19768a;
    public Comment.PicturesEntity b;
    public Comment.VideoEntity c;
    public String d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        com.xunmeng.pinduoduo.review.entity.h hVar = this.f19768a;
        if (hVar == null ? kVar.f19768a != null : !hVar.equals(kVar.f19768a)) {
            return false;
        }
        Comment.PicturesEntity picturesEntity = this.b;
        if (picturesEntity == null ? kVar.b != null : !picturesEntity.equals(kVar.b)) {
            return false;
        }
        Comment.VideoEntity videoEntity = this.c;
        Comment.VideoEntity videoEntity2 = kVar.c;
        if (videoEntity != null) {
            return videoEntity.equals(videoEntity2);
        }
        return videoEntity2 == null;
    }

    public k e(Comment.PicturesEntity picturesEntity) {
        String str;
        this.b = picturesEntity;
        if (picturesEntity != null) {
            str = picturesEntity.url;
        } else {
            str = com.pushsdk.a.d;
        }
        this.d = str;
        return this;
    }

    public k f(Comment.VideoEntity videoEntity) {
        String str;
        this.c = videoEntity;
        if (videoEntity != null) {
            str = videoEntity.getCoverImageUrl();
        } else {
            str = com.pushsdk.a.d;
        }
        this.d = str;
        return this;
    }

    public int hashCode() {
        int i;
        int i2;
        com.xunmeng.pinduoduo.review.entity.h hVar = this.f19768a;
        int i3 = 0;
        if (hVar != null) {
            i = hVar.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        Comment.PicturesEntity picturesEntity = this.b;
        if (picturesEntity != null) {
            i2 = picturesEntity.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        Comment.VideoEntity videoEntity = this.c;
        if (videoEntity != null) {
            i3 = videoEntity.hashCode();
        }
        return i5 + i3;
    }

    public k(com.xunmeng.pinduoduo.review.entity.h hVar) {
        this.f19768a = hVar;
    }
}
