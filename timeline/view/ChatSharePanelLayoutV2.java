package com.xunmeng.pinduoduo.timeline.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.EventStat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.share.t;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.share.service.ISocialTimelineService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ChatSharePanelLayoutV2 extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24948a;
    private com.xunmeng.pinduoduo.timeline.share.d.a q;
    private List<ConversationEntity> r;
    private TextView s;
    private TextView t;
    private ImageView u;
    private View v;
    private final int w;
    private boolean x;
    private List<User> y;

    private void A(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f24948a, false, 17896).f1422a) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091b4e);
        this.s = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_moment_chat_share_panel_title_v5));
        this.t = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f2);
        this.u = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ad0);
        this.v = view.findViewById(R.id.pdd_res_0x7f090ad1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void f(User user) {
        int i;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{user}, this, f24948a, false, 17899).f1422a) {
            return;
        }
        if (user == null) {
            i = 2502174;
        } else {
            i = 2502173;
        }
        this.q.j(EventStat.Op.CLICK, i);
        if (user != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(user);
            ((ISocialTimelineService) Router.build("ITimelineService").getModuleService(ISocialTimelineService.class)).showChatShareDialog(getContext(), arrayList, this.q.b(), new com.xunmeng.pinduoduo.social.common.interfaces.c(this) { // from class: com.xunmeng.pinduoduo.timeline.view.f
                private final ChatSharePanelLayoutV2 c;

                @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
                public void a(Object obj) {
                    this.c.m((JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
                public void b() {
                    com.xunmeng.pinduoduo.social.common.interfaces.d.a(this);
                }
            });
        } else {
            JSONObject jSONObject = (JSONObject) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getShareModel().c()).h(g.f25023a).j(null);
            z = (jSONObject == null || !jSONObject.optBoolean("availability")) ? false : false;
            Activity d = com.xunmeng.pinduoduo.util.x.d(getContext());
            if (d instanceof FragmentActivity) {
                Selection.Builder.get().setBizType(Selection.BizType.CHAT_SHARE_TIMELINE, getShareModel().b()).setConfirmMode(Selection.ConfirmMode.CONSUME_BY_SELF).setChatType(Selection.ChatShowType.SINGLE).setSelectMode(Selection.SelectMode.MULTI_ONLY).setCanSelectNone(false).setTitleTag(z).setTitleTagPrefix(ImString.getString((int) R.string.app_timeline_middle_module_guide_title_v9)).setTagHintUrl(ImString.get(R.string.app_timeline_comment_goods_sub_title_hint_url_default)).scene("SHARE_PANEL").build().d((FragmentActivity) d, new Selection.a() { // from class: com.xunmeng.pinduoduo.timeline.view.ChatSharePanelLayoutV2.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f24949a;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
                    public void e(Bundle bundle) {
                        if (!com.android.efix.d.c(new Object[]{bundle}, this, f24949a, false, 17904).f1422a && bundle != null) {
                            ChatSharePanelLayoutV2.this.q.k(bundle.getInt(BotMessageConstants.SHARE_RESULT, 0));
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
                    public void f() {
                        if (com.android.efix.d.c(new Object[0], this, f24949a, false, 17907).f1422a) {
                            return;
                        }
                        ChatSharePanelLayoutV2.this.q.k(2);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
                    public void g(boolean z2) {
                        if (com.android.efix.d.c(new Object[]{new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f24949a, false, 17913).f1422a) {
                            return;
                        }
                        com.xunmeng.pinduoduo.timeline.extension.selection.c.b(this, z2);
                    }
                });
            }
        }
        com.xunmeng.pinduoduo.timeline.share.n.a().b(this.q.e(), com.xunmeng.pinduoduo.social.common.util.bn.a(getContext()), "panel");
        getShareModel().i();
    }

    private void C() {
        if (!com.android.efix.d.c(new Object[0], this, f24948a, false, 17901).f1422a && this.q.d() != null) {
            com.xunmeng.pinduoduo.timeline.share.service.a.b(this.q.d().optString("goodsID"), com.xunmeng.pinduoduo.timeline.share.e.a.d(this.q.e()), new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.view.ChatSharePanelLayoutV2.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f24950a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    if (!com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f24950a, false, 17906).f1422a && !com.xunmeng.pinduoduo.util.a.c(ChatSharePanelLayoutV2.this.getContext())) {
                        try {
                            ChatSharePanelLayoutV2.this.q.d().put("extra_info", jSONObject);
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                        ChatSharePanelLayoutV2.this.D(jSONObject);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(JSONObject jSONObject) {
        String str;
        boolean z = true;
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, f24948a, false, 17902).f1422a && jSONObject != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("red_envelope_info");
            z = (optJSONObject == null || !optJSONObject.optBoolean("availability")) ? false : false;
            if (optJSONObject != null) {
                str = optJSONObject.optString(PayChannel.IconContentVO.TYPE_TEXT);
            } else {
                str = com.pushsdk.a.d;
            }
            if (z && !TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.u, 0);
                this.t.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.t, str);
                com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).diskCacheStrategy(DiskCacheStrategy.SOURCE).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load("https://promotion.pddpic.com/promo/pxqgmv/share_panel/dfc40e7d-05c9-405f-aacb-c1fdc533f45d.png").into(this.u);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.v, 0);
                final String str2 = ImString.get(R.string.app_timeline_comment_goods_sub_title_hint_url_default);
                this.v.setOnClickListener(new View.OnClickListener(this, str2) { // from class: com.xunmeng.pinduoduo.timeline.view.k

                    /* renamed from: a  reason: collision with root package name */
                    private final ChatSharePanelLayoutV2 f25024a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25024a.k(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25024a = this;
                        this.b = str2;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(List<User> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f24948a, false, 17905).f1422a || this.x) {
            return;
        }
        this.y.clear();
        this.y.addAll(list);
        PLog.logI("Pdd.ChatSharePanelLayoutV2", "updateShareFriendsList, size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
    }

    private void F(List<ConversationEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f24948a, false, 17908).f1422a) {
            return;
        }
        CollectionUtils.removeDuplicate(list, this.r);
        this.r.addAll(list);
        com.xunmeng.pinduoduo.timeline.momentchat.c.c.d(this.r);
        com.xunmeng.pinduoduo.timeline.momentchat.c.c.e(this.r);
        PLog.logI("Pdd.ChatSharePanelLayoutV2", "conversation list updated, size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.r), "0");
    }

    private void G() {
        com.xunmeng.pinduoduo.share.z zVar;
        if (com.android.efix.d.c(new Object[0], this, f24948a, false, 17911).f1422a) {
            return;
        }
        List i = com.xunmeng.pinduoduo.social.common.util.a.i(a.b.h(com.xunmeng.pinduoduo.social.common.util.a.i(this.r, 20)).m(o.f25028a).m(p.f25029a).j(), 20);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(i) < this.w && (this.q.e() == 5 || this.q.e() == 6)) {
            com.xunmeng.pinduoduo.timeline.b.ap.aW();
            if (!this.y.isEmpty()) {
                CollectionUtils.removeDuplicate(i, this.y);
                i.addAll(this.y);
                i = com.xunmeng.pinduoduo.social.common.util.a.i(i, this.w);
            }
        }
        List<com.xunmeng.pinduoduo.share.t> j = a.b.h(i).m(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.view.q

            /* renamed from: a  reason: collision with root package name */
            private final ChatSharePanelLayoutV2 f25030a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f25030a.e((User) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25030a = this;
            }
        }).j();
        if (j.isEmpty()) {
            zVar = new com.xunmeng.pinduoduo.share.z(ImString.getString((int) R.string.app_timeline_moment_chat_share_more_text_v1));
            zVar.c = ImString.getString((int) R.string.app_timeline_moment_chat_share_more_icon_v1);
            zVar.d = new t.a(this) { // from class: com.xunmeng.pinduoduo.timeline.view.r
                private final ChatSharePanelLayoutV2 b;

                @Override // com.xunmeng.pinduoduo.share.t.a
                public void a() {
                    this.b.d();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        } else {
            zVar = new com.xunmeng.pinduoduo.share.z(ImString.getString((int) R.string.app_timeline_moment_chat_share_more_text));
            zVar.c = ImString.getString((int) R.string.app_timeline_moment_chat_share_more_icon);
            zVar.d = new t.a(this) { // from class: com.xunmeng.pinduoduo.timeline.view.h
                private final ChatSharePanelLayoutV2 b;

                @Override // com.xunmeng.pinduoduo.share.t.a
                public void a() {
                    this.b.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }
        j.add(zVar);
        this.q.j(EventStat.Op.IMPR, 2502173);
        this.q.h(this, j);
        PLog.logI("Pdd.ChatSharePanelLayoutV2", "combineUserList size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(i), "0");
    }

    private void z(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f24948a, false, 17895).f1422a) {
            return;
        }
        A(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c06a5, this));
        EventTrackSafetyUtils.with(context).pageElSn(2502169).impr().track();
    }

    public void b() {
        if (com.android.efix.d.c(new Object[0], this, f24948a, false, 17903).f1422a) {
            return;
        }
        this.r.clear();
        com.xunmeng.pinduoduo.social.common.p.v.j(Arrays.asList(new com.xunmeng.pinduoduo.social.common.p.v(new com.xunmeng.pinduoduo.social.common.p.u(this) { // from class: com.xunmeng.pinduoduo.timeline.view.l

            /* renamed from: a  reason: collision with root package name */
            private final ChatSharePanelLayoutV2 f25025a;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
                this.f25025a.i(cVar, cVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25025a = this;
            }
        }), new com.xunmeng.pinduoduo.social.common.p.v(new com.xunmeng.pinduoduo.social.common.p.u(this) { // from class: com.xunmeng.pinduoduo.timeline.view.m

            /* renamed from: a  reason: collision with root package name */
            private final ChatSharePanelLayoutV2 f25026a;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
                this.f25026a.h(cVar, cVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25026a = this;
            }
        }))).f(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.view.n

            /* renamed from: a  reason: collision with root package name */
            private final ChatSharePanelLayoutV2 f25027a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f25027a.g(obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25027a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        f(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d() {
        f(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        if (com.android.efix.d.c(new Object[0], this, f24948a, false, 17897).f1422a) {
            return;
        }
        super.onAttachedToWindow();
        this.x = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (com.android.efix.d.c(new Object[0], this, f24948a, false, 17898).f1422a) {
            return;
        }
        super.onDetachedFromWindow();
        this.x = true;
    }

    public void setShareModel(com.xunmeng.pinduoduo.timeline.share.d.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f24948a, false, 17900).f1422a) {
            return;
        }
        this.q = aVar;
        if (com.xunmeng.pinduoduo.timeline.share.e.a.c(aVar.e())) {
            C();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.share.t e(final User user) {
        com.xunmeng.pinduoduo.share.z zVar = new com.xunmeng.pinduoduo.share.z(user.getDisplayName());
        zVar.b = user.getAvatar();
        zVar.d = new t.a(this, user) { // from class: com.xunmeng.pinduoduo.timeline.view.i
            private final ChatSharePanelLayoutV2 b;
            private final User c;

            @Override // com.xunmeng.pinduoduo.share.t.a
            public void a() {
                this.b.f(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = user;
            }
        };
        return zVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(final com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
        if (this.q.e() != 5 && this.q.e() != 6) {
            cVar.apply(null);
        } else if (!com.xunmeng.pinduoduo.timeline.b.ap.aV()) {
            cVar.apply(null);
        } else {
            com.xunmeng.pinduoduo.timeline.momentchat.c.c.i(new com.xunmeng.pinduoduo.social.common.interfaces.c<List<User>>() { // from class: com.xunmeng.pinduoduo.timeline.view.ChatSharePanelLayoutV2.3
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
                public void b() {
                    if (com.android.efix.d.c(new Object[0], this, c, false, 17912).f1422a) {
                        return;
                    }
                    cVar.apply(null);
                }

                @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
                /* renamed from: f */
                public void a(List<User> list) {
                    if (com.android.efix.d.c(new Object[]{list}, this, c, false, 17910).f1422a) {
                        return;
                    }
                    ChatSharePanelLayoutV2.this.E(list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(final com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
        com.xunmeng.pinduoduo.timeline.momentchat.c.c.b(0, new com.xunmeng.pinduoduo.social.common.interfaces.c(this, cVar) { // from class: com.xunmeng.pinduoduo.timeline.view.j
            private final ChatSharePanelLayoutV2 c;
            private final com.xunmeng.pinduoduo.arch.foundation.a.c d;

            @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
            public void a(Object obj) {
                this.c.j(this.d, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = this;
                this.d = cVar;
            }

            @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
            public void b() {
                com.xunmeng.pinduoduo.social.common.interfaces.d.a(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(JSONObject jSONObject) {
        this.q.k(jSONObject.optInt(BotMessageConstants.SHARE_RESULT));
    }

    public ChatSharePanelLayoutV2(Context context) {
        super(context);
        this.r = new ArrayList();
        this.w = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.video_scene_chat_share_panel_friends_count", "4"), 4);
        this.y = new ArrayList();
        z(context);
    }

    public ChatSharePanelLayoutV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new ArrayList();
        this.w = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.video_scene_chat_share_panel_friends_count", "4"), 4);
        this.y = new ArrayList();
        z(context);
    }

    public ChatSharePanelLayoutV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = new ArrayList();
        this.w = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.video_scene_chat_share_panel_friends_count", "4"), 4);
        this.y = new ArrayList();
        z(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object g(Object obj) {
        G();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, List list) {
        F(list);
        cVar.apply(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        RouterService.getInstance().go(getContext(), str, null);
    }

    public com.xunmeng.pinduoduo.timeline.share.d.a getShareModel() {
        return this.q;
    }
}
