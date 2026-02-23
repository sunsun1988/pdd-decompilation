package com.xunmeng.pinduoduo.chat.biz.mallPromotion;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class z implements b {
    public static com.android.efix.a l;
    private boolean A;
    private com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g s;
    private com.xunmeng.pinduoduo.deprecated.chat.b t;
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.e u;
    private c v;
    private f w;
    private MallChatViewModel x;
    private Context y;
    private boolean z;

    private void B() {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar;
        if (!com.android.efix.d.c(new Object[0], this, l, false, 4983).f1422a && (eVar = this.u) != null) {
            eVar.handleEvent(Event.obtain("move_down_live_room_position_update", null));
        }
    }

    private int C() {
        int i;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 4990);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.v != null) {
            if (n()) {
                i2 = this.v.f9561a;
            } else {
                i2 = 0;
            }
            i = i2 + 0;
        } else {
            i = 0;
        }
        if (this.w != null) {
            return i + (c() ? this.w.h() : 0);
        }
        return i;
    }

    private void D() {
        c cVar;
        if (!com.android.efix.d.c(new Object[0], this, l, false, 4992).f1422a && (cVar = this.v) != null) {
            cVar.g();
        }
    }

    private void E() {
        Context context;
        if (com.android.efix.d.c(new Object[0], this, l, false, 4993).f1422a || (context = this.y) == null) {
            return;
        }
        if (this.x == null) {
            this.x = (MallChatViewModel) m.b.a(context).g(aa.f9559a).g(ab.f9560a).b();
        }
        MallChatViewModel mallChatViewModel = this.x;
        if (mallChatViewModel != null) {
            mallChatViewModel.d(C());
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void d() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 4980).f1422a) {
            return;
        }
        this.z = true;
        D();
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void e() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 4981).f1422a) {
            return;
        }
        E();
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void f() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 4982).f1422a) {
            return;
        }
        B();
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void g() {
        this.z = false;
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void h(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 4984).f1422a) {
            return;
        }
        this.A = true;
        com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g gVar = this.s;
        if (gVar != null) {
            gVar.b(i);
        }
        com.xunmeng.pinduoduo.deprecated.chat.b bVar = this.t;
        if (bVar != null) {
            bVar.af(Event.obtain("msg_head_to_show_or_hide_top_tag", Boolean.valueOf(n())));
        }
        B();
        E();
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void i(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 4985).f1422a) {
            return;
        }
        this.A = false;
        com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g gVar = this.s;
        if (gVar != null) {
            gVar.b(i);
        }
        com.xunmeng.pinduoduo.deprecated.chat.b bVar = this.t;
        if (bVar != null) {
            bVar.af(Event.obtain("msg_head_to_show_or_hide_top_tag", Boolean.valueOf(n())));
        }
        B();
        E();
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void j(int i) {
        com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g gVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 4987).f1422a && (gVar = this.s) != null) {
            gVar.b(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void k() {
        com.xunmeng.pinduoduo.deprecated.chat.b bVar;
        if (!com.android.efix.d.c(new Object[0], this, l, false, 4988).f1422a && (bVar = this.t) != null) {
            bVar.af(Event.obtain("msg_head_to_show_or_hide_top_tag", Boolean.valueOf(n())));
        }
    }

    public int o(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, l, false, 4989);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ScreenUtil.dip2px(58.0f) + ScreenUtil.getStatusBarHeight(context) + C();
    }

    public void p() {
        c cVar;
        if (!com.android.efix.d.c(new Object[0], this, l, false, 4991).f1422a && (cVar = this.v) != null) {
            cVar.h();
        }
    }

    public void m(com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g gVar, com.xunmeng.pinduoduo.deprecated.chat.b bVar, com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar, Context context) {
        this.s = gVar;
        this.t = bVar;
        this.u = eVar;
        this.y = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel q(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ FragmentActivity r(Context context) {
        return (FragmentActivity) context;
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void a(c cVar) {
        this.v = cVar;
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public void b(f fVar) {
        this.w = fVar;
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.mallPromotion.b
    public boolean c() {
        return this.z;
    }

    public boolean n() {
        return this.A;
    }
}
