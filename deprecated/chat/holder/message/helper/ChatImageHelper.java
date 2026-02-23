package com.xunmeng.pinduoduo.deprecated.chat.holder.message.helper;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LogisticsMessage;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatImageHelper {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ImageUrlResId {
        public int resId;
        public String url;
    }

    public static ImageUrlResId a(LstMessage lstMessage, ChatEntity chatEntity) {
        ImageUrlResId imageUrlResId = new ImageUrlResId();
        if (!l.R(MConversation.getOfficialMallId(), lstMessage.getFrom().getUid()) && !(lstMessage instanceof LogisticsMessage)) {
            if (!TextUtils.isEmpty(chatEntity.getMall_avatar())) {
                imageUrlResId.url = chatEntity.getMall_avatar();
            } else {
                imageUrlResId.resId = R.drawable.pdd_res_0x7f0704a5;
            }
        } else if (lstMessage.getIdentity() == 2) {
            if (!TextUtils.isEmpty(lstMessage.getAvatar())) {
                imageUrlResId.url = lstMessage.getAvatar();
            } else {
                imageUrlResId.resId = R.drawable.pdd_res_0x7f07056b;
            }
        } else {
            imageUrlResId.resId = R.drawable.pdd_res_0x7f07057c;
        }
        return imageUrlResId;
    }
}
