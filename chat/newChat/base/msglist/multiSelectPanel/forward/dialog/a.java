package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.service.IChatForwardService;
import com.xunmeng.pinduoduo.chat.api.service.mallchat.MallSendMessageBean;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.utils.s;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.TextMessage;
import com.xunmeng.pinduoduo.deprecated.chat.entity.MergeForwardInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.RoundedCornerConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.widget.c {
    private EditText M;
    private View N;
    private TextView O;
    private TextView P;
    private TextView Q;
    private TextView R;
    private TextView S;
    private ImageView T;
    private LstMessage U;
    private List<LstMessage> V;
    private Context W;
    private String X;
    private User Y;
    private List<FriendInfo> Z;

    /* renamed from: a  reason: collision with root package name */
    public final String f12673a;
    private IChatForwardService.a aa;
    private LinearLayout ab;
    private LinearLayout ac;
    private RoundedCornerConstraintLayout ad;
    private String ae;
    private String af;
    private boolean ag;
    private boolean ah;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.b ai;
    private boolean aj;
    public FrameLayout b;
    public ViewTreeObserver.OnGlobalLayoutListener c;
    public ViewTreeObserver d;
    public int e;
    public LoadingViewHolder g;
    public long h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.foundation.utils.s c;

        AnonymousClass3(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar) {
            this.c = sVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(str, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.aa

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass3 f12683a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    this.f12683a.f(this.b, (String) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12683a = this;
                    this.b = sVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(Boolean bool) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(bool, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.z

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass3 f12719a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12719a.g(this.b, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12719a = this;
                    this.b = sVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, String str) {
            sVar.b();
            a.this.j(false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, Boolean bool) {
            sVar.b();
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.a.a().d(a.this.h);
            a.this.j(true);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.foundation.utils.s c;

        AnonymousClass4(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar) {
            this.c = sVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(str, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ac

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass4 f12685a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    this.f12685a.f(this.b, (String) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12685a = this;
                    this.b = sVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(Boolean bool) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(bool, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ab

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass4 f12684a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12684a.g(this.b, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12684a = this;
                    this.b = sVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, String str) {
            sVar.b();
            a.this.j(false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, Boolean bool) {
            sVar.b();
            a.this.j(true);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.foundation.utils.s c;

        AnonymousClass5(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar) {
            this.c = sVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(str, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ae

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass5 f12687a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    this.f12687a.f(this.b, (String) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12687a = this;
                    this.b = sVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(Boolean bool) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(bool, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ad

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass5 f12686a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12686a.g(this.b, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12686a = this;
                    this.b = sVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, String str) {
            sVar.b();
            a.this.j(false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, Boolean bool) {
            sVar.b();
            a.this.j(true);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a$7  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass7 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.foundation.utils.s c;

        AnonymousClass7(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar) {
            this.c = sVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(str, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ag

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass7 f12689a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    this.f12689a.f(this.b, (String) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12689a = this;
                    this.b = sVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(Boolean bool) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(bool, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.af

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass7 f12688a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12688a.g(this.b, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12688a = this;
                    this.b = sVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, String str) {
            sVar.b();
            a.this.j(false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, Boolean bool) {
            sVar.b();
            a.this.j(true);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a$8  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass8 implements com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.foundation.utils.s c;

        AnonymousClass8(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar) {
            this.c = sVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(str, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ai

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass8 f12691a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    this.f12691a.f(this.b, (String) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12691a = this;
                    this.b = sVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(Boolean bool) {
            final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = this.c;
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(bool, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, sVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ah

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass8 f12690a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12690a.g(this.b, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12690a = this;
                    this.b = sVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, String str) {
            sVar.b();
            a.this.j(false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, Boolean bool) {
            sVar.b();
            a.this.j(true);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0552a implements InputFilter {

        /* renamed from: a  reason: collision with root package name */
        private int f12678a = 1000;

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            int length = this.f12678a - (spanned.length() - (i4 - i3));
            int i5 = i2 - i;
            if (length < i5) {
                ToastUtil.showSafeToast(null, ImString.get(R.string.app_chat_forward_max_length_hint));
            }
            if (length <= 0) {
                return com.pushsdk.a.d;
            }
            if (length >= i5) {
                return null;
            }
            return com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, length + i);
        }
    }

    private boolean aD(LstMessage lstMessage) {
        if (lstMessage == null) {
            return false;
        }
        return lstMessage.getType() == 0 || lstMessage.getType() == 1 || lstMessage.getType() == 14 || com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.d(lstMessage) == 10005;
    }

    private void aA(final String str) {
        m.b.i(this.Z).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.m

            /* renamed from: a  reason: collision with root package name */
            private final a f12706a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12706a.m(this.b, (FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12706a = this;
                this.b = str;
            }
        });
    }

    private List<FriendInfo> ak(JSONObject jSONObject) {
        if (!jSONObject.has("to_user_list")) {
            return new ArrayList();
        }
        List<FriendInfo> list = (List) com.xunmeng.pinduoduo.chat.api.foundation.f.b(jSONObject.optString("to_user_list"), new TypeToken<List<FriendInfo>>() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ChatForwardDialog$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    private void am(JSONObject jSONObject) {
        try {
            List<Long> g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(jSONObject.getJSONArray("message_list").toString(), Long.class);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.X).l(g));
            while (V.hasNext()) {
                Message message = (Message) V.next();
                if (g.contains(message.getId())) {
                    LstMessage lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message.getMessageBody(), LstMessage.class);
                    if (TextUtils.isEmpty(lstMessage.getFrom().getUid())) {
                        User user = new User();
                        user.setUid(message.getFrom());
                        lstMessage.setFrom(user);
                    }
                    if (TextUtils.isEmpty(lstMessage.getTo().getUid())) {
                        User user2 = new User();
                        user2.setUid(message.getTo());
                        lstMessage.setTo(user2);
                    }
                    lstMessage.setTs(String.valueOf(message.getTime()));
                    lstMessage.setMsg_id(message.getMsgId());
                    if (2 == aB()) {
                        lstMessage.setChat_type_id(1);
                        if (!aD(lstMessage)) {
                            if (lstMessage.getType() == 5) {
                                lstMessage.setContent(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.helper.a.a(lstMessage));
                            }
                            lstMessage.setType(0);
                            lstMessage.setSub_type(-1);
                            lstMessage.setInfo(new JsonObject());
                        }
                    }
                    this.V.add(lstMessage);
                }
            }
            Collections.sort(this.V);
        } catch (JSONException e) {
            PLog.logE(this.f12673a, Log.getStackTraceString(e), "0");
        }
    }

    private void ap(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, List<LstMessage> list, List<FriendInfo> list2, List<FriendInfo> list3) {
        sVar.a(com.pushsdk.a.d, LoadingType.BLACK, 1000);
        if (list2 != null && !list2.isEmpty()) {
            av(list2, list, new AnonymousClass7(sVar));
        }
        if (list3 != null && !list3.isEmpty()) {
            aq(list3, list, new AnonymousClass8(sVar));
        }
    }

    private void aq(List<FriendInfo> list, List<LstMessage> list2, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        JsonObject jsonObject = new JsonObject();
        final com.google.gson.g gVar2 = new com.google.gson.g();
        m.b.i(list2).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, gVar2) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.x

            /* renamed from: a  reason: collision with root package name */
            private final a f12717a;
            private final com.google.gson.g b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12717a.y(this.b, (LstMessage) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12717a = this;
                this.b = gVar2;
            }
        });
        jsonObject.add("messages", gVar2);
        final com.google.gson.g gVar3 = new com.google.gson.g();
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, gVar3) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.y

            /* renamed from: a  reason: collision with root package name */
            private final a f12718a;
            private final com.google.gson.g b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12718a.x(this.b, (FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12718a = this;
                this.b = gVar3;
            }
        });
        jsonObject.add("convInfos", gVar3);
        ChatForwardSendHelper.a(jsonObject, gVar);
    }

    private String ar() {
        boolean z;
        boolean z2;
        List<FriendInfo> list = this.Z;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            boolean z3 = true;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(this.Z).o(d.f12697a).k()) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(this.Z).o(e.f12698a).k()) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(this.Z).o(f.f12699a).k()) <= 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(this.Z).o(g.f12700a).k()) <= 0) {
                z3 = false;
            }
            if (!z || !z2) {
                if (!z || !z3) {
                    if (z2 && z3) {
                        return "给对方留言";
                    }
                    if (z3) {
                        return "给客服留言";
                    }
                    if (z) {
                        return "给商家留言";
                    }
                } else {
                    return "给对方留言";
                }
            } else {
                return "给对方留言";
            }
        }
        return "给好友留言";
    }

    private void as() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.Z) == 0) {
            return;
        }
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f090c44);
        View findViewById = findViewById(R.id.pdd_res_0x7f090cd7);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f090cc1);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.Z) == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, "发送给:");
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f0919bc);
            this.O = textView2;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Z, 0)).getDisplayName());
            this.P = (TextView) findViewById(R.id.pdd_res_0x7f0918df);
            if (((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Z, 0)).getChatType() == 1 && ((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Z, 0)).getGroupMemberCount() > 0) {
                this.P.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.P, com.xunmeng.pinduoduo.aop_defensor.h.h("(%s)", Integer.valueOf(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Z, 0)).getGroupMemberCount())));
            } else {
                this.P.setVisibility(8);
            }
            this.T = (ImageView) findViewById(R.id.pdd_res_0x7f0909c6);
            GlideUtils.with(this.W).load(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Z, 0)).getAvatar()).build().into(this.T);
            if (((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Z, 0)).getChatType() == 4) {
                TextView textView3 = (TextView) findViewById(R.id.pdd_res_0x7f0919be);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, "官方");
                textView3.setVisibility(0);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, "分别发送给:");
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) findViewById(R.id.pdd_res_0x7f090cc2);
        pDDRecyclerView.setNestedScrollingEnabled(false);
        aj ajVar = new aj(getContext());
        pDDRecyclerView.setLayoutManager(new GridLayoutManager(pDDRecyclerView.getContext(), aj.j));
        pDDRecyclerView.setAdapter(ajVar);
        pDDRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.9
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                if (recyclerView.getChildPosition(view) / aj.j != 0) {
                    rect.top = ScreenUtil.dip2px(8.0f);
                }
            }
        });
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.Z) > aj.j * 2) {
            ajVar.d(this.Z.subList(0, aj.j * 2));
        } else {
            ajVar.d(this.Z);
        }
    }

    private void av(List<FriendInfo> list, List<LstMessage> list2, final com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        final JsonObject jsonObject = new JsonObject();
        final com.google.gson.g gVar2 = new com.google.gson.g();
        m.b.i(list2).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(gVar2) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.i

            /* renamed from: a  reason: collision with root package name */
            private final com.google.gson.g f12702a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12702a.d((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e((LstMessage) obj), JsonObject.class));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12702a = gVar2;
            }
        });
        jsonObject.add("msgList", gVar2);
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, jsonObject, gVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.j

            /* renamed from: a  reason: collision with root package name */
            private final a f12703a;
            private final JsonObject b;
            private final com.xunmeng.pinduoduo.chat.api.foundation.g c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12703a.p(this.b, this.c, (FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12703a = this;
                this.b = jsonObject;
                this.c = gVar;
            }
        });
    }

    private void az(final View view, final View view2) {
        this.c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Window window = a.this.getWindow();
                if (window != null) {
                    PLog.logI(a.this.f12673a, "\u0005\u000731u", "0");
                    Rect rect = new Rect();
                    window.getDecorView().getWindowVisibleDisplayFrame(rect);
                    int height = a.this.getWindow().getDecorView().getHeight() - rect.bottom;
                    PLog.logI(a.this.f12673a, "\u0005\u000731V\u0005\u0007%s", "0", Integer.valueOf(height));
                    if (height > a.this.e) {
                        int[] iArr = new int[2];
                        view2.getLocationInWindow(iArr);
                        int height2 = view2.getHeight() + iArr[1];
                        PLog.logI(a.this.f12673a, "\u0005\u000731W\u0005\u0007%s", "0", Integer.valueOf(height2));
                        if (rect.bottom > height2) {
                            PLog.logI(a.this.f12673a, "\u0005\u000731X\u0005\u0007%s", "0", Integer.valueOf(rect.bottom));
                            if (a.this.c != null && a.this.d.isAlive()) {
                                if (Build.VERSION.SDK_INT >= 16) {
                                    a.this.d.removeOnGlobalLayoutListener(this);
                                } else {
                                    PLog.logI(a.this.f12673a, "\u0005\u000731Y", "0");
                                }
                            }
                            a.this.c = null;
                            return;
                        }
                        int dip2px = (height2 - rect.bottom) + ScreenUtil.dip2px(20.0f);
                        PLog.logI(a.this.f12673a, "\u0005\u000731Z\u0005\u0007%s", "0", Integer.valueOf(dip2px));
                        view.scrollTo(0, dip2px);
                        return;
                    }
                    view.scrollTo(0, 0);
                }
            }
        };
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        this.d = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void s(FriendInfo friendInfo) {
        Message0 message0 = new Message0();
        message0.name = "msg_flow_scroll_to_bottom";
        message0.put("to", friendInfo.getScid());
        MessageCenter.getInstance().send(message0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, List list, View view) {
        ap(sVar, this.V, list, m.b.i(this.Z).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.q

            /* renamed from: a  reason: collision with root package name */
            private final a f12710a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12710a.C((FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12710a = this;
            }
        }).k());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, List list, View view) {
        ap(sVar, Arrays.asList(this.U), list, m.b.i(this.Z).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.r

            /* renamed from: a  reason: collision with root package name */
            private final a f12711a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12711a.E((FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12711a = this;
            }
        }).k());
    }

    @Override // com.xunmeng.pinduoduo.widget.c, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        com.xunmeng.pinduoduo.basekit.util.v.a(this.W, this.M);
        super.dismiss();
    }

    public void j(boolean z) {
        if (this.aj) {
            return;
        }
        this.aj = true;
        if (z) {
            if (!TextUtils.isEmpty(this.M.getText())) {
                aA(this.M.getText().toString());
            }
            at();
        }
        this.aa.a(z);
        dismiss();
    }

    public void l(boolean z) {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.k kVar = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.k();
        int a2 = kVar.a();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.pdd_res_0x7f090e63);
        com.xunmeng.pinduoduo.aop_defensor.l.N(this.W, a2, viewGroup);
        if (!z) {
            ay(null, this.V);
        }
        kVar.b(viewGroup, this.U, new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.l(z, this.V, this.ae), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        m.b.i(this.Z).m(o.f12708a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar, List list, View view) {
        ap(sVar, this.V, m.b.i(this.Z).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.p

            /* renamed from: a  reason: collision with root package name */
            private final a f12709a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12709a.A((FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12709a = this;
            }
        }).k(), list);
    }

    public a(Context context, JSONObject jSONObject, IChatForwardService.a aVar) {
        super(context, R.style.pdd_res_0x7f11022d);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.BaseDialog");
        this.f12673a = a.class.getSimpleName();
        this.V = new ArrayList();
        this.e = ScreenUtil.dip2px(100.0f);
        this.ai = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.b();
        this.g = new LoadingViewHolder();
        this.h = -1L;
        this.aj = false;
        this.W = context;
        setCancelable(false);
        this.X = jSONObject.optString("from_identifier");
        JSONObject optJSONObject = jSONObject.optJSONObject("forward_info");
        if (optJSONObject != null) {
            this.Y = (User) optJSONObject.opt("from_user");
            this.Z = ak(optJSONObject);
        }
        i();
        as();
        if (TextUtils.isEmpty(this.X)) {
            dismiss();
            return;
        }
        this.aa = aVar;
        this.ah = jSONObject.optBoolean("is_multi");
        this.ag = jSONObject.optBoolean("is_one_by_one");
        this.af = jSONObject.optString("self_id");
        if (!this.ah) {
            long optLong = jSONObject.optLong("message");
            if (optLong > 0) {
                Message k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.X).k(optLong, this.af);
                if (k == null) {
                    return;
                }
                this.U = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(k.getMessageBody(), LstMessage.class);
                String al = al(optLong);
                if (this.U.getType() == 0 && !TextUtils.isEmpty(al) && this.U.getContent().contains(al) && !TextUtils.equals(this.U.getContent(), al)) {
                    this.h = optLong;
                    this.U.setContent(al);
                }
                if (jSONObject.optJSONArray("msg_pos") != null) {
                    List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(jSONObject.optJSONArray("msg_pos").toString(), Integer.class);
                    MergeForwardInfo mergeForwardInfo = (MergeForwardInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(this.U.getInfo(), MergeForwardInfo.class);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(g) != 0) {
                        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(g); i++) {
                            LstMessage lstMessage = (LstMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(mergeForwardInfo.getMsg_list(), com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(g, i)));
                            this.U = lstMessage;
                            mergeForwardInfo = (MergeForwardInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), MergeForwardInfo.class);
                        }
                    }
                }
            } else {
                LstMessage lstMessage2 = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jSONObject.optString("lstMessage"), LstMessage.class);
                this.U = lstMessage2;
                if (lstMessage2 == null) {
                    return;
                }
            }
            k(this.U);
            return;
        }
        am(jSONObject);
        l(this.ag);
    }

    private int aB() {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.X);
    }

    private int aC(String str) {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str);
    }

    private String al(long j) {
        Object c = com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.a.a().c(j);
        if (c instanceof String) {
            return (String) c;
        }
        return null;
    }

    private void an() {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        this.aj = false;
        Message0 message0 = new Message0();
        message0.name = "change_multi_select_mode";
        message0.put("state", false);
        MessageCenter.getInstance().send(message0);
        com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = new com.xunmeng.pinduoduo.chat.foundation.utils.s(new s.a() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.2
            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.s.a
            public void hideLoading() {
                a.this.g.hideLoading();
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.s.a
            public void showLoading(String str, LoadingType loadingType) {
                a.this.g.showLoading(a.this.b, com.pushsdk.a.d, LoadingType.BLACK);
            }
        });
        if (!this.ah) {
            sVar.a(com.pushsdk.a.d, LoadingType.BLACK, 1000);
            aq(this.Z, Arrays.asList(this.U), new AnonymousClass3(sVar));
        } else if (this.ag) {
            sVar.a(com.pushsdk.a.d, LoadingType.BLACK, 1000);
            aq(this.Z, this.V, new AnonymousClass4(sVar));
        } else {
            sVar.a(com.pushsdk.a.d, LoadingType.BLACK, 1000);
            av(this.Z, this.V, new AnonymousClass5(sVar));
        }
    }

    private void ao() {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        this.aj = false;
        Message0 message0 = new Message0();
        message0.name = "change_multi_select_mode";
        message0.put("state", false);
        MessageCenter.getInstance().send(message0);
        final com.xunmeng.pinduoduo.chat.foundation.utils.s sVar = new com.xunmeng.pinduoduo.chat.foundation.utils.s(new s.a() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.6
            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.s.a
            public void hideLoading() {
                a.this.g.hideLoading();
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.utils.s.a
            public void showLoading(String str, LoadingType loadingType) {
                a.this.g.showLoading(a.this.b, com.pushsdk.a.d, LoadingType.BLACK);
            }
        });
        final List k = m.b.i(this.Z).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.s

            /* renamed from: a  reason: collision with root package name */
            private final a f12712a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12712a.G((FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12712a = this;
            }
        }).k();
        final List k2 = m.b.i(this.Z).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.t

            /* renamed from: a  reason: collision with root package name */
            private final a f12713a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12713a.F((FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12713a = this;
            }
        }).k();
        if (!this.ah) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                AlertDialogHelper.build(this.W).title(ImString.getString((int) R.string.app_chat_msg_one_by_one_forward_to_platform_tips)).confirm("继续发送").cancel("取消").showCloseBtn(true).onConfirm(new View.OnClickListener(this, sVar, k) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.u

                    /* renamed from: a  reason: collision with root package name */
                    private final a f12714a;
                    private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;
                    private final List c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f12714a.D(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12714a = this;
                        this.b = sVar;
                        this.c = k;
                    }
                }).show();
            } else {
                ap(sVar, Arrays.asList(this.U), null, this.Z);
            }
        } else if (this.ag) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                AlertDialogHelper.build(this.W).title(ImString.getString((int) R.string.app_chat_msg_one_by_one_forward_to_platform_tips)).confirm("继续发送").cancel("取消").showCloseBtn(true).onConfirm(new View.OnClickListener(this, sVar, k) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.v

                    /* renamed from: a  reason: collision with root package name */
                    private final a f12715a;
                    private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;
                    private final List c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f12715a.B(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12715a = this;
                        this.b = sVar;
                        this.c = k;
                    }
                }).show();
            } else {
                ap(sVar, this.V, null, this.Z);
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(k2) > 0) {
            AlertDialogHelper.build(this.W).title(ImString.getString((int) R.string.app_chat_msg_merge_forward_to_logistics_tips)).confirm("继续发送").cancel("取消").showCloseBtn(true).onConfirm(new View.OnClickListener(this, sVar, k2) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.w

                /* renamed from: a  reason: collision with root package name */
                private final a f12716a;
                private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;
                private final List c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12716a.z(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12716a = this;
                    this.b = sVar;
                    this.c = k2;
                }
            }).show();
        } else {
            ap(sVar, this.V, this.Z, null);
        }
    }

    private void at() {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "ChatForwardDialog#sendBroadCast", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.h

            /* renamed from: a  reason: collision with root package name */
            private final a f12701a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12701a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12701a = this;
            }
        }, 100L);
    }

    private String au(FriendInfo friendInfo) {
        if (friendInfo.getChatType() == 1) {
            return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        }
        if (friendInfo.getChatType() == 0) {
            return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1);
        }
        if (friendInfo.getChatType() == 3) {
            return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2);
        }
        if (friendInfo.getChatType() == 4) {
            return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(3);
        }
        if (friendInfo.getChatType() == 5) {
            return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(7);
        }
        return null;
    }

    private boolean aw(List<LstMessage> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(list).o(k.f12704a).k()) == 0) {
            return true;
        }
        return false;
    }

    private boolean ax(List<LstMessage> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(list).o(l.f12705a).k()) == 0) {
            return true;
        }
        return false;
    }

    private void ay(List<MergeForwardInfo.UserInfo> list, List<LstMessage> list2) {
        if (1 == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.X) && aw(list2)) {
            StringBuilder sb = new StringBuilder();
            HashSet hashSet = new HashSet();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V.hasNext()) {
                LstMessage lstMessage = (LstMessage) V.next();
                String uid = lstMessage.getFrom().getUid();
                if (!hashSet.contains(uid)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(uid, this.af)) {
                        hashSet.add(uid);
                        if (sb.length() != 0) {
                            sb.append("和");
                        }
                        sb.append(com.aimi.android.common.auth.b.v());
                    } else {
                        hashSet.add(uid);
                        if (sb.length() != 0) {
                            sb.append("和");
                        }
                        String str = com.pushsdk.a.d;
                        if (list != null) {
                            MergeForwardInfo.UserInfo userInfoByUid = MergeForwardInfo.getUserInfoByUid(lstMessage.getFrom().getUid(), list);
                            if (userInfoByUid != null) {
                                str = userInfoByUid.getNickname();
                            }
                        } else {
                            Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.X).l(uid);
                            if (l != null) {
                                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(l.getExt(), "timeline_nickName");
                                str = TextUtils.isEmpty(str2) ? l.getNickName() : str2;
                            }
                        }
                        sb.append(str);
                    }
                }
            }
            this.ae = sb.toString();
        } else if (2 == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.X) && ax(list2)) {
            StringBuilder sb2 = new StringBuilder();
            HashSet hashSet2 = new HashSet();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V2.hasNext()) {
                LstMessage lstMessage2 = (LstMessage) V2.next();
                String uid2 = lstMessage2.getFrom().getUid();
                if (!hashSet2.contains(uid2)) {
                    hashSet2.add(uid2);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(uid2, this.af)) {
                        if (sb2.length() != 0) {
                            sb2.append("和");
                        }
                        sb2.append(com.aimi.android.common.auth.b.v());
                    } else {
                        Conversation l2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.X).l(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(lstMessage2.getMallId(), com.aimi.android.common.auth.b.g()));
                        if (l2 != null && !TextUtils.isEmpty(l2.getNickName())) {
                            if (sb2.length() != 0) {
                                sb2.append("和");
                            }
                            sb2.append(l2.getNickName());
                        }
                    }
                }
            }
            this.ae = sb2.toString();
        } else {
            this.ae = "群聊";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean n(LstMessage lstMessage) {
        if (lstMessage.getChat_type_id() != com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).e()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean o(LstMessage lstMessage) {
        if (lstMessage.getChat_type_id() != com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(1).e()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean t(FriendInfo friendInfo) {
        if (friendInfo.getChatType() == 5) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean u(FriendInfo friendInfo) {
        if (friendInfo.getChatType() == 4) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean v(FriendInfo friendInfo) {
        if (friendInfo.getChatType() == 0 || friendInfo.getChatType() == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean w(FriendInfo friendInfo) {
        if (friendInfo.getChatType() == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean A(FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (TextUtils.isEmpty(au) || aC(au) == 7) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean C(FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (TextUtils.isEmpty(au) || aC(au) == 3) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean E(FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (TextUtils.isEmpty(au) || aC(au) == 3) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean F(FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (TextUtils.isEmpty(au) || aC(au) != 7) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean G(FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (TextUtils.isEmpty(au) || aC(au) != 3) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(View view) {
        if (com.xunmeng.pinduoduo.chat.base.c.a.j()) {
            ao();
        } else {
            an();
        }
    }

    public void i() {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(18);
            window.setGravity(17);
        }
        setContentView(R.layout.pdd_res_0x7f0c00ef);
        this.Q = (TextView) findViewById(R.id.pdd_res_0x7f091783);
        EditText editText = (EditText) findViewById(R.id.pdd_res_0x7f090619);
        this.M = editText;
        editText.setHint(ar());
        this.N = findViewById(R.id.pdd_res_0x7f090f56);
        this.R = (TextView) findViewById(R.id.pdd_res_0x7f091b3e);
        this.S = (TextView) findViewById(R.id.pdd_res_0x7f091b42);
        this.b = (FrameLayout) findViewById(R.id.pdd_res_0x7f090761);
        this.ab = (LinearLayout) findViewById(R.id.pdd_res_0x7f090e2a);
        this.ac = (LinearLayout) findViewById(R.id.pdd_res_0x7f090de9);
        this.ad = (RoundedCornerConstraintLayout) findViewById(R.id.pdd_res_0x7f0912ea);
        if (ScreenUtil.getDisplayWidthV2(this.W) <= ScreenUtil.dip2px(320.0f)) {
            this.ab.getLayoutParams().width = ScreenUtil.dip2px(290.0f);
            aj.j = 5;
        }
        this.M.setFilters(new InputFilter[]{new C0552a()});
        this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.b

            /* renamed from: a  reason: collision with root package name */
            private final a f12695a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12695a.J(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12695a = this;
            }
        });
        this.ad.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.c

            /* renamed from: a  reason: collision with root package name */
            private final a f12696a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12696a.I(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12696a = this;
            }
        });
        com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(this.ad, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#e0e0e0"), com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#c0c0c0"), ScreenUtil.dip2px(15.0f));
        List<FriendInfo> list = this.Z;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.S, com.xunmeng.pinduoduo.aop_defensor.h.h(" (%s)", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Z))));
            this.S.setVisibility(0);
        } else {
            this.S.setVisibility(8);
        }
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.n

            /* renamed from: a  reason: collision with root package name */
            private final a f12707a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f12707a.H(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12707a = this;
            }
        });
        az(this.b, this.ac);
    }

    public void k(LstMessage lstMessage) {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e a2;
        int type = lstMessage.getType();
        if (type == 58) {
            MergeForwardInfo mergeForwardInfo = (MergeForwardInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), MergeForwardInfo.class);
            ay(mergeForwardInfo.getUser_list(), mergeForwardInfo.getMsg_list());
            a2 = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.k();
        } else {
            a2 = this.ai.a(type, lstMessage.getSub_type());
            if (a2 == null) {
                a2 = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.o();
            }
        }
        int a3 = a2.a();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.pdd_res_0x7f090e63);
        com.xunmeng.pinduoduo.aop_defensor.l.N(this.W, a3, viewGroup);
        a2.b(viewGroup, lstMessage, new com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.l(false, this.V, this.ae), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str, FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (!TextUtils.isEmpty(au)) {
            if (aC(au) != 1 && aC(au) != 6 && aC(au) != 7) {
                if (aC(au) == 2 || aC(au) == 3) {
                    com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.d.i(0, -1, str, null, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.b(friendInfo.getScid(), com.aimi.android.common.auth.b.g()), null, au);
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(au).x(TextMessage.generateTextMessage(this.Y.getUid(), friendInfo.getScid(), str, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(JsonObject jsonObject, com.xunmeng.pinduoduo.chat.api.foundation.g gVar, FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (!TextUtils.isEmpty(au)) {
            String str = null;
            if (aC(au) != 1 && aC(au) != 6 && aC(au) != 7) {
                if (aC(au) == 2 || aC(au) == 3) {
                    str = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.b(friendInfo.getScid(), com.aimi.android.common.auth.b.g());
                }
            } else {
                str = friendInfo.getScid();
            }
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.d(au, MallSendMessageBean.a.d, str, jsonObject, gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(com.google.gson.g gVar, FriendInfo friendInfo) {
        String au = au(friendInfo);
        if (!TextUtils.isEmpty(au)) {
            String str = null;
            int e = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(au).e();
            if (aC(au) != 1 && aC(au) != 6 && aC(au) != 7) {
                if (aC(au) == 2 || aC(au) == 3) {
                    str = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.b(friendInfo.getScid(), com.aimi.android.common.auth.b.g());
                }
            } else {
                str = friendInfo.getScid();
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("chatTypeId", Integer.valueOf(e));
            jsonObject.addProperty("convUid", str);
            gVar.d(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(com.google.gson.g gVar, LstMessage lstMessage) {
        if (2 == com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.X)) {
            lstMessage.setChat_type_id(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(this.X).e());
        }
        gVar.d((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage), JsonObject.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(View view) {
        dismiss();
    }
}
