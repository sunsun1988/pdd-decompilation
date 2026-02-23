package com.xunmeng.pinduoduo.review.h;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.review.entity.CommentPicture;
import com.xunmeng.pinduoduo.review.entity.CommentPicturesResponse;
import com.xunmeng.pinduoduo.review.h.f;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends a {
    private static volatile f t;
    private static Map<Long, f> u = new HashMap(5);
    public Map<String, Integer> k = new Hashtable();
    public String l;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.review.h.f$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends CMTCallback<CommentPicturesResponse> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f19876a;
        final /* synthetic */ Map b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ long[] g;
        final /* synthetic */ CMTCallback h;
        private long n = -1;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: j */
        public CommentPicturesResponse parseResponseString(String str) throws Throwable {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074EH\u0005\u0007%s", "0", str);
            CommentPicturesResponse commentPicturesResponse = (CommentPicturesResponse) super.parseResponseString(str);
            if (commentPicturesResponse != null) {
                if (commentPicturesResponse.getCursor() != null) {
                    Logger.logI("ReviewPictureModel", "response cursorPictures: " + commentPicturesResponse.getCursor(), "0");
                    f.this.l = commentPicturesResponse.getCursor();
                }
                List<Comment> data = commentPicturesResponse.getData();
                if (data != null) {
                    a.f(data, this.f19876a, this.b);
                }
                this.n = commentPicturesResponse.getReviewPictureNum();
            }
            return commentPicturesResponse;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            String s;
            Object[] objArr = new Object[1];
            if (exc == null) {
                s = com.pushsdk.a.d;
            } else {
                s = l.s(exc);
            }
            objArr[0] = s;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074F6\u0005\u0007%s", "0", objArr);
            super.onFailure(exc);
            CMTCallback cMTCallback = this.h;
            if (cMTCallback != null) {
                cMTCallback.onFailure(exc);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            String httpError2;
            Object[] objArr = new Object[1];
            if (httpError == null) {
                httpError2 = com.pushsdk.a.d;
            } else {
                httpError2 = httpError.toString();
            }
            objArr[0] = httpError2;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074F5\u0005\u0007%s", "0", objArr);
            super.onResponseError(i, httpError);
            CMTCallback cMTCallback = this.h;
            if (cMTCallback != null) {
                cMTCallback.onResponseError(i, httpError);
            }
        }

        AnonymousClass2(String str, Map map, String str2, int i, String str3, String str4, long[] jArr, CMTCallback cMTCallback) {
            this.f19876a = str;
            this.b = map;
            this.c = str2;
            this.d = i;
            this.e = str3;
            this.f = str4;
            this.g = jArr;
            this.h = cMTCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void l(CommentPicturesResponse commentPicturesResponse, String str, int i, String str2, String str3, final long[] jArr, final CMTCallback cMTCallback, final int i2) {
            if (commentPicturesResponse != null && commentPicturesResponse.getData() != null && !commentPicturesResponse.getData().isEmpty()) {
                l.I(f.this.k, str, Integer.valueOf(i));
            }
            final ArrayList arrayList = new ArrayList();
            if (commentPicturesResponse != null && commentPicturesResponse.getData() != null) {
                Iterator V = l.V(commentPicturesResponse.getData());
                while (V.hasNext()) {
                    arrayList.addAll(e.h((Comment) V.next(), null));
                }
                e x = e.x();
                x.v(str2 + str3, commentPicturesResponse.getData());
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "ReviewPictureModel#loadReviewPictures#onResponseSuccess$updateUi", new Runnable(this, jArr, cMTCallback, i2, arrayList) { // from class: com.xunmeng.pinduoduo.review.h.h

                /* renamed from: a  reason: collision with root package name */
                private final f.AnonymousClass2 f19878a;
                private final long[] b;
                private final CMTCallback c;
                private final int d;
                private final List e;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19878a.m(this.b, this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19878a = this;
                    this.b = jArr;
                    this.c = cMTCallback;
                    this.d = i2;
                    this.e = arrayList;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void m(long[] jArr, CMTCallback cMTCallback, int i, List list) {
            if (jArr != null && jArr.length > 0) {
                jArr[0] = this.n;
            }
            if (cMTCallback != null) {
                cMTCallback.onResponseSuccess(i, list);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: k */
        public void onResponseSuccess(final int i, final CommentPicturesResponse commentPicturesResponse) {
            if (com.xunmeng.pinduoduo.review.c.a.i()) {
                if (commentPicturesResponse != null && commentPicturesResponse.getData() != null && !commentPicturesResponse.getData().isEmpty()) {
                    l.I(f.this.k, this.c, Integer.valueOf(this.d));
                }
                ArrayList arrayList = new ArrayList();
                if (commentPicturesResponse != null && commentPicturesResponse.getData() != null) {
                    Iterator V = l.V(commentPicturesResponse.getData());
                    while (V.hasNext()) {
                        arrayList.addAll(e.h((Comment) V.next(), null));
                    }
                    e x = e.x();
                    x.v(this.e + this.f, commentPicturesResponse.getData());
                }
                long[] jArr = this.g;
                if (jArr != null && jArr.length > 0) {
                    jArr[0] = this.n;
                }
                CMTCallback cMTCallback = this.h;
                if (cMTCallback != null) {
                    cMTCallback.onResponseSuccess(i, arrayList);
                    return;
                }
                return;
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Goods;
            final String str = this.c;
            final int i2 = this.d;
            final String str2 = this.e;
            final String str3 = this.f;
            final long[] jArr2 = this.g;
            final CMTCallback cMTCallback2 = this.h;
            threadPool.computeTask(threadBiz, "ReviewPictureModel#loadReviewPictures#onResponseSuccess#handleResponse", new Runnable(this, commentPicturesResponse, str, i2, str2, str3, jArr2, cMTCallback2, i) { // from class: com.xunmeng.pinduoduo.review.h.g

                /* renamed from: a  reason: collision with root package name */
                private final f.AnonymousClass2 f19877a;
                private final CommentPicturesResponse b;
                private final String c;
                private final int d;
                private final String e;
                private final String f;
                private final long[] g;
                private final CMTCallback h;
                private final int i;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19877a.l(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19877a = this;
                    this.b = commentPicturesResponse;
                    this.c = str;
                    this.d = i2;
                    this.e = str2;
                    this.f = str3;
                    this.g = jArr2;
                    this.h = cMTCallback2;
                    this.i = i;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onEndCall() {
            super.onEndCall();
            CMTCallback cMTCallback = this.h;
            if (cMTCallback != null) {
                cMTCallback.onEndCall();
            }
        }
    }

    private int y(List<Comment> list) {
        int i = 0;
        if (list == null) {
            return 0;
        }
        Iterator V = l.V(new ArrayList(list));
        while (V.hasNext()) {
            Comment comment = (Comment) V.next();
            if (comment.hasPictures() || z(comment)) {
                i++;
            }
        }
        return i;
    }

    public void o(Object obj, CMTCallback<List<CommentPicture>> cMTCallback, long[] jArr, String str, String str2, Map<String, String> map) {
        int i;
        String str3;
        String str4 = (String) l.h(map, "sku_id");
        if (this.k.containsKey(str4)) {
            i = p.b((Integer) l.h(this.k, str4));
        } else {
            i = 1;
        }
        l.I(map, "enable_group_review", String.valueOf(1));
        l.I(map, "page", String.valueOf(i));
        if (!com.xunmeng.pinduoduo.review.video.a.c()) {
            str3 = "0";
        } else {
            str3 = "1";
        }
        l.I(map, "enable_video", str3);
        String str5 = e.x().o;
        Logger.logI("ReviewPictureModel", "loadReviewPictures cursorPictures: " + this.l + " cursorList: " + str5, "0");
        String str6 = this.l;
        if (str6 == null) {
            this.l = str5;
        } else if (str5 != null) {
            if (str6.compareTo(str5) < 0) {
                str5 = this.l;
            }
            this.l = str5;
        }
        if (this.l != null) {
            Logger.logI("ReviewPictureModel", "request cursorPictures: " + this.l, "0");
            l.I(map, "cursor", this.l);
        }
        int i2 = i + 1;
        HttpCall.get().method("get").url(com.xunmeng.pinduoduo.review.constants.a.q(com.xunmeng.pinduoduo.review.constants.a.e(str, map), this.e)).header(com.xunmeng.pinduoduo.aj.c.b()).tag(obj).callback(new AnonymousClass2(str, map, str4, i2, str2, str4, jArr, cMTCallback)).build().execute();
    }

    public static f m() {
        if (c.isEmpty()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074EO", "0");
            return v();
        }
        Long peek = c.peek();
        f fVar = (f) l.h(u, peek);
        if (fVar == null) {
            synchronized (e.class) {
                fVar = new f();
                l.I(u, peek, fVar);
            }
        }
        return fVar;
    }

    private static f v() {
        if (t == null) {
            synchronized (f.class) {
                if (t == null) {
                    t = new f();
                }
            }
        }
        return t;
    }

    private void w(String str, int i) {
        int i2;
        if (i % 10 == 0) {
            i2 = i / 10;
        } else {
            i2 = (i / 10) + 1;
        }
        l.I(this.k, str, Integer.valueOf(i2));
    }

    private void x(String str, int i) {
        l.I(this.k, str, Integer.valueOf((i / 10) + 1));
    }

    private boolean z(Comment comment) {
        if (comment.video == null && (comment.append == null || comment.append.video == null)) {
            return false;
        }
        return true;
    }

    public void n(Object obj, final Runnable runnable, final long[] jArr, String str, Map<String, String> map) {
        HashMap hashMap;
        if (map == null) {
            hashMap = new HashMap(8);
        } else {
            hashMap = new HashMap(map);
        }
        String str2 = "1";
        l.I(hashMap, "size", "1");
        l.I(hashMap, "page", "1");
        if (!com.xunmeng.pinduoduo.review.video.a.c()) {
            str2 = "0";
        }
        l.I(hashMap, "enable_video", str2);
        l.I(hashMap, "enable_group_review", String.valueOf(1));
        HttpCall.get().method("get").url(com.xunmeng.pinduoduo.review.constants.a.q(com.xunmeng.pinduoduo.review.constants.a.e(str, hashMap), this.e)).header(com.xunmeng.pinduoduo.aj.c.b()).tag(obj).callback(new CMTCallback<CommentPicturesResponse>() { // from class: com.xunmeng.pinduoduo.review.h.f.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public CommentPicturesResponse parseResponseString(String str3) throws Throwable {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074EN\u0005\u0007%s", "0", str3);
                return (CommentPicturesResponse) super.parseResponseString(str3);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, CommentPicturesResponse commentPicturesResponse) {
                long[] jArr2;
                if (commentPicturesResponse != null && (jArr2 = jArr) != null && jArr2.length > 0) {
                    jArr2[0] = commentPicturesResponse.getReviewPictureNum();
                }
                if (commentPicturesResponse != null && f.this.b != null) {
                    f.this.b.parseExtraParams(commentPicturesResponse.getExps());
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }).build().execute();
    }

    public int p(String str) {
        if (!this.k.containsKey(str)) {
            l.I(this.k, str, 1);
        }
        return p.b((Integer) l.h(this.k, str));
    }

    public void q() {
        this.k.clear();
    }

    private f() {
    }

    public List<CommentPicture> r(boolean z, String str, String str2, int[] iArr) {
        e x = e.x();
        List<Comment> r = x.r(str + str2);
        if (r != null && l.u(r) > 0) {
            w(str2, l.u(r));
            if (z) {
                g(r, str2);
            }
            return e.x().z(r, iArr);
        }
        return new ArrayList();
    }

    public void s(String str, String str2) {
        e x = e.x();
        x(str2, y(x.r(str + str2)));
    }
}
