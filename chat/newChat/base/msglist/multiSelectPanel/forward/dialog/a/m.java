package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;

import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.ResourceGif;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.ResourceGifManager;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m implements e {
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public void b(View view, LstMessage lstMessage, l lVar, boolean z) {
        final ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a9d);
        final View findViewById = view.findViewById(R.id.pdd_res_0x7f090e69);
        ResourceGif resourceGif = (ResourceGif) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), ResourceGif.class);
        if (resourceGif == null) {
            return;
        }
        GlideUtils.with(imageView.getContext()).load(ResourceGifManager.a().b(resourceGif.getId()).getImgSafe(resourceGif.getIndex())).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.m.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                return false;
            }
        }).into(imageView);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public int a() {
        return R.layout.pdd_res_0x7f0c0152;
    }
}
