package com.xunmeng.pinduoduo.social.common.comment;

import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.comment.ab;
import com.xunmeng.pinduoduo.social.common.comment.e;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentStatus;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.ac;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static final List<u> y = Collections.synchronizedList(new ArrayList());
    private static final long z = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("timeline.comment_expire_duration", String.valueOf(604800000L)));
    private static final long A = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("timeline_comment_delete_timestamp", "0"));
    private static final boolean B = ci.Y();
    private static final List<a<ab>> C = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a<T extends u> {
        void a(T t);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b<T> {
        void a(T t);
    }

    public static boolean h(u uVar) {
        if (uVar == null) {
            return false;
        }
        if (uVar.t()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750W", "0");
            return false;
        }
        long j = A;
        if (j > 0 && uVar.b < j) {
            PLog.logI("CommentPoster", "checkCommentRequestValid fixTimeStamp not valid stamp is " + j, "0");
            return false;
        } else if (B) {
            long j2 = z;
            if (j2 > 0 && com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - uVar.b > j2) {
                PLog.logI("CommentPoster", "checkCommentRequestValid expireComment expired expireDuration is " + j2, "0");
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public static ab i(JSONObject jSONObject, CommentReadyResource commentReadyResource, boolean z2, boolean z3, String str) {
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentReadyResource.getTopicMoment()).h(p.f21800a).j(com.pushsdk.a.d);
        String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentReadyResource.getPostComment()).h(q.f21801a).j(com.pushsdk.a.d);
        String str4 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentReadyResource.getRelayComment()).h(r.f21802a).j(com.pushsdk.a.d);
        String optString = jSONObject.optString("at_content");
        boolean optBoolean = jSONObject.optBoolean("choice");
        String str5 = StringUtil.get32UUID();
        String k = k(str2, str3, str4, optString, commentReadyResource.getSource(), commentReadyResource.getScene());
        return new ab.a().o(k).l(str).r(optBoolean).s(str5).t(z2).n(commentReadyResource.getScene()).m(commentReadyResource.getSource()).v(commentReadyResource.getTopicMoment()).p(TopicPostCommentProcedure.class).u(z3).k(j(commentReadyResource.getTopicMoment(), commentReadyResource.getPostComment(), commentReadyResource.getRelayComment(), commentReadyResource.getCommentLevel(), commentReadyResource.getParentComment(), optString, StringUtil.get36UUID(), JSONFormatUtils.fromJson2List(optString, ConversationInfo.class))).q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized <T extends u> void E(T t) {
        synchronized (e.class) {
            if (t == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007529", "0");
                return;
            }
            String i = com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).i(I());
            if (i == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000752a", "0");
                return;
            }
            List fromJson2List = JSONFormatUtils.fromJson2List(i, u.class);
            int indexOf = fromJson2List.indexOf(t);
            PLog.logI("CommentPoster", "cacheFailRequest cache data size is " + com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) + ", find index is " + indexOf, "0");
            if (indexOf >= 0) {
                fromJson2List.set(indexOf, t);
                com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).f(I(), JSONFormatUtils.toJson(fromJson2List));
            }
        }
    }

    private static synchronized void F(final u uVar) {
        synchronized (e.class) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "CommentPoster#cacheRequest", new Runnable(uVar) { // from class: com.xunmeng.pinduoduo.social.common.comment.t

                /* renamed from: a  reason: collision with root package name */
                private final u f21804a;

                @Override // java.lang.Runnable
                public void run() {
                    e.p(this.f21804a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21804a = uVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void G(u uVar) {
        synchronized (e.class) {
            String i = com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).i(I());
            if (i == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000752d", "0");
                return;
            }
            List fromJson2List = JSONFormatUtils.fromJson2List(i, u.class);
            PLog.logI("CommentPoster", "deleteRequestCache cache data size is  " + com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List), "0");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fromJson2List);
            while (true) {
                if (!V.hasNext()) {
                    break;
                } else if (com.xunmeng.pinduoduo.basekit.util.q.a(V.next(), uVar)) {
                    V.remove();
                    break;
                }
            }
            PLog.logI("CommentPoster", "after requestCache size is " + com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List), "0");
            com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).f(I(), JSONFormatUtils.toJson(fromJson2List));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051 A[Catch: all -> 0x007d, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x001a, B:9:0x0025, B:10:0x004b, B:12:0x0051, B:14:0x0059, B:16:0x0061, B:17:0x0064), top: B:25:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void H(com.xunmeng.pinduoduo.social.common.entity.Comment r6) {
        /*
            java.lang.Class<com.xunmeng.pinduoduo.social.common.comment.e> r0 = com.xunmeng.pinduoduo.social.common.comment.e.class
            monitor-enter(r0)
            android.content.Context r1 = com.xunmeng.pinduoduo.putils.NewBaseApplication.getContext()     // Catch: java.lang.Throwable -> L7d
            com.xunmeng.pinduoduo.amui.cache.a r1 = com.xunmeng.pinduoduo.amui.cache.a.a(r1)     // Catch: java.lang.Throwable -> L7d
            r2 = 2
            com.xunmeng.pinduoduo.amui.cache.a r1 = r1.d(r2)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = I()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r1 = r1.i(r3)     // Catch: java.lang.Throwable -> L7d
            if (r1 != 0) goto L25
            java.lang.String r6 = ""
            java.lang.String r1 = "\u0005\u000752d"
            java.lang.String r2 = "0"
            com.tencent.mars.xlog.PLog.logI(r6, r1, r2)     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r0)
            return
        L25:
            java.lang.Class<com.xunmeng.pinduoduo.social.common.comment.u> r3 = com.xunmeng.pinduoduo.social.common.comment.u.class
            java.util.List r1 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson2List(r1, r3)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = "CommentPoster"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d
            r4.<init>()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r5 = "deleteRequestCache cache data size is  "
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d
            int r5 = com.xunmeng.pinduoduo.aop_defensor.l.u(r1)     // Catch: java.lang.Throwable -> L7d
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r5 = "0"
            com.tencent.mars.xlog.PLog.logI(r3, r4, r5)     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r3 = com.xunmeng.pinduoduo.aop_defensor.l.V(r1)     // Catch: java.lang.Throwable -> L7d
        L4b:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L7d
            if (r4 == 0) goto L64
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L7d
            com.xunmeng.pinduoduo.social.common.comment.u r4 = (com.xunmeng.pinduoduo.social.common.comment.u) r4     // Catch: java.lang.Throwable -> L7d
            if (r4 == 0) goto L61
            com.xunmeng.pinduoduo.social.common.entity.Comment r4 = r4.f     // Catch: java.lang.Throwable -> L7d
            boolean r4 = com.xunmeng.pinduoduo.basekit.util.q.a(r4, r6)     // Catch: java.lang.Throwable -> L7d
            if (r4 == 0) goto L4b
        L61:
            r3.remove()     // Catch: java.lang.Throwable -> L7d
        L64:
            android.content.Context r6 = com.xunmeng.pinduoduo.putils.NewBaseApplication.getContext()     // Catch: java.lang.Throwable -> L7d
            com.xunmeng.pinduoduo.amui.cache.a r6 = com.xunmeng.pinduoduo.amui.cache.a.a(r6)     // Catch: java.lang.Throwable -> L7d
            com.xunmeng.pinduoduo.amui.cache.a r6 = r6.d(r2)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r2 = I()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r1 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.toJson(r1)     // Catch: java.lang.Throwable -> L7d
            r6.f(r2, r1)     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r0)
            return
        L7d:
            r6 = move-exception
            monitor-exit(r0)
            goto L81
        L80:
            throw r6
        L81:
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.comment.e.H(com.xunmeng.pinduoduo.social.common.entity.Comment):void");
    }

    private static String I() {
        return "comment_" + com.aimi.android.common.auth.b.N();
    }

    public static <T extends u> void c(final Context context, final T t, final v<T> vVar) {
        PLog.logI("CommentPoster", "sendComment request is " + t, "0");
        com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(vVar, t) { // from class: com.xunmeng.pinduoduo.social.common.comment.f

            /* renamed from: a  reason: collision with root package name */
            private final v f21790a;
            private final u b;

            @Override // java.lang.Runnable
            public void run() {
                e.x(this.f21790a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21790a = vVar;
                this.b = t;
            }
        }, "CommentPoster#updateUIBeforeComment");
        if (!com.aimi.android.common.util.j.l(NewBaseApplication.getContext()) && t.e) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074YF", "0");
            List<u> list = y;
            if (!list.contains(t)) {
                t.o(CommentStatus.SUSPENDED);
                list.add(t);
                return;
            }
            return;
        }
        t.o(CommentStatus.SENDING);
        if (t.e) {
            F(t);
        }
        com.xunmeng.pinduoduo.social.common.p.a.a(t.u()).i(new com.xunmeng.pinduoduo.arch.foundation.a.c(context, vVar, t) { // from class: com.xunmeng.pinduoduo.social.common.comment.g

            /* renamed from: a  reason: collision with root package name */
            private final Context f21791a;
            private final v b;
            private final u c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return e.w(this.f21791a, this.b, this.c, (u) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21791a = context;
                this.b = vVar;
                this.c = t;
            }
        }).j(new com.xunmeng.pinduoduo.arch.foundation.a.c(vVar, context, t) { // from class: com.xunmeng.pinduoduo.social.common.comment.m

            /* renamed from: a  reason: collision with root package name */
            private final v f21797a;
            private final Context b;
            private final u c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return e.t(this.f21797a, this.b, this.c, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21797a = vVar;
                this.b = context;
                this.c = t;
            }
        });
    }

    public static void d() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Za", "0");
        List<u> list = y;
        if (list.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074ZG", "0");
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            u uVar = (u) V.next();
            uVar.n = true;
            c(null, uVar, null);
            V.remove();
        }
    }

    public static boolean e(Comment comment) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(y);
        while (V.hasNext()) {
            u uVar = (u) V.next();
            if (uVar != null && comment.equals(uVar.f)) {
                V.remove();
                PLog.logI("CommentPoster", "removeSuspendRequest request is " + uVar, "0");
                return true;
            }
        }
        return false;
    }

    public static void g(final b<List<u>> bVar) {
        if (bVar == null) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "CommentPoster#getFailedCommentsNew", new Runnable(bVar) { // from class: com.xunmeng.pinduoduo.social.common.comment.o

            /* renamed from: a  reason: collision with root package name */
            private final e.b f21799a;

            @Override // java.lang.Runnable
            public void run() {
                e.q(this.f21799a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21799a = bVar;
            }
        });
    }

    public static Comment j(TopicMoment topicMoment, Comment comment, Comment comment2, int i, Comment comment3, String str, String str2, List<ConversationInfo> list) {
        Comment comment4 = new Comment();
        User user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment).h(s.f21803a).j(new User());
        User user2 = new User();
        user2.setDisplayName(com.aimi.android.common.auth.b.v());
        user2.setScid(com.xunmeng.pinduoduo.timeline.extension.b.b.b());
        user2.setAvatar(com.aimi.android.common.auth.b.p());
        if (!TextUtils.isEmpty(user.getLinkUrl())) {
            user2.setLinkUrl(com.xunmeng.pinduoduo.social.common.constant.a.p(user.getLinkUrl(), "other_scid", com.xunmeng.pinduoduo.timeline.extension.b.b.b()));
        }
        user2.setSelf(true);
        comment4.setFromUser(user2);
        comment4.setCommentTime(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
        comment4.setConversation(str);
        comment4.setCommentSn(str2);
        comment4.setConversationInfo(list);
        comment4.setCommentLevel(i);
        if (1 == comment4.getCommentLevel()) {
            comment4.setCommentType(101);
        } else {
            comment4.setCommentType(102);
        }
        comment4.setParentComment(comment3);
        topicMoment.getCommentInfo().setCommentCount(topicMoment.getCommentInfo().getCommentCount() + 1);
        if (comment != null) {
            if (comment2 != null) {
                comment4.setToUser(comment2.getFromUser());
            }
        } else {
            List<Comment> commentInfoList = topicMoment.getCommentInfo().getCommentInfoList();
            comment4.setParentComment(comment4);
            com.xunmeng.pinduoduo.aop_defensor.l.C(commentInfoList, 0, comment4);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751x", "0");
        }
        return comment4;
    }

    public static String k(String str, String str2, String str3, String str4, int i, int i2) {
        JsonObject jsonObject = new JsonObject();
        com.google.gson.g gVar = new com.google.gson.g();
        try {
            jsonObject.addProperty("post_sn", str);
            jsonObject.addProperty(Consts.PAGE_SOURCE, Integer.valueOf(i));
            jsonObject.addProperty(BaseFragment.EXTRA_KEY_SCENE, Integer.valueOf(i2));
            if (!TextUtils.isEmpty(str2)) {
                jsonObject.addProperty("post_comment_sn", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                jsonObject.addProperty("reply_post_comment_sn", str3);
            }
            com.google.gson.g gVar2 = (com.google.gson.g) JSONFormatUtils.fromJson(str4, com.google.gson.g.class);
            if (gVar2 != null) {
                gVar.e(gVar2);
            }
            jsonObject.add("conversation_info", gVar);
            jsonObject.addProperty("social_request_id", ac.a());
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u000751y\u0005\u0007%s", "0", jsonObject.toString());
        return jsonObject.toString();
    }

    public static synchronized void l(final u uVar) {
        synchronized (e.class) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "CommentPoster#deleteRequestCache", new Runnable(uVar) { // from class: com.xunmeng.pinduoduo.social.common.comment.h

                /* renamed from: a  reason: collision with root package name */
                private final u f21792a;

                @Override // java.lang.Runnable
                public void run() {
                    e.G(this.f21792a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21792a = uVar;
                }
            });
        }
    }

    public static synchronized void m(final Comment comment) {
        synchronized (e.class) {
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "CommentPoster#deleteRequestCache", new Runnable(comment) { // from class: com.xunmeng.pinduoduo.social.common.comment.i

                /* renamed from: a  reason: collision with root package name */
                private final Comment f21793a;

                @Override // java.lang.Runnable
                public void run() {
                    e.H(this.f21793a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21793a = comment;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object t(v vVar, Context context, final u uVar, Object obj) {
        HttpError httpError;
        PLog.logI("CommentPoster", "onFail input is " + obj + ", listener is " + vVar, "0");
        if (com.xunmeng.pinduoduo.util.x.a(context) && vVar != null) {
            if (obj instanceof HttpError) {
                httpError = (HttpError) obj;
            } else {
                httpError = null;
            }
            vVar.c(uVar, httpError);
        }
        PLog.logI("CommentPoster", "onFail needCache is " + uVar.e + ", status is " + uVar.p(), "0");
        if (uVar.e) {
            if (uVar.q()) {
                ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "CommentPoster#updateCommentRequest", new Runnable(uVar) { // from class: com.xunmeng.pinduoduo.social.common.comment.k

                    /* renamed from: a  reason: collision with root package name */
                    private final u f21795a;

                    @Override // java.lang.Runnable
                    public void run() {
                        e.E(this.f21795a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21795a = uVar;
                    }
                });
            } else if (uVar.r()) {
                ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "CommentPoster#deleteCommentRequest", new Runnable(uVar) { // from class: com.xunmeng.pinduoduo.social.common.comment.l

                    /* renamed from: a  reason: collision with root package name */
                    private final u f21796a;

                    @Override // java.lang.Runnable
                    public void run() {
                        e.l(this.f21796a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21796a = uVar;
                    }
                });
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void x(v vVar, u uVar) {
        if (vVar != null) {
            vVar.a(uVar);
        }
    }

    private static <T extends u> void D(T t) {
        if (ci.ae() && (t instanceof ab)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(C);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (aVar != null) {
                    PLog.logI("CommentPoster", "dispatchRetryRequest request is " + t, "0");
                    aVar.a((ab) t);
                }
            }
        }
    }

    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_social_use_new_comment_api_6540", true);
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_social_enable_auto_resend_comments_6540", true);
    }

    public static void f() {
        if (!b()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750i", "0");
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "CommentPoster#sendUnFinishCommentsNew", n.f21798a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p(u uVar) {
        List fromJson2List = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).i(I()), u.class);
        fromJson2List.add(uVar);
        PLog.logI("CommentPoster", "cache request size is " + com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List), "0");
        com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).f(I(), JSONFormatUtils.toJson(fromJson2List));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void q(final b bVar) {
        String i = com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).i(I());
        PLog.logI("CommentPoster", "cacheData is " + i, "0");
        List<u> i2 = x.i(i);
        PLog.logI("CommentPoster", "getFailedComments commentRequests is " + i2, "0");
        if (i2.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752E", "0");
            return;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i2);
        boolean z2 = false;
        while (V.hasNext()) {
            u uVar = (u) V.next();
            if (uVar != null) {
                if (h(uVar)) {
                    if (uVar.q()) {
                        arrayList.add(uVar);
                    }
                } else {
                    V.remove();
                    z2 = true;
                }
            }
        }
        PLog.logI("CommentPoster", "getFailedComments result count is " + com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) + ",removedComments is " + z2, "0");
        if (z2) {
            com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).f(I(), JSONFormatUtils.toJson(i2));
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "CommentPoster#getFailedCommentsCallBack", new Runnable(bVar, arrayList) { // from class: com.xunmeng.pinduoduo.social.common.comment.j

            /* renamed from: a  reason: collision with root package name */
            private final e.b f21794a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f21794a.a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21794a = bVar;
                this.b = arrayList;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void s() {
        List<u> i = x.i(com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).i(I()));
        if (i.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753b", "0");
            return;
        }
        PLog.logI("CommentPoster", "sendUnFinishComments comments  is " + i, "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i);
        while (V.hasNext()) {
            u uVar = (u) V.next();
            if (h(uVar)) {
                if (uVar.s()) {
                    uVar.n = true;
                    c(null, uVar, null);
                    V.remove();
                }
            } else {
                V.remove();
            }
        }
        com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2).f(I(), JSONFormatUtils.toJson(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object w(Context context, v vVar, u uVar, u uVar2) {
        if (com.xunmeng.pinduoduo.util.x.a(context) && vVar != null) {
            vVar.b(uVar2);
        }
        if (uVar.e) {
            l(uVar);
        }
        if (uVar2.n) {
            D(uVar2);
        }
        return uVar2;
    }
}
