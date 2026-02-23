package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.utils.u;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.ChatGoodsInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatOrderInfo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatTransformLogisticsDetailInfo;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatTransformLogisticsDetailInfo b(JsonObject jsonObject) {
        return (ChatTransformLogisticsDetailInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, ChatTransformLogisticsDetailInfo.class);
    }

    public void a(String str, View view, LstMessage lstMessage, String str2) {
        LstMessage lstMessage2;
        if (lstMessage == null || (lstMessage2 = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getQuoteMsg(), LstMessage.class)) == null) {
            return;
        }
        Message m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).m(lstMessage2.getMsg_id(), null);
        if (m == null) {
            ToastUtil.showActivityToast((Activity) view.getContext(), "暂时无法查看，未能找到引用的历史消息");
        } else if (m.getLstMessage().getType() == 31) {
            ToastUtil.showActivityToast((Activity) view.getContext(), "该消息已被撤回");
        } else {
            int d = com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.d(m.getLstMessage());
            if (d != 0) {
                if (d != 1) {
                    if (d != 5) {
                        if (d != 14) {
                            if (d != 16) {
                                if (d != 42) {
                                    if (d != 58) {
                                        if (d != 61) {
                                            if (d != 64) {
                                                if (d != 67) {
                                                    if (d != 10005) {
                                                        if (d != 10006) {
                                                            return;
                                                        }
                                                    } else {
                                                        c(view, lstMessage2);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    FrameLayout frameLayout = new FrameLayout(view.getContext());
                                                    ((ViewGroup) view.getParent()).addView(frameLayout, -2, -2);
                                                    com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a aVar = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a(1);
                                                    aVar.c = frameLayout;
                                                    aVar.k(frameLayout);
                                                    aVar.o(lstMessage2);
                                                    frameLayout.setVisibility(8);
                                                    aVar.q();
                                                    return;
                                                } catch (Exception e) {
                                                    PLog.e("ReplyClickExecutor", "lego reply click error ", e);
                                                    return;
                                                }
                                            }
                                        }
                                        e(view, lstMessage2, str2);
                                        return;
                                    } else if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_merge_forward_reply_click_5790", true)) {
                                        d(view, lstMessage2, str2);
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                f(view, lstMessage2);
                                return;
                            }
                            a.d(view.getContext(), m);
                            return;
                        }
                    }
                    if (!com.xunmeng.pinduoduo.chat.biz.emotion.c.c.c(str)) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "identifier", str);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "selfUserId", com.aimi.android.common.auth.b.g());
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "messageId", String.valueOf(m.getId()));
                    RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(view.getContext(), "pdd_chat_gif_detail.html").s(new JSONObject(hashMap)));
                    return;
                }
                Photo h = com.xunmeng.pinduoduo.deprecated.chat.b.b.h(lstMessage2);
                ArrayList<Photo> arrayList = new ArrayList<>();
                if (h != null) {
                    arrayList.add(h);
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(lstMessage2.getMsg_id());
                com.xunmeng.pinduoduo.chat.foundation.utils.o.a((Activity) view.getContext(), lstMessage2.getMallId()).p(EasyTransitionOptions.a(view)).l(arrayList2).e(0).o(arrayList).i(true).q(true).g(str).r();
            } else if (m.getLstMessage().getSub_type() == -1) {
                u.a(view.getContext(), m, false, false);
            }
        }
    }

    private void c(View view, LstMessage lstMessage) {
        ChatGoodsInfo chatGoodsInfo = (ChatGoodsInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), ChatGoodsInfo.class);
        if (chatGoodsInfo == null) {
            return;
        }
        String linkUrl = chatGoodsInfo.getLinkUrl();
        String goodsID = chatGoodsInfo.getGoodsID();
        if (!TextUtils.isEmpty(linkUrl)) {
            RouterService.getInstance().go(view.getContext(), linkUrl, new HashMap());
        } else {
            com.xunmeng.pinduoduo.router.e.l(view.getContext(), goodsID);
        }
    }

    private void d(View view, LstMessage lstMessage, String str) {
        if (RouterService.getInstance().url2ForwardProps("pdd_chat_forward_message_detail.html") == null) {
            return;
        }
        Message m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).m(lstMessage.getMsg_id(), com.pushsdk.a.d);
        if (m == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("self_id", com.aimi.android.common.auth.b.g());
            jsonObject.addProperty("identifier", str);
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
            PLog.logE("ReplyClickExecutor", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        t.a(90465, 97, 1);
        RouterService.getInstance().builder(view.getContext(), "message_box_menu_alert.html").s(jSONObject).r();
    }

    private void e(View view, LstMessage lstMessage, String str) {
        ChatOrderInfo chatOrderInfo = (ChatOrderInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), ChatOrderInfo.class);
        if (chatOrderInfo == null) {
            return;
        }
        ForwardProps forwardProps = new ForwardProps(PageUrlJoint.orderDetail(chatOrderInfo.getOrderSequenceNo(), 0));
        forwardProps.setType("web");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order_sn", chatOrderInfo.getOrderSequenceNo());
            jSONObject.put("type", 0);
            forwardProps.setProps(jSONObject.toString());
            com.xunmeng.pinduoduo.router.e.a(view.getContext(), forwardProps, null);
        } catch (JSONException e) {
            PLog.logE("ReplyClickExecutor", e.getMessage(), "0");
        }
    }

    private void f(View view, LstMessage lstMessage) {
        ChatTransformLogisticsDetailInfo chatTransformLogisticsDetailInfo = (ChatTransformLogisticsDetailInfo) m.b.a(lstMessage).g(p.f10049a).g(q.f10050a).b();
        if (chatTransformLogisticsDetailInfo != null) {
            com.xunmeng.pinduoduo.router.e.a(view.getContext(), com.xunmeng.pinduoduo.router.e.C("goods_express.html?tracking_number=" + chatTransformLogisticsDetailInfo.getTrackingNum() + "&shipping_id=" + chatTransformLogisticsDetailInfo.getShippingId() + "&order_sn=" + chatTransformLogisticsDetailInfo.getOrderSn() + "&goods_id=" + chatTransformLogisticsDetailInfo.getGoodsId() + "&thumb_url=" + chatTransformLogisticsDetailInfo.getGoodsThumbUrl() + "&hide_address=1"), null);
        }
    }
}
