package com.xunmeng.pinduoduo.lego.v8.component;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.router.Router;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends com.xunmeng.pinduoduo.lego.v8.component.a<FrameLayout> implements c.b {
    static a.b c = new a.b("legoview", 339);
    public FrameLayout b;
    private com.xunmeng.pinduoduo.lego.service.l f;
    private String g;
    private JSONObject i;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        public com.xunmeng.pinduoduo.lego.v8.component.a b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new r(cVar, node);
        }
    }

    private void j() {
        com.xunmeng.pinduoduo.lego.service.l lVar = this.f;
        if (lVar != null) {
            lVar.l();
            this.f = null;
        }
        this.b.removeAllViews();
    }

    private void l() {
        com.xunmeng.pinduoduo.lego.service.l lVar = this.f;
        if (lVar == null) {
            this.f = ((ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class)).ofBusiness(this.legoContext.bI(), ILegoModuleService.Biz.UNKNOWN, this.legoContext.cL());
            com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            if (this.i.has("rpMode")) {
                nVar.i(this.i.optBoolean("rpMode"));
            }
            if (this.i.has("autoMatch")) {
                nVar.b(this.i.optBoolean("autoMatch"));
            }
            if (this.i.has("businessId")) {
                nVar.g(this.i.optString("businessId"));
            }
            if (this.i.has("pageId")) {
                nVar.e(this.i.optString("pageId"));
            }
            this.f.c(nVar);
            this.f.d(((com.xunmeng.pinduoduo.lego.v8.core.g) this.legoContext.bl()).o());
            com.xunmeng.pinduoduo.lego.v8.g.d dVar = (com.xunmeng.pinduoduo.lego.v8.g.d) this.legoContext.bM();
            if (dVar != null) {
                if (dVar.g != null) {
                    for (Map.Entry<Integer, com.xunmeng.pinduoduo.lego.service.a> entry : dVar.g.entrySet()) {
                        this.f.a(com.xunmeng.pinduoduo.aop_defensor.p.b(entry.getKey()), entry.getValue());
                    }
                }
                if (dVar.i != null) {
                    for (Map.Entry<Integer, com.xunmeng.pinduoduo.lego.v8.g.b> entry2 : dVar.i.entrySet()) {
                        this.f.b(com.xunmeng.pinduoduo.aop_defensor.p.b(entry2.getKey()), entry2.getValue());
                    }
                }
            }
            this.f.k(new com.xunmeng.pinduoduo.lego.service.o() { // from class: com.xunmeng.pinduoduo.lego.v8.component.r.1
                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void b(View view) {
                    r.this.b.addView(view);
                }

                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void c(int i, String str, Exception exc) {
                }
            });
            this.f.e(this.g);
            this.f.g(this.i.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
            return;
        }
        lVar.i(this.i.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: e */
    public FrameLayout createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        FrameLayout frameLayout = new FrameLayout(cVar.bI());
        this.b = frameLayout;
        return frameLayout;
    }

    public r(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        cVar.bV(this);
        com.xunmeng.pinduoduo.lego.v8.utils.k.o(cVar, "LegoViewComponent");
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        super.applyAttribute(aVar, acVar);
        int[] f = acVar.f();
        int length = f.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            if (b != 42) {
                if (b == 296) {
                    this.i = aVar.eN;
                }
            } else {
                if (!TextUtils.equals(aVar.U, this.g)) {
                    j();
                }
                this.g = aVar.U;
            }
            z = true;
        }
        if (z) {
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void onComRemoved() {
        super.onComRemoved();
        this.legoContext.bW(this);
        j();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.c.b
    public void d() {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return c;
    }
}
