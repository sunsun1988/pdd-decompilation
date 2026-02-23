package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.helper;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.GeneralSystemMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.LiaoLiaoGroupEventMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String a(LstMessage lstMessage) {
        GifMessage gifMessage;
        String str = com.pushsdk.a.d;
        if (lstMessage == null) {
            return com.pushsdk.a.d;
        }
        int type = lstMessage.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 5) {
                    if (type != 6 && type != 8 && type != 9 && type != 18 && type != 19 && type != 48 && type != 49 && type != 52) {
                        if (type != 53) {
                            switch (type) {
                                case 14:
                                    return "[视频]";
                                case 15:
                                    break;
                                case 16:
                                    return "[文件]";
                                default:
                                    switch (type) {
                                        case 31:
                                            String content = lstMessage.getContent();
                                            if (TextUtils.isEmpty(content)) {
                                                return "[系统提示]";
                                            }
                                            return content;
                                        case 35:
                                        case 38:
                                        case TDnsSourceType.kDSourceGwOffline /* 64 */:
                                        case 66:
                                        case 68:
                                        case 69:
                                        case 73:
                                        case 75:
                                        case 96:
                                            break;
                                        case 63:
                                            String str2 = (String) m.a.a(lstMessage.getInfo()).g(i.f13086a).g(j.f13087a).b();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("[店铺]");
                                            if (!TextUtils.isEmpty(str2)) {
                                                str = " " + str2;
                                            }
                                            sb.append(str);
                                            return sb.toString();
                                        case 65:
                                            return "[语音]";
                                        case 67:
                                            break;
                                        case 71:
                                            return "[表情]";
                                        case 72:
                                            return GeneralSystemMessage.getSummaryMsg(lstMessage);
                                        case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                                            if (com.xunmeng.pinduoduo.chat.base.c.a.i()) {
                                                return (String) m.b.a(lstMessage).g(d.f13081a).g(e.f13082a).c(com.pushsdk.a.d);
                                            }
                                            return lstMessage.getPlaceHolder();
                                        case 1004:
                                            return LiaoLiaoGroupEventMessage.getSummaryMsg(lstMessage);
                                        default:
                                            switch (type) {
                                                case 42:
                                                    return "[物流]" + ((String) m.b.a(lstMessage).g(k.f13088a).g(l.f13089a).g(m.f13090a).c(com.pushsdk.a.d));
                                                case 43:
                                                case 44:
                                                    break;
                                                default:
                                                    switch (type) {
                                                        case 56:
                                                            break;
                                                        case 57:
                                                            return ((IChatGlobalService) Router.build("route_app_chat_liaoliao_global_service").getModuleService(IChatGlobalService.class)).parseSummary(lstMessage);
                                                        case 58:
                                                            return "[聊天记录]";
                                                        case 59:
                                                            return "[名片]";
                                                        case 60:
                                                            return (String) m.b.a(lstMessage).g(h.f13085a).c("[店铺]");
                                                        default:
                                                            return lstMessage.getPlaceHolder();
                                                    }
                                            }
                                    }
                            }
                        } else {
                            String str3 = (String) m.a.a(lstMessage.getInfo()).g(f.f13083a).g(g.f13084a).c(com.pushsdk.a.d);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("[商品]");
                            if (!TextUtils.isEmpty(str3)) {
                                str = " " + str3;
                            }
                            sb2.append(str);
                            return sb2.toString();
                        }
                    }
                }
                if (lstMessage.getInfo() != null && (gifMessage = (GifMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), GifMessage.class)) != null) {
                    return gifMessage.getConversationDescription();
                }
                return ImString.get(R.string.im_gif_conversation_description);
            }
            return "[图片]";
        }
        return (String) m.b.a(lstMessage).g(b.f13079a).g(c.f13080a).c(com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String f(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_trim_msg_58700", true)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.l(str);
        }
        return str;
    }
}
