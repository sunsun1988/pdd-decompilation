package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.RoundedGifImageView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.service.live.MallLiveInfo;
import com.xunmeng.pinduoduo.chat.service.live.MallLiveTagConfig;
import com.xunmeng.pinduoduo.chat.service.live.MallLogoInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DarenConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MaicaiConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends RecyclerView.ViewHolder implements PDDRecyclerView.IRecycleHolder {
    private com.xunmeng.pinduoduo.basekit.date.a A;
    private int B;
    private TextView C;
    private TextView D;
    private View E;
    private View F;
    private ViewStub G;
    private View H;
    private ViewStub I;
    private ImageView J;
    private View K;
    private final int L;

    /* renamed from: a  reason: collision with root package name */
    public View f10209a;
    public View b;
    private ImageView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private TextView s;
    private ImageView t;
    private TextView u;
    private TextView v;
    private ImageView w;
    private LinearLayout x;
    private ImageView y;
    private ImageView z;

    private void O(String str, MConversation mConversation) {
        ImageView imageView = this.J;
        if (imageView != null && this.K != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.K, 8);
            if (com.xunmeng.pinduoduo.chat.base.c.a.n() && this.L != c.g) {
                MallLiveInfo.MallConvBizInfo j = com.xunmeng.pinduoduo.chat.service.live.f.b().j(str);
                String str2 = (String) m.b.a(j).g(m.f10217a).b();
                if (!TextUtils.isEmpty(str2)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(mConversation.getTempExt(), "conv_goods_id", Long.valueOf(j.goodsId));
                    GlideUtils.with(this.itemView.getContext()).load(str2).into(this.J);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.J, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.K, 0);
                }
            }
        }
    }

    private String P(final Conversation conversation) {
        if (conversation instanceof MomentsConversation) {
            if (AbTest.isTrue("app_chat_moments_conversation_friend_tag_6640", true)) {
                List k = m.b.i((List) m.b.a(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(conversation.getIdentifier()).f()).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.n

                    /* renamed from: a  reason: collision with root package name */
                    private final Conversation f10218a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa userService;
                        userService = ((ISDKOpenPoint) obj).getUserService(this.f10218a.getIdentifier());
                        return userService;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10218a = conversation;
                    }
                }).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.o

                    /* renamed from: a  reason: collision with root package name */
                    private final Conversation f10219a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        List a2;
                        a2 = ((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa) obj).a(Collections.singletonList(this.f10219a.getUid()));
                        return a2;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10219a = conversation;
                    }
                }).b()).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.p

                    /* renamed from: a  reason: collision with root package name */
                    private final Conversation f10220a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        boolean equals;
                        equals = TextUtils.equals(((UserInfo) obj).getUid(), this.f10220a.getUid());
                        return equals;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10220a = conversation;
                    }
                }).k();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) <= 0 || !((UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(k, 0)).isFriend()) {
                    return com.pushsdk.a.d;
                }
            }
            return "好友";
        } else if (conversation instanceof DarenConversation) {
            return ((DarenConversation) conversation).getConversationTAG();
        } else {
            if (conversation instanceof MaicaiConversation) {
                return "多多买菜";
            }
            return com.pushsdk.a.d;
        }
    }

    private void Q(int i, boolean z) {
        if (z) {
            if (i == 0) {
                this.C.setVisibility(0);
                this.C.setTextColor(com.xunmeng.pinduoduo.basekit.util.g.a(11711154));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, ImString.getString((int) R.string.app_chat_send_msg_icon_status_sending));
            } else if (i == 2) {
                this.C.setTextColor(com.xunmeng.pinduoduo.basekit.util.g.a(14691876));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, ImString.getString((int) R.string.app_chat_send_msg_icon_status_faid));
                this.C.setVisibility(0);
            } else {
                this.C.setVisibility(8);
            }
        }
    }

    private void U() {
        String charSequence = this.q.getText().toString();
        if (!TextUtils.isEmpty(charSequence)) {
            try {
                if (charSequence.contains("[语音]")) {
                    int lastIndexOf = charSequence.lastIndexOf("[语音]");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) charSequence);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.q.getContext(), R.color.pdd_res_0x7f060351)), lastIndexOf, lastIndexOf + 4, 33);
                    this.q.setText(spannableStringBuilder);
                }
            } catch (Exception e) {
                PLog.e("ConversationShareViewHolder", "updateVoiceMsgUnMarkRead set content span error: ", e);
            }
        }
    }

    private void X(long j) {
        if (j <= 0) {
            this.s.setVisibility(8);
            return;
        }
        this.s.setVisibility(0);
        if (j < 100) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, String.valueOf(j));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, "99+");
        }
    }

    private void aa(String str, int i) {
        Context context = this.itemView.getContext();
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            GlideUtils.with(context).load(str).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).asBitmap().reportEmptyUrlStack(false).placeHolder(i).error(i).into(this.o);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        ImageView imageView = this.o;
        if (imageView != null) {
            GlideUtils.clear(imageView);
            this.o.setImageDrawable(null);
        }
    }

    public e(View view, int i) {
        super(view);
        this.A = new com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a.b();
        this.L = i;
        c(view);
    }

    private void M(PushConversation pushConversation) {
        if (TextUtils.equals(pushConversation.getMentionId(), pushConversation.getNotificationId()) && !TextUtils.isEmpty(pushConversation.getMentionText())) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) pushConversation.getMentionText());
                spannableStringBuilder.append((CharSequence) this.q.getText().toString());
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.q.getContext(), R.color.pdd_res_0x7f060351)), 0, pushConversation.getMentionText().length(), 33);
                this.q.setText(spannableStringBuilder);
            } catch (Exception e) {
                PLog.e("ConversationShareViewHolder", "updatePushConvMention set content span error: ", e);
            }
        }
    }

    private void N(String str, boolean z) {
        int i;
        int dip2px;
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.m()) {
            List<MallLogoInfo> i2 = com.xunmeng.pinduoduo.chat.service.live.f.b().i(str);
            if (!com.xunmeng.pinduoduo.chat.base.c.b.b(i2)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vg\u0005\u0007%s", "0", i2);
                this.v.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.w, 8);
                this.x.setVisibility(0);
                this.x.removeAllViews();
                for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(i2); i3++) {
                    MallLogoInfo mallLogoInfo = (MallLogoInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(i2, i3);
                    if (mallLogoInfo.getHeight() > 0 && mallLogoInfo.getWidth() > 0) {
                        i = (mallLogoInfo.getWidth() * 16) / mallLogoInfo.getHeight();
                    } else {
                        i = 58;
                    }
                    RoundedGifImageView roundedGifImageView = new RoundedGifImageView(this.x.getContext());
                    roundedGifImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    roundedGifImageView.setRiv(ScreenUtil.dip2px(2.0f));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(i), ScreenUtil.dip2px(16));
                    if (i3 == 0) {
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(4.0f);
                    }
                    layoutParams.setMargins(dip2px, 0, 0, 0);
                    this.x.addView(roundedGifImageView, layoutParams);
                    GlideUtils.with(this.x.getContext()).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.d.f()).load(mallLogoInfo.getUrl()).into(roundedGifImageView);
                }
                return;
            }
        }
        if (com.xunmeng.pinduoduo.chat.service.live.f.b().h(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072VC\u0005\u0007%s", "0", str);
            this.v.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.w, 0);
            this.x.setVisibility(8);
            MallLiveTagConfig r = com.xunmeng.pinduoduo.chat.service.live.f.b().r();
            if (r != null) {
                this.w.getLayoutParams().width = ScreenUtil.dip2px(r.getTagWidth());
                GlideUtils.with(this.itemView.getContext()).load(r.getLiveTagUrl()).build().into(this.w);
                return;
            }
            return;
        }
        this.x.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.w, 8);
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.v, "官方");
            this.v.setVisibility(0);
            return;
        }
        this.v.setVisibility(8);
    }

    private void R(Conversation conversation) {
        String str;
        boolean z;
        String str2;
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "conversation_last_received_voice_msg_local_id");
        boolean z2 = h instanceof String;
        String str3 = com.pushsdk.a.d;
        if (z2) {
            str = (String) h;
        } else {
            str = com.pushsdk.a.d;
        }
        Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "conversation_is_last_voice_msg_unread");
        if (h2 instanceof Boolean) {
            z = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h2);
        } else {
            z = false;
        }
        Object h3 = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "conversation_mention_text_msgid");
        if (h3 instanceof String) {
            str2 = (String) h3;
        } else {
            str2 = com.pushsdk.a.d;
        }
        if (z && !TextUtils.isEmpty(str) && TextUtils.equals(str, String.valueOf(conversation.getLastLocalId()))) {
            U();
            if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_show_mention_and_voice_5810", true)) {
                return;
            }
        }
        boolean showMention = conversation.showMention();
        Object h4 = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "conversation_mention_text");
        if (h4 instanceof String) {
            str3 = (String) h4;
        }
        if (showMention && !TextUtils.isEmpty(str3) && com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(str2, conversation.getLastReadMsgId())) {
            this.D.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.D, str3);
            return;
        }
        this.D.setVisibility(8);
    }

    private void S(Conversation conversation) {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.c()) {
            String str = (String) m.b.a(conversation).g(q.f10221a).g(h.f10212a).g(i.f10213a).c(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                if (this.H == null) {
                    this.H = this.I.inflate();
                }
                GlideUtils.with(this.itemView.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).asBitmap().reportEmptyUrlStack(false).placeHolder(conversation.getImagePlaceHolder()).error(conversation.getImagePlaceHolder()).into((ImageView) this.H.findViewById(R.id.pdd_res_0x7f090a0c));
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.H, 0);
                return;
            }
        }
        View view = this.H;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    private void T(Conversation conversation) {
        CharSequence text;
        if (!com.xunmeng.pinduoduo.chat.foundation.utils.z.b()) {
            return;
        }
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "conversation_ext_conversation_notify");
        if (h instanceof LstMessage.ConversationNotify) {
            LstMessage.ConversationNotify conversationNotify = (LstMessage.ConversationNotify) h;
            PLog.logI("ConversationShareViewHolder", "update_conversation_notify. conversationNotify: " + conversationNotify, "0");
            if (conversationNotify.expire_time > System.currentTimeMillis() / 1000) {
                if (this.F == null) {
                    this.F = this.G.inflate();
                }
                TextView textView = (TextView) this.F.findViewById(R.id.pdd_res_0x7f0919e6);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.F, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.F.findViewById(R.id.pdd_res_0x7f0919e7), conversationNotify.highlight_text);
                if (conversationNotify.common_text != null) {
                    text = conversationNotify.common_text;
                } else {
                    text = this.q.getText();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, text);
                return;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 0);
        View view = this.F;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    private boolean V(Conversation conversation) {
        return TextUtils.equals("1", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "group_message_frequence_control")));
    }

    private void W(Conversation conversation) {
        if (V(conversation)) {
            this.s.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.z, 8);
            if (conversation.getAllUnreadCount() > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.y, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.y, 8);
            }
        } else if (conversation.getRemindType() == 0) {
            this.s.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.y, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.z, 8);
            X(conversation.getAllUnreadCount());
        } else {
            this.s.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.z, 0);
            if (conversation.getAllUnreadCount() > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.y, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.y, 8);
            }
        }
    }

    private void Y(String str) {
        if (com.xunmeng.pinduoduo.chat.base.c.a.n() && this.L != c.g && !TextUtils.isEmpty(str)) {
            str = "·" + str;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, str);
    }

    private void Z() {
        int i;
        if (com.xunmeng.pinduoduo.chat.base.c.a.n() && this.L != c.g) {
            if (this.C.getVisibility() != 0 && this.D.getVisibility() != 0) {
                i = 0;
            } else {
                i = 2;
            }
            com.xunmeng.pinduoduo.chat.foundation.utils.b.a(this.q, ScreenUtil.dip2px(i), 0, 0, 0);
            int displayWidthV2 = (ScreenUtil.getDisplayWidthV2(this.q.getContext()) - ScreenUtil.dip2px(86.0f)) - ((int) this.r.getPaint().measureText(this.r.getText().toString()));
            if (this.C.getVisibility() == 0) {
                displayWidthV2 -= ScreenUtil.dip2px(13.0f);
            }
            if (this.D.getVisibility() == 0) {
                displayWidthV2 = (displayWidthV2 - ScreenUtil.dip2px(2.0f)) - ((int) this.D.getPaint().measureText(this.D.getText().toString()));
            }
            this.q.setMaxWidth(displayWidthV2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String n(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_trim_msg_58700", true)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.l(str);
        }
        return str;
    }

    public void c(View view) {
        Resources resources = view.getResources();
        this.o = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a0b);
        this.p = (TextView) view.findViewById(R.id.tv_title);
        this.q = (TextView) view.findViewById(R.id.tv_content);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f091be2);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f091738);
        this.t = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c4a);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091902);
        this.w = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b09);
        this.x = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f82);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091903);
        this.y = (ImageView) view.findViewById(R.id.pdd_res_0x7f0919d0);
        this.z = (ImageView) view.findViewById(R.id.pdd_res_0x7f0919cf);
        this.f10209a = view.findViewById(R.id.pdd_res_0x7f0913f7);
        this.B = resources.getColor(R.color.pdd_res_0x7f0602d9);
        this.b = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb1);
        this.D = (TextView) view.findViewById(R.id.pdd_res_0x7f0917e6);
        this.E = view.findViewById(R.id.pdd_res_0x7f090474);
        this.G = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e9f);
        this.I = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e74);
        this.J = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a43);
        this.K = view.findViewById(R.id.pdd_res_0x7f090a44);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation r11) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.e.d(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation):void");
    }

    public void e(Conversation conversation) {
        int i;
        int i2;
        aa(conversation.getLogo(), R.drawable.pdd_res_0x7f0704a5);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, conversation.getNickName());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, conversation.getSummary());
        long displayTime = conversation.getDisplayTime();
        String str = com.pushsdk.a.d;
        if (displayTime == 0) {
            Y(com.pushsdk.a.d);
        } else {
            Y(DateUtil.getDescriptionTimeFromTimestamp(DateUtil.getMills(conversation.getDisplayTime()), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()), this.A));
        }
        String summary = conversation.getSummary();
        String draft = conversation.getDraft();
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "last_reply_msg");
        if (TextUtils.isEmpty(draft) && (!(h instanceof String) || TextUtils.isEmpty((String) h))) {
            i = 0;
            i2 = 0;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(ImString.get(R.string.app_im_conversation_draft));
            if (draft != null) {
                str = draft;
            }
            sb.append(str);
            summary = sb.toString();
            i = -2085340;
            i2 = 4;
        }
        if ((conversation.getRemindType() == Conversation.RemindTypeConstant.type_shield || V(conversation)) && conversation.getAllUnreadCount() > 0) {
            summary = "[" + conversation.getAllUnreadCount() + "条] " + summary;
        }
        g.a a2 = com.xunmeng.pinduoduo.rich.g.a(summary);
        if (i2 > 0) {
            a2.f(0, i2, i);
        }
        a2.a(new com.xunmeng.pinduoduo.rich.d().q(16));
        N(conversation.getUid(), false);
        T(conversation);
        W(conversation);
        Q(conversation.getLastMessageStatus(), true);
        R(conversation);
        this.f10209a.setTag(R.id.pdd_res_0x7f09161e, conversation);
        String P = P(conversation);
        if (!TextUtils.isEmpty(P)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, P);
            this.u.setVisibility(0);
        } else {
            this.u.setVisibility(8);
        }
        Z();
        a2.q(this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String f(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String l(Object obj) {
        return (String) obj;
    }
}
