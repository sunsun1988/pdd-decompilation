package com.xunmeng.pinduoduo.chat.biz.multiMedia;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface bb extends com.aimi.android.common.mvp.a {
    void a(List<Photo> list);

    void b(LstMessage lstMessage);
}
