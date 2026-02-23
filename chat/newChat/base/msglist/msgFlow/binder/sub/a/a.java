package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.a;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.liveSource.bean.CooperationSourceCardBean;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.bd;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.utils.ac;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MomentsChatVideoInfoEntity;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MultiMediaStatusEntity;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.CustomGifBinder;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.ChatGoodsInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private void d(View view, Message message, MessageFlowProps messageFlowProps) {
        if (!com.xunmeng.pinduoduo.chat.biz.emotion.c.c.c(messageFlowProps.identifier)) {
            return;
        }
        new CustomGifBinder.CustomGifViewHolder(messageFlowProps, LayoutInflater.from(view.getContext()).inflate(R.layout.pdd_res_0x7f0c00e4, (ViewGroup) null, false), 0).bindDataInit(message, new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.v());
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "identifier", messageFlowProps.identifier);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "selfUserId", messageFlowProps.pageProps.selfUserId);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "messageId", message.getId().toString());
        RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(view.getContext(), "pdd_chat_gif_detail.html").s(new JSONObject(hashMap)));
    }

    private void g(View view, Message message, MessageFlowProps messageFlowProps) {
        try {
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            ((ViewGroup) view.getParent()).addView(frameLayout, -2, -2);
            com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a aVar = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a(1);
            aVar.c = frameLayout;
            aVar.k(frameLayout);
            aVar.h = messageFlowProps.pageProps.selfUserId;
            aVar.o(message.getLstMessage());
            frameLayout.setVisibility(8);
            aVar.q();
            aVar.r();
        } catch (Exception e) {
            PLog.e("ReplyClickExecutor", "lego reply click error ", e);
        }
    }

    public void a(View view, Message message, MessageFlowProps messageFlowProps) {
        LstMessage lstMessage;
        if (view == null || message == null || message.getLstMessage() == null || messageFlowProps == null || (lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getQuoteMsg(), LstMessage.class)) == null) {
            return;
        }
        Message m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.b(messageFlowProps.identifier).m(lstMessage.getMsg_id(), null);
        if (m == null) {
            ToastUtil.showActivityToast(messageFlowProps.pageProps.fragment.getActivity(), "暂时无法查看，未能找到引用的历史消息");
        } else if (m.getType() == 31) {
            ToastUtil.showActivityToast(messageFlowProps.pageProps.fragment.getActivity(), "该消息已被撤回");
        } else if (m.getLstMessage() == null) {
        } else {
            messageFlowProps.singleEventDispatch.dispatchSingleEvent(Event.obtain("hide_keyboard_only_event", null));
            int type = m.getType();
            if (type != 0) {
                if (type != 1) {
                    if (type != 5) {
                        if (type != 14) {
                            if (type != 53) {
                                if (type != 67) {
                                    if (type != 73 && type != 75) {
                                        if (type != 57) {
                                            if (type != 58) {
                                                if (type != 63) {
                                                    if (type == 64) {
                                                        g(view, m, messageFlowProps);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                f(view, m, messageFlowProps);
                                                return;
                                            } else if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_liaoliao_merge_forward_reply_click_5790", true)) {
                                                j(view, lstMessage, messageFlowProps);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        i(view, m, messageFlowProps);
                                        return;
                                    }
                                }
                            } else {
                                h(view, m, messageFlowProps);
                                return;
                            }
                        }
                    }
                    d(view, m, messageFlowProps);
                    return;
                }
                e(view, m, messageFlowProps);
                return;
            }
            c(view, m, messageFlowProps);
        }
    }

    private void c(View view, Message message, MessageFlowProps messageFlowProps) {
        com.xunmeng.pinduoduo.chat.foundation.utils.u.a(view.getContext(), message, false, com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(messageFlowProps).g(b.f12479a).g(c.f12480a).g(d.f12481a).g(e.f12482a).c(false)));
    }

    private void e(View view, Message message, MessageFlowProps messageFlowProps) {
        boolean z;
        boolean z2;
        LstMessage lstMessage = message.getLstMessage();
        Photo e = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.image.c.e(message);
        ArrayList<Photo> arrayList = new ArrayList<>();
        if (e != null) {
            e.setCouldSave(true);
            arrayList.add(e);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(lstMessage.getMsg_id());
        bd.a().e(messageFlowProps.pageProps.uid, new com.xunmeng.pinduoduo.chat.biz.multiMedia.c.a(messageFlowProps.pageProps.selfUserId, messageFlowProps.pageProps.uid, messageFlowProps.pageProps.identifier, null));
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_support_big_photo_forward_5190", true) && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(messageFlowProps.getPageProps()).g(f.f12483a).g(g.f12484a).g(h.f12485a).c(false))) {
            z = true;
        } else {
            z = false;
        }
        int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(messageFlowProps.identifier);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_timeline_chat_support_image_search_5430", true) && (g == 1 || g == 6)) {
            z2 = true;
        } else {
            z2 = false;
        }
        com.xunmeng.pinduoduo.chat.foundation.utils.o.a(messageFlowProps.pageProps.fragment.getActivity(), messageFlowProps.pageProps.uid).p(EasyTransitionOptions.a(view)).l(arrayList2).e(0).o(arrayList).i(true).j(z).m(z2).q(true).g(messageFlowProps.identifier).r();
    }

    private void f(View view, Message message, MessageFlowProps messageFlowProps) {
        CooperationSourceCardBean cooperationSourceCardBean = (CooperationSourceCardBean) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), CooperationSourceCardBean.class);
        NewEventTrackerUtils.with(view.getContext()).pageElSn(3569122).append("type", cooperationSourceCardBean.type).click().track();
        RouterService.getInstance().go(view.getContext(), cooperationSourceCardBean.link_url, null);
    }

    private void h(View view, Message message, MessageFlowProps messageFlowProps) {
        ChatGoodsInfo chatGoodsInfo;
        LstMessage lstMessage = message.getLstMessage();
        if (lstMessage == null || (chatGoodsInfo = (ChatGoodsInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), ChatGoodsInfo.class)) == null) {
            return;
        }
        String linkUrl = chatGoodsInfo.getLinkUrl();
        String goodsID = chatGoodsInfo.getGoodsID();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("goods_id", goodsID);
        jsonObject.addProperty("msg_id", message.getMsgId());
        jsonObject.addProperty("sender_id", message.getFrom());
        messageFlowProps.singleEventDispatch.dispatchSingleEvent(Event.obtain("msg_flow_goods_card_click", jsonObject));
        Map<String, String> track = NewEventTrackerUtils.with(view.getContext()).pageElSn(1594415).append("goods_id", goodsID).append("sender_id", message.getFrom()).append("msg_id", message.getMsgId()).click().track();
        if (!TextUtils.isEmpty(linkUrl)) {
            RouterService.getInstance().go(view.getContext(), linkUrl, track);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731e\u0005\u0007%s", "0", goodsID);
        com.xunmeng.pinduoduo.router.e.m(view.getContext(), goodsID, track);
    }

    private void i(View view, Message message, MessageFlowProps messageFlowProps) {
        long j;
        MomentsChatVideoInfoEntity a2 = ac.a(message);
        MultiMediaStatusEntity p = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().p(message, a2);
        if (p.getMultiMediaStatus() == 102) {
            p.setMultiMediaStatus(2);
        }
        long durationMs = a2.getDurationMs();
        if (durationMs <= 0) {
            j = a2.getDuration() * 1000;
        } else {
            j = durationMs;
        }
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.c.a.a(view, message, messageFlowProps, p, j);
    }

    private void j(View view, LstMessage lstMessage, MessageFlowProps messageFlowProps) {
        if (RouterService.getInstance().url2ForwardProps("pdd_chat_forward_message_detail.html") == null) {
            return;
        }
        Message m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(messageFlowProps.identifier).m(lstMessage.getMsg_id(), com.pushsdk.a.d);
        if (m == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("self_id", messageFlowProps.pageProps.selfUserId);
            jsonObject.addProperty("identifier", messageFlowProps.identifier);
            jsonObject.addProperty("message", m.getId());
            jsonObject.addProperty("msg_id", m.getMsgId());
            jsonObject.addProperty("chat_type_id", Integer.valueOf(m.getLstMessage().getChat_type_id()));
            jsonObject.addProperty("level", (Number) 1);
            jsonObject.addProperty("original_msg_id", m.getMsgId());
            jSONObject.put("lego_template_name", "chat-merge-forward-detail-page");
            jSONObject.put("close_when_error", false);
            jSONObject.put("lego_data", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            jSONObject.put("activity_style_", 0);
        } catch (Exception e) {
            PLog.logE("ReplyClickExecutor", Log.getStackTraceString(e), "0");
        }
        com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 97, 1);
        RouterService.getInstance().builder(view.getContext(), "message_box_menu_alert.html").s(jSONObject).r();
    }
}
