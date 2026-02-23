package com.xunmeng.pinduoduo.chat.biz.multiMedia;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.GroupMember;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.MergeForwardInfo;
import com.xunmeng.pinduoduo.deprecated.commonChat.common.IPageItemListener;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private static String w = "ChatImageGroupSharingAlbumEntranceLayout";
    private View A;
    private ImageView B;
    private TextView C;
    private FrameLayout D;
    private View E;
    private Photo F;
    private String G;
    private String H;
    private String I;
    private IPageItemListener J;
    private LstMessage K;
    private boolean L = false;
    private boolean M = false;
    private RoundedImageView x;
    private TextView y;
    private View z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.chat.unifylayer.config.a t(Map map) {
        return (com.xunmeng.pinduoduo.chat.unifylayer.config.a) com.xunmeng.pinduoduo.aop_defensor.l.h(map, 6);
    }

    private void N() {
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(this.G).g(aa.f9608a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.ab

            /* renamed from: a  reason: collision with root package name */
            private final e f9609a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f9609a.p((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.v) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9609a = this;
            }
        }).g(ac.f9610a).g(ad.f9611a).c(-1));
        if (b == -1) {
            this.H = (String) m.b.a(this.K).g(ae.f9612a).g(af.f9613a).b();
            b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(this.G).g(ag.f9614a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.h

                /* renamed from: a  reason: collision with root package name */
                private final e f9665a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f9665a.m((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.v) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9665a = this;
                }
            }).g(i.f9666a).g(j.f9667a).c(-1));
        }
        if (7 != b) {
            return;
        }
        this.M = true;
    }

    private void O(String str) {
        List list = (List) m.b.a(this.G).g(k.f9668a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.l

            /* renamed from: a  reason: collision with root package name */
            private final e f9669a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f9669a.j((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.v) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9669a = this;
            }
        }).g(m.f9670a).b();
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                if (TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), str)) {
                    this.L = true;
                }
            }
        }
    }

    private GroupMember P(final String str) {
        List list = (List) m.b.a(this.G).g(n.f9671a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this, str) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.o

            /* renamed from: a  reason: collision with root package name */
            private final e f9672a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f9672a.h(this.b, (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.u) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9672a = this;
                this.b = str;
            }
        }).b();
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            return null;
        }
        return (GroupMember) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private LstMessage Q(final String str) {
        return (LstMessage) m.b.a(this.G).g(p.f9673a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.q

            /* renamed from: a  reason: collision with root package name */
            private final String f9674a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Message m;
                m = ((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x) obj).m(this.f9674a, null);
                return m;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9674a = str;
            }
        }).g(s.f9676a).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MergeForwardInfo e(JsonObject jsonObject) {
        return (MergeForwardInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, MergeForwardInfo.class);
    }

    public void b(Photo photo, int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.z, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.A, 8);
        if (photo == null) {
            return;
        }
        this.F = photo;
        final String msgId = photo.getMsgId();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatImageGroupSharingAlbumEntranceLayout#setData", new Runnable(this, msgId) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.r

            /* renamed from: a  reason: collision with root package name */
            private final e f9675a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f9675a.r(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9675a = this;
                this.b = msgId;
            }
        });
    }

    public void d() {
        FrameLayout frameLayout = this.D;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ List h(String str, com.xunmeng.pinduoduo.chat.datasdk.sdk.service.u uVar) {
        return uVar.k(this.H, Collections.singletonList(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Group j(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.v vVar) {
        return vVar.o(this.H);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Group m(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.v vVar) {
        return vVar.o(this.H);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Group p(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.v vVar) {
        return vVar.o(this.H);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(String str, String str2) {
        GlideUtils.with(this.x.getContext()).load(str).placeHolder(R.drawable.pdd_res_0x7f07056f).build().into(this.x);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, str2);
        int i = 0;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.z, 0);
        View view = this.A;
        if (!this.L) {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(View view) {
        this.J.onCloseClick();
        NewEventTrackerUtils.with(this.D.getContext()).pageElSn(6664643).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(View view, View view2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("group_id", this.H);
            jsonObject.addProperty("tab", (Number) 1);
            jSONObject.put("lego_template_name", "circle-group-sharing-album-page");
            jSONObject.put("lego_param", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("show_red_envelop", (Boolean) true);
            jSONObject.put("lego_user_info", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2));
            jSONObject.put("activity_style_", 0);
            new com.xunmeng.pinduoduo.api_router.interfaces.d(view.getContext(), "message_box_menu_alert.html").s(jSONObject).r();
            NewEventTrackerUtils.with(this.D.getContext()).pageElSn(6664639).click().track();
        } catch (Exception e) {
            PLog.e(w, "mEntranceView.setOnClickListener click action error: ", e);
        }
    }

    public e(String str, String str2, String str3, IPageItemListener iPageItemListener) {
        this.G = str;
        this.H = str2;
        this.J = iPageItemListener;
        this.I = str3;
    }

    private LstMessage R(String str) {
        LstMessage Q = Q(str);
        LstMessage Q2 = Q(this.I);
        this.K = Q2;
        if (Q == null) {
            return S(str, (MergeForwardInfo) m.b.a(Q2).g(t.f9677a).g(u.f9678a).b(), 1);
        }
        return Q;
    }

    private LstMessage S(String str, MergeForwardInfo mergeForwardInfo, int i) {
        LstMessage S;
        if (!TextUtils.isEmpty(str) && mergeForwardInfo != null && i <= 3) {
            List<LstMessage> msg_list = mergeForwardInfo.getMsg_list();
            if (!com.xunmeng.pinduoduo.chat.base.c.b.b(msg_list)) {
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(msg_list); i2++) {
                    if (TextUtils.equals(str, ((LstMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(msg_list, i2)).getMsg_id())) {
                        return (LstMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(msg_list, i2);
                    }
                    if (((LstMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(msg_list, i2)).getType() == 58 && (S = S(str, (MergeForwardInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(((LstMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(msg_list, i2)).getInfo(), MergeForwardInfo.class), i + 1)) != null) {
                        return S;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public void a(final View view) {
        this.x = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091388);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.A = view.findViewById(R.id.pdd_res_0x7f091413);
        this.B = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ade);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f0916d1);
        this.D = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090866);
        this.z = view.findViewById(R.id.pdd_res_0x7f091412);
        this.E = view.findViewById(R.id.pdd_res_0x7f0913b9);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, "全部照片");
        GlideUtils.with(this.B.getContext()).load("https://funimg.pddpic.com/liaoliao/0074cba7-a74a-4ec0-ae68-87cb16340d26.png.slim.png").build().into(this.B);
        com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(this.A, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#CC5C5E5F"), 0, ScreenUtil.dip2px(15.0f));
        this.A.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.f

            /* renamed from: a  reason: collision with root package name */
            private final e f9663a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f9663a.v(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9663a = this;
                this.b = view;
            }
        });
        com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(this.E, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#CC5C5E5F"), 0, ScreenUtil.dip2px(15.0f));
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f09138a);
        GlideUtils.with(roundedImageView.getContext()).load("https://funimg.pddpic.com/liaoliao/cb13cf1b-c030-4e02-ab87-ed1e628f86af.png.slim.png").build().into(roundedImageView);
        this.E.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.g

            /* renamed from: a  reason: collision with root package name */
            private final e f9664a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f9664a.u(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9664a = this;
            }
        });
        d();
    }

    public void c() {
        FrameLayout frameLayout;
        if (com.xunmeng.pinduoduo.chat.foundation.utils.ab.d() && this.M && (frameLayout = this.D) != null) {
            frameLayout.setVisibility(0);
            NewEventTrackerUtils.with(this.D.getContext()).pageElSn(6664632).impr().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(String str) {
        LstMessage R = R(str);
        if (R == null) {
            return;
        }
        String str2 = (String) m.b.a(R).g(v.f9679a).g(w.f9680a).b();
        String str3 = (String) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().b()).g(x.f9682a).g(y.f9683a).b();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        N();
        O(str3);
        GroupMember P = P(str2);
        if (P == null) {
            return;
        }
        final String avatar = P.getAvatar();
        final String displayName = P.getDisplayName();
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "ChatImageGroupSharingAlbumEntranceLayout#setData", new Runnable(this, avatar, displayName) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.z

            /* renamed from: a  reason: collision with root package name */
            private final e f9684a;
            private final String b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                this.f9684a.s(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9684a = this;
                this.b = avatar;
                this.c = displayName;
            }
        });
    }
}
