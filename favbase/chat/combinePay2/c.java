package com.xunmeng.pinduoduo.favbase.chat.combinePay2;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.service.mallchat.IMallChatExternalService;
import com.xunmeng.pinduoduo.chat.api.service.mallchat.MallSendMessageBean;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.router.Router;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Dialog f15012a;
    public final PDDFragment b;
    public final b c;
    private TextView j;
    private TextView k;
    private TextView l;
    private RoundedImageView m;
    private ChatGoodsModelV2 n;
    private EditText o;
    private final Context p;
    private final ChatGoodsModelV2 q;
    private String r;

    public void g(int i, String str, String str2, int i2, String str3) {
        String obj;
        EditText editText = this.o;
        if (editText == null) {
            obj = com.pushsdk.a.d;
        } else {
            obj = editText.getText().toString();
        }
        String str4 = obj;
        Message0 message0 = new Message0();
        try {
            ((IMallChatExternalService) Router.build("route_app_chat_mall_service").getModuleService(IMallChatExternalService.class)).sendMessage(new MallSendMessageBean.CombinePayGoodsCardBean(f.e(this.n), str4, str, i, str2, i2, str3, 2));
            message0.name = "message_chat_payment_send_goods_card_notify";
        } catch (Exception e) {
            PLog.logE("PaymentInquiryCardDialog", Log.getStackTraceString(e), "0");
        }
        MessageCenter.getInstance().send(message0);
        t(1);
        w();
    }

    private void s(ChatGoodsModelV2 chatGoodsModelV2) {
        long j;
        if (!TextUtils.isEmpty(chatGoodsModelV2.promo_price_str)) {
            l.O(this.k, chatGoodsModelV2.promo_price_str);
            return;
        }
        if (com.xunmeng.pinduoduo.favbase.chat.combinePay2.a.a.b(chatGoodsModelV2.selected_sku_list)) {
            j = chatGoodsModelV2.price;
        } else {
            j = chatGoodsModelV2.current_goods_price;
        }
        l.O(this.k, l.l(SourceReFormat.normalReFormatPrice(j, false)));
    }

    private void t(int i) {
        int i2;
        String str;
        EditText editText = this.o;
        if (editText != null && !TextUtils.isEmpty(editText.getText().toString())) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.p).pageElSn(1226191);
        ChatGoodsModelV2 chatGoodsModelV2 = this.q;
        if (chatGoodsModelV2 == null) {
            str = com.pushsdk.a.d;
        } else {
            str = chatGoodsModelV2.goods_id;
        }
        pageElSn.append("goods_id", str).append(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, i).append(LiveChatRichSpan.CONTENT_TYPE_CONTENT, i2).append("mall_id", this.r).click().track();
    }

    private void u(final String str) {
        ((IMallChatExternalService) Router.build("route_app_chat_mall_service").getModuleService(IMallChatExternalService.class)).getGoodsServices(null, str, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.favbase.chat.combinePay2.c.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (c.this.b != null && c.this.b.isAdded()) {
                    if (jSONObject != null) {
                        c.this.c.b(Collections.singletonList(str));
                        c.this.g(jSONObject.optInt("show_sku"), jSONObject.optString("card_tag"), jSONObject.optString("tag_hint"), jSONObject.optInt("tag_hint_type"), jSONObject.optString("service_tags"));
                    } else if (c.this.f15012a != null) {
                        ActivityToastUtil.showActivityToast(c.this.f15012a.getOwnerActivity(), ImString.getString((int) R.string.app_goods_favorite_chat_message_send_error));
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (c.this.b != null && c.this.b.isAdded() && c.this.f15012a != null) {
                    ActivityToastUtil.showActivityToast(c.this.f15012a.getOwnerActivity(), ImString.getString((int) R.string.app_goods_favorite_chat_message_send_error));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                if (c.this.b != null && c.this.b.isAdded() && c.this.f15012a != null) {
                    ActivityToastUtil.showActivityToast(c.this.f15012a.getOwnerActivity(), ImString.getString((int) R.string.app_goods_favorite_chat_message_send_error));
                }
            }
        });
    }

    private boolean v(List<?> list) {
        if (list != null && l.u(list) > 0) {
            return false;
        }
        return true;
    }

    private void w() {
        try {
            Dialog dialog = this.f15012a;
            if (dialog != null && dialog.isShowing()) {
                this.f15012a.dismiss();
            }
        } catch (Exception e) {
            PLog.logE("PaymentInquiryCardDialogV2", Log.getStackTraceString(e), "0");
        }
    }

    public void d(String str) {
        String str2;
        this.r = str;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.p).pageElSn(1226191);
        ChatGoodsModelV2 chatGoodsModelV2 = this.q;
        if (chatGoodsModelV2 == null) {
            str2 = com.pushsdk.a.d;
        } else {
            str2 = chatGoodsModelV2.goods_id;
        }
        pageElSn.append("goods_id", str2).append("mall_id", str).impr().track();
        Dialog dialog = this.f15012a;
        if (dialog != null) {
            dialog.show();
        }
    }

    public c e() {
        View inflate = LayoutInflater.from(this.p).inflate(R.layout.pdd_res_0x7f0c00f9, (ViewGroup) null);
        inflate.findViewById(R.id.pdd_res_0x7f0915cc).setOnClickListener(this);
        inflate.findViewById(R.id.pdd_res_0x7f0903d2).setOnClickListener(this);
        this.j = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919bc);
        this.k = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a6f);
        this.l = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091bf8);
        this.m = (RoundedImageView) inflate.findViewById(R.id.pdd_res_0x7f09094f);
        EditText editText = (EditText) inflate.findViewById(R.id.pdd_res_0x7f090624);
        this.o = editText;
        editText.setOnClickListener(this);
        com.xunmeng.pinduoduo.favbase.chat.combinePay2.a.b.a(this.o, -1, -1, ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(1.0f), -3355444, -3355444);
        a aVar = new a(this.p, R.style.pdd_res_0x7f110230);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.favbase.chat.combinePay2.CustomDialog");
        this.f15012a = aVar;
        aVar.setContentView(inflate);
        this.f15012a.setCanceledOnTouchOutside(false);
        this.f15012a.setCancelable(false);
        Window window = this.f15012a.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new BitmapDrawable());
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.setGravity(17);
            attributes.dimAmount = 0.7f;
            attributes.width = ScreenUtil.dip2px(290.0f);
            attributes.height = -2;
            window.setSoftInputMode(32);
            window.setAttributes(attributes);
            window.addFlags(2);
        }
        ChatGoodsModelV2 chatGoodsModelV2 = this.q;
        if (chatGoodsModelV2 == null) {
            return this;
        }
        if (!TextUtils.isEmpty(chatGoodsModelV2.promo_price_str)) {
            l.O(this.l, ImString.getString((int) R.string.coupon_yuan_rmb));
        } else {
            l.O(this.l, ImString.getString((int) R.string.rmb));
        }
        ChatGoodsModelV2 chatGoodsModelV22 = this.q;
        this.n = chatGoodsModelV22;
        l.O(this.j, chatGoodsModelV22.goods_name);
        s(this.q);
        f(this.q);
        return this;
    }

    public void f(ChatGoodsModelV2 chatGoodsModelV2) {
        String str;
        if (chatGoodsModelV2.single_sku) {
            str = chatGoodsModelV2.hd_url;
            if (TextUtils.isEmpty(str)) {
                str = chatGoodsModelV2.thumb_url;
            }
        } else {
            if (!com.xunmeng.pinduoduo.favbase.chat.combinePay2.a.a.b(chatGoodsModelV2.selected_sku_list)) {
                str = ((ChatGoodsModelV2.SkuInfo) l.y(chatGoodsModelV2.selected_sku_list, 0)).thumb_url;
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str)) {
                str = chatGoodsModelV2.hd_url;
                if (TextUtils.isEmpty(str)) {
                    str = chatGoodsModelV2.thumb_url;
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.Builder with = GlideUtils.with(this.m.getContext());
            with.hd(true).isWebp(true).crossFade(true).load(str).transform(new com.xunmeng.android_ui.transforms.d(this.m.getContext(), ScreenUtil.dip2px(2.0f), -328966));
            with.build().into(this.m);
            return;
        }
        this.m.setImageDrawable(null);
    }

    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence, T] */
    public void h(Boolean bool, IMallChatExternalService iMallChatExternalService) {
        ?? r3;
        if (Boolean.TRUE.equals(bool)) {
            ChatGoodsModelV2 chatGoodsModelV2 = this.n;
            if (chatGoodsModelV2 != null) {
                this.c.b(Collections.singletonList(chatGoodsModelV2.goods_id));
            }
        } else {
            i(ImString.getString((int) R.string.app_goods_favorite_chat_message_send_error));
        }
        if (p.g(bool) && this.b != null) {
            EditText editText = this.o;
            if (editText == null) {
                r3 = com.pushsdk.a.d;
            } else {
                r3 = editText.getText().toString();
            }
            if (!TextUtils.isEmpty(r3)) {
                MallSendMessageBean.ExternalSendMessageModel externalSendMessageModel = new MallSendMessageBean.ExternalSendMessageModel();
                externalSendMessageModel.msgType = 0;
                externalSendMessageModel.toMallId = this.r;
                externalSendMessageModel.info = r3;
                iMallChatExternalService.sendMessage(externalSendMessageModel);
            }
            FragmentActivity activity = this.b.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public c(Context context, PDDFragment pDDFragment, ChatGoodsModelV2 chatGoodsModelV2, b bVar) {
        this.p = context;
        this.q = chatGoodsModelV2;
        this.b = pDDFragment;
        this.c = bVar;
    }

    public void i(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_mall_chat_template_err_msg_62300", true)) {
            ToastUtil.showCustomToast(str);
        } else {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_goods_favorite_chat_message_send_error));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        EditText editText;
        ChatGoodsModelV2 chatGoodsModelV2;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0903d2) {
            w();
            t(0);
        } else if (id == R.id.pdd_res_0x7f0915cc) {
            if (!aa.a()) {
                if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_combine_send_sku_card_5810", true) && (chatGoodsModelV2 = this.n) != null && !v(chatGoodsModelV2.selected_sku_list) && !v(((ChatGoodsModelV2.SkuInfo) l.y(this.n.selected_sku_list, 0)).spec) && !TextUtils.isEmpty(((ChatGoodsModelV2.SkuInfo) l.y(this.n.selected_sku_list, 0)).thumb_url)) {
                    ChatGoodsModelV2.SkuInfo skuInfo = (ChatGoodsModelV2.SkuInfo) l.y(this.n.selected_sku_list, 0);
                    final IMallChatExternalService iMallChatExternalService = (IMallChatExternalService) Router.build("route_app_chat_mall_service").getModuleService(IMallChatExternalService.class);
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_mall_chat_template_62300", true)) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("goods_id", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(this.n.goods_id)));
                        jsonObject.addProperty("sku_id", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(skuInfo.sku_id)));
                        jsonObject.addProperty("oc_store_id", com.pushsdk.a.d);
                        iMallChatExternalService.sendTemplateMessage(MallSendMessageBean.a.f8972a, this.r, jsonObject, new g<Boolean>() { // from class: com.xunmeng.pinduoduo.favbase.chat.combinePay2.c.2
                            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                            public void b(String str, Object obj) {
                                c.this.i(str);
                            }

                            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                            /* renamed from: e */
                            public void a(Boolean bool) {
                                c.this.h(bool, iMallChatExternalService);
                            }
                        });
                        return;
                    }
                    iMallChatExternalService.sendSkuCard(this.r, this.n.goods_id, skuInfo.sku_id, com.pushsdk.a.d, new com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean>() { // from class: com.xunmeng.pinduoduo.favbase.chat.combinePay2.c.3
                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        /* renamed from: c */
                        public void accept(Boolean bool) {
                            c.this.h(bool, iMallChatExternalService);
                        }
                    });
                    return;
                }
                ChatGoodsModelV2 chatGoodsModelV22 = this.n;
                if (chatGoodsModelV22 != null && chatGoodsModelV22.goods_id != null) {
                    u(this.n.goods_id);
                }
            }
        } else if (id == R.id.pdd_res_0x7f090624 && (editText = this.o) != null) {
            editText.setCursorVisible(true);
            this.o.setFocusableInTouchMode(true);
        }
    }
}
