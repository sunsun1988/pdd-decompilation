package com.xunmeng.pinduoduo.deprecated.chat.model;

import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import java.io.Serializable;
import java.util.Comparator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SortPhotoByTimeDesc implements Serializable, Comparator<Photo> {
    @Override // java.util.Comparator
    public int compare(Photo photo, Photo photo2) {
        Long valueOf = Long.valueOf(b.b(photo.getMsgId()));
        Long valueOf2 = Long.valueOf(b.b(photo2.getMsgId()));
        if (valueOf.compareTo(valueOf2) > 0) {
            return -1;
        }
        if (valueOf.compareTo(valueOf2) < 0) {
            return 1;
        }
        return 0;
    }
}
