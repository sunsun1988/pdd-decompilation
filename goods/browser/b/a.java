package com.xunmeng.pinduoduo.goods.browser.b;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.goods.helper.IPicShareHelper;
import com.xunmeng.pinduoduo.goods.helper.g;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.share.r;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements d {
    private String B;
    private boolean C;
    private com.xunmeng.pinduoduo.goods.browser.d.a s;
    private PhotoBrowserConfig v;
    private int w;
    private com.xunmeng.pinduoduo.goods.browser.c.a x;
    private IPicShareHelper z;
    private List<PhotoBrowserItemConfig> t = new LinkedList();
    private boolean u = true;
    private g y = new g();
    private List<r> A = new ArrayList();
    private List<String> D = new ArrayList();
    private List<Boolean> E = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void r(PhotoBrowserConfig photoBrowserConfig) {
        int i;
        photoBrowserConfig.setEnablePagerLoop(false);
        if (this.u) {
            i = this.w;
        } else {
            i = this.w - 1;
        }
        photoBrowserConfig.setDefaultDataIndex(i);
        photoBrowserConfig.setDataList(this.t);
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public void a(Context context, PhotoBrowserConfig photoBrowserConfig, ForwardProps forwardProps) {
        this.v = photoBrowserConfig;
        this.x = new com.xunmeng.pinduoduo.goods.browser.c.a();
        f.c(forwardProps).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.goods.browser.b.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.q((ForwardProps) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        f.c(this.v).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.goods.browser.b.c
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.r((PhotoBrowserConfig) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        F(context);
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public void b(int i) {
        if (this.u) {
            if (i == 0) {
                this.w = l.u(this.t) - 2;
                return;
            } else if (i == l.u(this.t) - 1) {
                this.w = 1;
                return;
            } else {
                this.w = i;
                return;
            }
        }
        this.w = i + 1;
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public int d() {
        if (this.u) {
            return l.u(this.t) - 2;
        }
        return l.u(this.t);
    }

    public String f() {
        return this.x.f15701a;
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public String h() {
        int i;
        PhotoBrowserItemConfig photoBrowserItemConfig;
        if (this.u) {
            i = this.w;
        } else {
            i = this.w - 1;
        }
        if (i >= l.u(this.t) || (photoBrowserItemConfig = (PhotoBrowserItemConfig) l.y(this.t, i)) == null) {
            return com.pushsdk.a.d;
        }
        return photoBrowserItemConfig.getImgUrl();
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public com.xunmeng.pinduoduo.api_review.entity.d i() {
        return this.x.b;
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public String j() {
        return this.x.e();
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public void k(int i) {
        int i2;
        if (!this.C) {
            this.s.m();
            return;
        }
        if (this.u) {
            i2 = this.w;
        } else {
            i2 = this.w - 1;
        }
        if (i2 >= 0 && i2 < l.u(this.A)) {
            r rVar = (r) l.y(this.A, i2);
            if (rVar != null && rVar.d) {
                this.s.n();
                this.y.l(rVar.f16185a).p(rVar.c).o(rVar.b);
                return;
            }
            this.s.m();
        }
    }

    public IPicShareHelper l() {
        if (this.z == null) {
            this.z = (IPicShareHelper) Router.build("goods_pic_share_helper").getGlobalService(IPicShareHelper.class);
        }
        return this.z;
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public boolean m() {
        if (this.C && p.g((Boolean) l.y(this.E, this.w - 1))) {
            return true;
        }
        return false;
    }

    public String o() {
        return this.x.f();
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public m p() {
        return this.x.c;
    }

    public a(com.xunmeng.pinduoduo.goods.browser.d.a aVar) {
        this.s = aVar;
    }

    private void F(Context context) {
        int i;
        if (TextUtils.isEmpty(o())) {
            this.C = false;
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(4693063).h("page_sn", "10014").h("goods_id", j()).o().p();
        this.C = true;
        this.y.j(f());
        g gVar = this.y;
        if (TextUtils.equals(this.B, "TYPE_SOURCE_DECORATION")) {
            i = 6;
        } else {
            i = 5;
        }
        gVar.n(i);
        this.y.k(o());
        this.y.m(j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063 A[LOOP:0: B:18:0x005d->B:20:0x0063, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.aimi.android.common.entity.ForwardProps r7) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.browser.b.a.q(com.aimi.android.common.entity.ForwardProps):void");
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public void n(Context context) {
        l().doShare(context, this.y);
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public int c() {
        return this.w;
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public boolean e() {
        return this.u;
    }

    @Override // com.xunmeng.pinduoduo.goods.browser.b.d
    public List<String> g() {
        return this.D;
    }
}
