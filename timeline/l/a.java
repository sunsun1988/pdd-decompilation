package com.xunmeng.pinduoduo.timeline.l;

import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentStatus;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {
        public static d a(Comment comment) {
            int i = AnonymousClass1.f23467a[comment.getStatus().ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return new i();
                    }
                    return new f();
                }
                return new C0905a();
            }
            return new e();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    interface c {
        void a(boolean z, JSONObject jSONObject);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface d {
        void a(Moment moment, Comment comment, c cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.l.a$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f23467a;

        static {
            int[] iArr = new int[CommentStatus.values().length];
            f23467a = iArr;
            try {
                iArr[CommentStatus.RESPONSE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23467a[CommentStatus.NET_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23467a[CommentStatus.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23467a[CommentStatus.SENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23467a[CommentStatus.SUSPENDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23467a[CommentStatus.NORMAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23467a[CommentStatus.SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0905a implements d {
        @Override // com.xunmeng.pinduoduo.timeline.l.a.d
        public void a(Moment moment, Comment comment, c cVar) {
            ToastUtil.showCustomToast(ImString.get(R.string.moments_comment_delete_failed));
            if (cVar != null) {
                cVar.a(false, null);
            }
        }

        C0905a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class e implements d {
        @Override // com.xunmeng.pinduoduo.timeline.l.a.d
        public void a(Moment moment, Comment comment, c cVar) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_moments_comment_delete_success));
            aw.o(moment.getBroadcastSn(), comment.getNanoTime(), comment.getCommentSn());
            com.xunmeng.pinduoduo.social.common.comment.e.m(comment);
        }

        e() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class f implements d {
        @Override // com.xunmeng.pinduoduo.timeline.l.a.d
        public void a(Moment moment, Comment comment, c cVar) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_moments_comment_delete_success));
            boolean e = com.xunmeng.pinduoduo.social.common.comment.e.e(comment);
            PLog.logI("CommentDelete", "delete suspend request is " + e, "0");
            aw.o(moment.getBroadcastSn(), comment.getNanoTime(), comment.getCommentSn());
        }

        f() {
        }
    }
}
