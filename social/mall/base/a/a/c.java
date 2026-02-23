package com.xunmeng.pinduoduo.social.mall.base.a.a;

import android.content.Intent;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.MallFeedVideo;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.social.mall.base.a.b.b;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class c<T extends com.xunmeng.pinduoduo.social.mall.base.a.b.b> extends a<T> {
    public static final boolean r = com.xunmeng.pinduoduo.social.mall.c.a.p();

    /* renamed from: a  reason: collision with root package name */
    private final RouterService.a f22298a;
    private com.xunmeng.pinduoduo.social.mall.b.a b;
    public MallMoment s;

    /* JADX INFO: Access modifiers changed from: protected */
    public void u(View view) {
        v(view, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: c */
    public void d(T t) {
        this.s = t.g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.xunmeng.pinduoduo.social.mall.b.a t() {
        if (this.b == null) {
            this.b = new com.xunmeng.pinduoduo.social.mall.b.c();
        }
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v(View view, Map<String, String> map) {
        MallMoment mallMoment = this.s;
        if (mallMoment != null) {
            if (mallMoment.getType() == 508) {
                MallFeedVideo feedVideo = this.s.getFeedVideo();
                if (feedVideo != null && !TextUtils.isEmpty(feedVideo.getLinkUrl())) {
                    w(view, feedVideo.getLinkUrl(), map);
                }
            } else if (!TextUtils.isEmpty(this.s.getJumpUrl())) {
                w(view, this.s.getJumpUrl(), map);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void w(View view, String str, Map<String, String> map) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752U", "0");
        if (str != null && !TextUtils.isEmpty(str)) {
            if (map == null) {
                map = com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8542288).click().track();
            }
            com.xunmeng.pinduoduo.api_router.interfaces.d t = new com.xunmeng.pinduoduo.api_router.interfaces.d(view.getContext(), str).t(map);
            RouterService.a aVar = this.f22298a;
            if (aVar != null) {
                t.y(aVar);
            }
            RouterService.getInstance().go(t);
        }
    }

    public c(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        this.f22298a = new RouterService.a() { // from class: com.xunmeng.pinduoduo.social.mall.base.a.a.c.1
            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i, Intent intent) {
                if (c.r && c.this.o != null) {
                    c.this.o.b(c.this.s);
                }
            }
        };
        view.setOnClickListener(new q(this) { // from class: com.xunmeng.pinduoduo.social.mall.base.a.a.d
            private final c b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.u(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                r.a(this, view2);
            }
        });
    }
}
