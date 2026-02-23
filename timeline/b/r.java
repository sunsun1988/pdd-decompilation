package com.xunmeng.pinduoduo.timeline.b;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.Observer;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.EditText;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.CommentWorkInfo;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.service.TimelinePostWorker;
import com.xunmeng.pinduoduo.timeline.service.ch;
import com.xunmeng.pinduoduo.timeline.service.ci;
import com.xunmeng.pinduoduo.timeline.service.de;
import com.xunmeng.pinduoduo.timeline.work.model.Data;
import com.xunmeng.pinduoduo.timeline.work.model.WorkInfo;
import com.xunmeng.pinduoduo.timeline.work.n;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class r {
    public static void b(LifecycleOwner lifecycleOwner, Moment moment, Comment comment, String str, List<CommentPostcard> list, String str2, ch chVar, int i, de deVar) {
        c(lifecycleOwner, moment, comment, str, list, str2, chVar, 0, i, deVar);
    }

    public static void c(LifecycleOwner lifecycleOwner, final Moment moment, final Comment comment, final String str, List<CommentPostcard> list, String str2, ch chVar, int i, int i2, final de deVar) {
        String str3;
        String a2 = com.xunmeng.pinduoduo.social.common.comment.x.a(moment, comment, str, list, str2, i, i2);
        final String valueOf = String.valueOf(System.nanoTime());
        if (lifecycleOwner instanceof PDDFragment) {
            str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((PDDFragment) lifecycleOwner).getPageContext()).h(y.f22988a).j(com.pushsdk.a.d);
        } else {
            str3 = null;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000758I\u0005\u0007%s", "0", str3);
        final com.xunmeng.pinduoduo.timeline.work.n b = new n.a(TimelinePostWorker.class).a(new Data().putString("params", a2).putString("request_nano_time", valueOf).putString("page", str3).build()).b();
        com.xunmeng.pinduoduo.timeline.work.c.c().d(b);
        LiveData<WorkInfo> m = com.xunmeng.pinduoduo.timeline.work.c.c().m(b.b());
        if (m != null) {
            m.observe(lifecycleOwner, new Observer(comment, str, valueOf, b, deVar, moment) { // from class: com.xunmeng.pinduoduo.timeline.b.z

                /* renamed from: a  reason: collision with root package name */
                private final Comment f22989a;
                private final String b;
                private final String c;
                private final com.xunmeng.pinduoduo.timeline.work.n d;
                private final de e;
                private final Moment f;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    r.g(this.f22989a, this.b, this.c, this.d, this.e, this.f, (WorkInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22989a = comment;
                    this.b = str;
                    this.c = valueOf;
                    this.d = b;
                    this.e = deVar;
                    this.f = moment;
                }
            });
        }
    }

    public static Pair<String, List<CommentPostcard>> a(List<ConversationInfo> list) {
        final StringBuilder sb = new StringBuilder();
        final ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(s.f22985a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(sb, arrayList) { // from class: com.xunmeng.pinduoduo.timeline.b.t
            private final StringBuilder b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                r.j(this.b, this.c, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = sb;
                this.c = arrayList;
            }
        });
        return new Pair<>(sb.toString(), arrayList);
    }

    public static boolean d(Moment moment, Moment moment2) {
        if (moment != null && moment2 != null && TextUtils.equals(moment.getBroadcastSn(), moment2.getBroadcastSn())) {
            return true;
        }
        return false;
    }

    public static int e(EditText editText) {
        if (editText == null) {
            return 10;
        }
        Object tag = editText.getTag(R.id.pdd_res_0x7f0902b4);
        int b = tag instanceof Integer ? com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag) : 10;
        PLog.logI("Timeline.CommentUtils", "getSendMsgScene:scene=" + b, "0");
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Comment comment, String str, String str2, com.xunmeng.pinduoduo.timeline.work.n nVar, final de deVar, final Moment moment, WorkInfo workInfo) {
        PLog.logI("Timeline.CommentUtils", "workInfoLiveData observe is " + workInfo, "0");
        final CommentWorkInfo parseInputData = CommentWorkInfo.parseInputData(workInfo);
        if (parseInputData == null) {
            return;
        }
        int state = parseInputData.getState();
        if (state != 1) {
            if (state != 3) {
                if (state == 4) {
                    deVar.e(parseInputData.getId());
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000759e", "0");
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(parseInputData.getSuccess()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(parseInputData, deVar, moment) { // from class: com.xunmeng.pinduoduo.timeline.b.aa
                private final CommentWorkInfo b;
                private final de c;
                private final Moment d;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    r.h(this.b, this.c, this.d, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = parseInputData;
                    this.c = deVar;
                    this.d = moment;
                }
            });
            PLog.logI(com.pushsdk.a.d, "\u0005\u000759d", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000758J", "0");
        try {
            String json = JSONFormatUtils.toJson(s(comment, str, str2, parseInputData));
            ci.d().h(nVar.b(), json);
            nVar.f25072a.comment = json;
            com.xunmeng.pinduoduo.timeline.work.c.c().f(nVar.f25072a);
            deVar.c(moment, comment, str, str2, parseInputData.getConversationInfos());
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    private static Comment s(Comment comment, String str, String str2, CommentWorkInfo commentWorkInfo) {
        Comment comment2 = new Comment();
        User user = new User();
        user.setDisplayName(com.xunmeng.pinduoduo.timeline.extension.b.a.b());
        user.setScid(com.xunmeng.pinduoduo.timeline.extension.b.b.b());
        user.setSelf(true);
        user.setAvatar(com.aimi.android.common.auth.b.p());
        comment2.setFromUser(user);
        comment2.setCommentTime(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
        comment2.setConversation(str);
        comment2.setNanoTime(str2);
        if (comment != null) {
            comment2.setToUser(comment.getFromUser());
        }
        comment2.setConversationInfo(commentWorkInfo.getConversationInfos());
        return comment2;
    }

    public static String f(Comment comment) {
        String str = ImString.get(R.string.app_timeline_detail_comment_hint);
        if (comment == null) {
            return str;
        }
        User fromUser = comment.getFromUser();
        if (fromUser != null && !com.xunmeng.pinduoduo.timeline.extension.b.b.a(fromUser.getScid())) {
            return ImString.format(R.string.app_timeline_comment_relay_text, fromUser.getDisplayName());
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(CommentWorkInfo commentWorkInfo, de deVar, Moment moment, String str) {
        String requestNanoTime = commentWorkInfo.getRequestNanoTime();
        try {
            String optString = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString("nano_time");
            com.xunmeng.pinduoduo.timeline.work.c.c().g(commentWorkInfo.getId());
            deVar.d(moment, requestNanoTime, optString, commentWorkInfo.getId());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(final StringBuilder sb, final List list, List list2) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V.hasNext()) {
            ConversationInfo conversationInfo = (ConversationInfo) V.next();
            com.xunmeng.pinduoduo.arch.foundation.b.f h = com.xunmeng.pinduoduo.arch.foundation.b.f.c(conversationInfo).g(ab.f22950a).h(ac.f22951a);
            sb.getClass();
            h.f(ad.b(sb));
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(conversationInfo).g(ae.f22952a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list, sb) { // from class: com.xunmeng.pinduoduo.timeline.b.af
                private final List b;
                private final StringBuilder c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    r.o(this.b, this.c, (ConversationInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = list;
                    this.c = sb;
                }
            });
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(conversationInfo).g(u.f22986a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list, sb) { // from class: com.xunmeng.pinduoduo.timeline.b.v
                private final List b;
                private final StringBuilder c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    r.m(this.b, this.c, (ConversationInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = list;
                    this.c = sb;
                }
            });
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(conversationInfo).g(w.f22987a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list, sb) { // from class: com.xunmeng.pinduoduo.timeline.b.x
                private final List b;
                private final StringBuilder c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    r.k(this.b, this.c, (ConversationInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = list;
                    this.c = sb;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(List list, StringBuilder sb, ConversationInfo conversationInfo) {
        if (!TextUtils.isEmpty(conversationInfo.getBrandId()) && !TextUtils.isEmpty(conversationInfo.getBrandName()) && !TextUtils.isEmpty(conversationInfo.getBrandRouteUrl())) {
            CommentPostcard commentPostcard = new CommentPostcard();
            commentPostcard.setBrandId(conversationInfo.getMallId());
            commentPostcard.setBrandName(conversationInfo.getMallName());
            commentPostcard.setBrandRouteUrl(conversationInfo.getMallRouteUrl());
            list.add(commentPostcard);
        } else if (!TextUtils.isEmpty(conversationInfo.getContent())) {
            sb.append(conversationInfo.getContent());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean l(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 4) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(List list, StringBuilder sb, ConversationInfo conversationInfo) {
        if (!TextUtils.isEmpty(conversationInfo.getMallId()) && !TextUtils.isEmpty(conversationInfo.getMallName()) && !TextUtils.isEmpty(conversationInfo.getMallRouteUrl())) {
            CommentPostcard commentPostcard = new CommentPostcard();
            commentPostcard.setMallId(conversationInfo.getMallId());
            commentPostcard.setMallName(conversationInfo.getMallName());
            commentPostcard.setMallRouteUrl(conversationInfo.getMallRouteUrl());
            list.add(commentPostcard);
        } else if (!TextUtils.isEmpty(conversationInfo.getContent())) {
            sb.append(conversationInfo.getContent());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean n(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(List list, StringBuilder sb, ConversationInfo conversationInfo) {
        if (!TextUtils.isEmpty(conversationInfo.getGoodsId()) && !TextUtils.isEmpty(conversationInfo.getGoodsName()) && !TextUtils.isEmpty(conversationInfo.getHdThumbUrl())) {
            CommentPostcard commentPostcard = new CommentPostcard();
            commentPostcard.setGoodsId(conversationInfo.getGoodsId());
            commentPostcard.setGoodsName(conversationInfo.getGoodsName());
            commentPostcard.setThumbUrl(conversationInfo.getHdThumbUrl());
            list.add(commentPostcard);
        } else if (!TextUtils.isEmpty(conversationInfo.getContent())) {
            sb.append(conversationInfo.getContent());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean p(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean q(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean r(List list) {
        return !list.isEmpty();
    }
}
