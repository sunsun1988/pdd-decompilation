package com.xunmeng.pinduoduo.goods.service;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.holder.ao;
import com.xunmeng.pinduoduo.goods.share.q;
import com.xunmeng.pinduoduo.goods.share.t;
import com.xunmeng.pinduoduo.util.x;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ShareScreenBitmapImp implements IShareBitmapService {
    @Override // com.xunmeng.pinduoduo.goods.service.IShareBitmapService
    public void shareBitmap(Activity activity, Bitmap bitmap, t tVar, q qVar) {
        if (x.a(activity) && bitmap != null && tVar != null && !TextUtils.isEmpty(tVar.f16187a)) {
            ao aoVar = new ao(activity, qVar);
            aoVar.h = qVar;
            aoVar.l(bitmap, tVar);
        }
    }
}
