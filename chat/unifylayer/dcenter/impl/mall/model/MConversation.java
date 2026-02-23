package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichText;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MConversation extends Conversation {
    private String content;
    private User from;
    private JsonObject info;
    private int is_rich_text;
    public String minSupportReadMarkMsgId;
    public int paymentSelectCount;
    private RichText rich_text;
    private String status;
    public String tempAvatar;
    public String tempName;
    private User to;
    private int type;
    private String msg_id = com.pushsdk.a.d;
    private int sub_type = -1;
    private boolean isOfficial = false;

    public static String getMallId(User user, User user2, boolean z, String str) {
        String str2;
        String str3;
        String str4;
        if (user != null) {
            str2 = user.getRole();
        } else {
            str2 = com.pushsdk.a.d;
        }
        if (user != null) {
            str3 = user.getUid();
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (user2 != null) {
            str4 = user2.getUid();
        } else {
            str4 = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            if (str3 == null || l.R(str3, str)) {
                str3 = str4;
            }
        } else if (l.R(User.ROLE_USER, str2)) {
            if (user2 != null) {
                str3 = user2.getMall_id();
            }
            str3 = com.pushsdk.a.d;
        } else {
            if (user != null) {
                str3 = user.getMall_id();
            }
            str3 = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str3) && z) {
            str3 = getOfficialMallId();
        }
        return str3 != null ? str3 : com.pushsdk.a.d;
    }

    public static MConversation newOfficial() {
        MConversation mConversation = new MConversation();
        mConversation.content = com.pushsdk.a.d;
        mConversation.type = 0;
        mConversation.setLogo(com.pushsdk.a.d);
        mConversation.setNickName(ImString.get(R.string.mall_official_name));
        mConversation.isOfficial = true;
        mConversation.status = "read";
        mConversation.setDisplayTime(0L);
        return mConversation;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getLogo() {
        if (!TextUtils.isEmpty(this.tempAvatar)) {
            return this.tempAvatar;
        }
        return super.getLogo();
    }

    public String getMallId(String str) {
        return getMallId(this.from, this.to, this.isOfficial, str);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getNickName() {
        if (!TextUtils.isEmpty(this.tempName)) {
            return this.tempName;
        }
        return super.getNickName();
    }

    public static void chatWithMall(Context context, MConversation mConversation) {
        com.xunmeng.pinduoduo.router.e.a(context, getChatWithMall(mConversation), null);
    }

    public static ForwardProps getChatWithMall(MConversation mConversation) {
        String mallId = mConversation.getMallId(com.aimi.android.common.auth.b.g());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", "list");
            jSONObject.put("mall_avatar", mConversation.getLogo());
            jSONObject.put("mall_id", mallId);
            jSONObject.put("mall_name", mConversation.getNickName());
            if (com.xunmeng.pinduoduo.chat.base.c.a.n()) {
                Object b = m.b.a(mConversation).g(a.f13150a).g(b.f13151a).b();
                if (b instanceof Long) {
                    jSONObject.put("goods_id", ((Long) b).longValue());
                }
            }
            return RouterService.getInstance().getForwardProps(PageUrlJoint.chat("chat", mallId), new JSONObject().put("chat", jSONObject));
        } catch (Exception e) {
            PLog.e("MallConversation", e);
            return null;
        }
    }

    public static String getOfficialMallId() {
        if (NewAppConfig.c()) {
            return "1";
        }
        return "606";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getIdentifier() {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public boolean showMention() {
        return com.xunmeng.pinduoduo.chat.base.c.a.f();
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setFrom(User user) {
        this.from = user;
    }

    public void setInfo(JsonObject jsonObject) {
        this.info = jsonObject;
    }

    public void setIs_rich_text(int i) {
        this.is_rich_text = i;
    }

    public void setMinSupportReadMarkMsgId(String str) {
        this.minSupportReadMarkMsgId = str;
    }

    public void setMsg_id(String str) {
        this.msg_id = str;
    }

    public void setOfficial(boolean z) {
        this.isOfficial = z;
    }

    public void setPaymentSelectCount(int i) {
        this.paymentSelectCount = i;
    }

    public void setRich_text(RichText richText) {
        this.rich_text = richText;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setSub_type(int i) {
        this.sub_type = i;
    }

    public void setTempAvatar(String str) {
        this.tempAvatar = str;
    }

    public void setTempName(String str) {
        this.tempName = str;
    }

    public void setTo(User user) {
        this.to = user;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getContent() {
        return this.content;
    }

    public User getFrom() {
        return this.from;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public int getImagePlaceHolder() {
        return R.drawable.pdd_res_0x7f0704a5;
    }

    public JsonObject getInfo() {
        return this.info;
    }

    public int getIs_rich_text() {
        return this.is_rich_text;
    }

    public String getMinSupportReadMarkMsgId() {
        return this.minSupportReadMarkMsgId;
    }

    public String getMsg_id() {
        return this.msg_id;
    }

    public int getPaymentSelectCount() {
        return this.paymentSelectCount;
    }

    public RichText getRich_text() {
        return this.rich_text;
    }

    public String getStatus() {
        return this.status;
    }

    public int getSub_type() {
        return this.sub_type;
    }

    public String getTempAvatar() {
        return this.tempAvatar;
    }

    public String getTempName() {
        return this.tempName;
    }

    public User getTo() {
        return this.to;
    }

    public int getType() {
        return this.type;
    }

    public boolean isOfficial() {
        return this.isOfficial;
    }
}
