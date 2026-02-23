package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.g;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.r;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u extends com.xunmeng.pinduoduo.aop_defensor.o implements View.OnClickListener, com.xunmeng.pinduoduo.sku.l.a, GoodsNumberLayoutN.a, r.a {
    public static com.android.efix.a b;
    private final Activity L;
    private final View M;
    private final q N;
    private final com.xunmeng.pinduoduo.sku_checkout.d.d Q;
    private ICommonCallBack<JSONObject> R;
    private Context S;
    private u T;
    private View U;
    private View V;
    private t W;
    private r X;
    private RecyclerView Y;
    private d ab;
    private s ac;
    private TextView ad;
    private com.xunmeng.pinduoduo.sku.o aj;
    private int ak;
    private boolean al;
    private int am;
    private boolean an;
    public u c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    private void aA() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 13011).f1422a) {
            return;
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.M, "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.u.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                u.this.f = false;
                u.this.d = true;
                u.this.e = false;
            }
        });
        ofFloat2.start();
    }

    private void aB() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 13016).f1422a) {
            return;
        }
        this.M.startAnimation(AnimationUtils.loadAnimation(NewBaseApplication.getContext(), R.anim.pdd_res_0x7f01005f));
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.M, "translationY", 0.0f, ScreenUtil.getDisplayHeight());
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.u.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21403a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f21403a, false, 12927).f1422a) {
                    return;
                }
                u.this.d = false;
                u.this.f = false;
                if (com.xunmeng.pinduoduo.sku.n.o.a(u.this.getContext())) {
                    u.super.dismiss();
                }
            }
        });
        ofFloat2.start();
    }

    private boolean aC(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 13037);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.I(getContext()) && i == 1;
    }

    private View ao(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, b, false, 12965);
        if (c.f1422a) {
            return (View) c.b;
        }
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c051f, (ViewGroup) null);
    }

    private void ap() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12969).f1422a) {
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(19);
            window.setWindowAnimations(0);
            ViewGroup.LayoutParams layoutParams = this.M.getLayoutParams();
            layoutParams.width = ScreenUtil.getDisplayWidth(getContext());
            this.M.setLayoutParams(layoutParams);
            window.setGravity(80);
            window.setDimAmount(0.0f);
        }
        this.U = this.M.findViewById(R.id.pdd_res_0x7f091e1c);
        at();
        this.V = this.M.findViewById(R.id.pdd_res_0x7f091553);
        this.W = new t(this.M.findViewById(R.id.pdd_res_0x7f0904d0), this.N, this.L, this.al, this.an);
        au();
        this.X = new r(this.M.findViewById(R.id.pdd_res_0x7f0904b8), this, this, this.N, aC(this.ak), this.al, this.an);
        av();
        this.Y = (RecyclerView) this.M.findViewById(R.id.pdd_res_0x7f091328);
        aw();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cm() && this.al && this.an) {
            this.N.aj();
        }
        this.ac = new s((ViewGroup) this.M.findViewById(R.id.pdd_res_0x7f091eca), this.N, this.L);
        ax();
        this.ad = (TextView) findViewById(R.id.pdd_res_0x7f091b83);
        ay();
        az();
    }

    private void at() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12982).f1422a) {
            return;
        }
        float displayHeight = (ScreenUtil.getDisplayHeight(getContext()) - ScreenUtil.getStatusBarHeight(getContext())) - ScreenUtil.getNavBarHeight(getContext());
        View view = this.U;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.U.getLayoutParams();
            if (displayHeight > 0.0f) {
                layoutParams.height = (int) (displayHeight * 0.25f);
            }
            int i = this.am;
            if (i > 0) {
                layoutParams.height = i;
            }
        }
        com.xunmeng.pinduoduo.sku.n.b.a(this.U, this);
    }

    private void au() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12987).f1422a) {
            return;
        }
        this.W.k();
    }

    private void av() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12989).f1422a) {
            return;
        }
        this.X.f();
    }

    private void aw() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12991).f1422a) {
            return;
        }
        d dVar = new d(this.L, this);
        this.ab = dVar;
        dVar.f21374a = aC(this.ak);
        this.N.m(this.ab);
        RecyclerView recyclerView = this.Y;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.ab);
            this.Y.setLayoutManager(new LinearLayoutManager(getContext()));
        }
    }

    private void ax() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12995).f1422a) {
            return;
        }
        this.ac.e();
    }

    private void ay() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 13001).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.b.a(this.ad, this);
        this.N.t(this.ad);
    }

    private void az() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 13003).f1422a) {
            return;
        }
        this.aj = com.xunmeng.pinduoduo.sku.o.g(this.M).e(new KeyboardAwareLinearLayout.OnKeyboardChangedListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.v

            /* renamed from: a  reason: collision with root package name */
            private final u f21404a;

            @Override // com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout.OnKeyboardChangedListener
            public void onChanged(boolean z) {
                this.f21404a.I(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21404a = this;
            }
        });
    }

    public void B(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 13058).f1422a) {
            return;
        }
        this.N.B(i);
    }

    public void D(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 13060).f1422a) {
            return;
        }
        this.N.A(z);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void D_(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, b, false, 13088).f1422a) {
            return;
        }
        this.N.n(str, str2);
    }

    public void E(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 13062).f1422a) {
            return;
        }
        this.N.A(true);
        com.xunmeng.pinduoduo.popup.j.w().b("sku_multi_choose.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order/get_config/sku_multi_choose&lego_type=v8&rp=0").c("sku_multi_choose").e(this.N.F(i)).k(false).l().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.w
            private final u b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject) {
                this.b.H(jSONObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).v("JsSKUMultiChooseApi", new a(new a.InterfaceC0867a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.x
            private final u b;

            @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.a.InterfaceC0867a
            public void a(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
                this.b.G(bridgeRequest, iCommonCallBack);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        })).A(this.L);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public Window O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13082);
        if (c.f1422a) {
            return (Window) c.b;
        }
        return getWindow();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.r.a
    public void a(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, b, false, 13067).f1422a) {
            return;
        }
        this.N.O(str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void aG(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 13093).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.l.b.b(this, i);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void aH() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 13094).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.view.a.a(this);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public aa aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13089);
        if (c.f1422a) {
            return (aa) c.b;
        }
        return this.N.j();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ae(Boolean bool, boolean z, SkuItem... skuItemArr) {
        if (com.android.efix.d.c(new Object[]{bool, new Byte(z ? (byte) 1 : (byte) 0), skuItemArr}, this, b, false, 13071).f1422a) {
            return;
        }
        this.N.p(bool, skuItemArr);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String af(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, b, false, 13073);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.N.u(skuItem);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ag(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, b, false, 13077);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.N.v(skuItem);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ah(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
        if (com.android.efix.d.c(new Object[]{map, skuItem}, this, b, false, 13079).f1422a) {
            return;
        }
        this.N.s(map, skuItem);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String aq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13085);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.N.i();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ar() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13087);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.N.h();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13092);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.sku.l.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, b, false, 13006);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku.o oVar = this.aj;
        if (oVar != null && oVar.c && this.X.e(motionEvent) && this.W.q(motionEvent)) {
            com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.M);
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            Logger.e("MultiSkuWindow", e);
            return false;
        }
    }

    public void h(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 23191).f1422a) {
            return;
        }
        this.W.k();
        this.X.f();
        this.ab.notifyDataSetChanged();
        this.ac.d(z);
        this.N.t(this.ad);
    }

    public void i() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12972).f1422a) {
            return;
        }
        h(false);
    }

    public void j() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 12975).f1422a) {
            return;
        }
        this.X.f();
    }

    public void k(CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{charSequence}, this, b, false, 12977).f1422a) {
            return;
        }
        this.ac.f(charSequence);
        this.N.R(charSequence);
    }

    public void l(CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{charSequence}, this, b, false, 12980).f1422a) {
            return;
        }
        com.aimi.android.common.util.a.b(getOwnerActivity(), charSequence);
    }

    public void m() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 13020).f1422a && com.xunmeng.pinduoduo.sku.n.o.a(this.L) && !this.d && !this.e) {
            com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "打开一次选多款面板");
            this.e = true;
            show();
            aA();
            this.N.ad();
            com.xunmeng.pinduoduo.sku.o oVar = this.aj;
            if (oVar != null) {
                oVar.f();
            }
            this.X.d();
            this.W.p();
            EventTrackSafetyUtils.with(this.L).pageElSn(6664143).impr().track();
        }
    }

    public void n(JSONObject jSONObject) {
        int i;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 13023).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "打开新一次选多款面板");
        Activity activity = (Activity) this.S;
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.Q;
        int i2 = this.ak;
        if (this.al) {
            i = this.am;
        } else {
            i = -1;
        }
        u uVar = new u(activity, dVar, i2, i, false, false);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku_checkout.checkout.components.multiSku.i_6");
        this.T = uVar;
        uVar.c = this;
        try {
            uVar.B(this.N.y());
            this.T.D(this.N.z());
            this.T.A(this.R);
            this.T.o(jSONObject.getJSONObject("result"));
            this.T.i();
            this.T.m();
        } catch (Exception e) {
            Logger.e("MultiSkuWindow", e);
        }
    }

    public void o(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 13028).f1422a) {
            return;
        }
        this.N.Q(jSONObject);
        this.N.W(jSONObject);
        u uVar = this.c;
        if (uVar != null) {
            uVar.p(jSONObject);
            this.c.q(jSONObject);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 13064).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091e1c) {
            com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "点击空白区域关闭一次选多款面板");
            y();
        }
        if (id == R.id.pdd_res_0x7f091b83) {
            com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "点击确定按钮");
            this.N.Z();
            EventTrackSafetyUtils.with(this.L).pageElSn(6664145).click().track();
        }
    }

    public void p(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 13032).f1422a) {
            return;
        }
        this.N.Q(jSONObject);
    }

    public void q(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 13034).f1422a) {
            return;
        }
        this.N.W(jSONObject);
    }

    public int s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13041);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.N.x();
    }

    public List<g.a> t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13045);
        if (c.f1422a) {
            return (List) c.b;
        }
        return this.N.C();
    }

    public boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 13050);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.N.Y();
    }

    public void v(List<g.a> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, b, false, 13052).f1422a) {
            return;
        }
        this.N.D(list);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void w(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, b, false, 13090).f1422a) {
            return;
        }
        this.N.d(j);
        this.N.f();
    }

    public void x() {
        ICommonCallBack<JSONObject> iCommonCallBack;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 13053).f1422a && (iCommonCallBack = this.R) != null) {
            iCommonCallBack.invoke(0, this.N.E());
        }
    }

    public void y() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 13056).f1422a || this.f) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "关闭一次选多款面板");
        this.f = true;
        aB();
        this.N.ae();
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void z(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 13091).f1422a) {
            return;
        }
        if (this.N.k()) {
            ActivityToastUtil.showActivityToastWithWindow(this.L, getWindow(), ImString.format(R.string.app_sku_order_group_limit, Long.valueOf(this.N.l())));
        } else {
            ActivityToastUtil.showActivityToastWithWindow(this.L, getWindow(), ImString.format(R.string.app_sku_order_limit, Long.valueOf(this.N.l())));
        }
    }

    public void F(int i) {
        this.N.c = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "购物车点击再选一款");
        this.R = iCommonCallBack;
        this.S = bridgeRequest.getContext();
        if (this.N.X(bridgeRequest.getData())) {
            if (this.R != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cant_choose_more", true);
                    this.R.invoke(0, jSONObject);
                    return;
                } catch (Exception e) {
                    Logger.e("MultiSkuWindow", e);
                    return;
                }
            }
            return;
        }
        n(bridgeRequest.getData());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(JSONObject jSONObject) {
        try {
            int i = jSONObject.getInt("close_type");
            if (i == 0) {
                com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "购物车普通关闭");
                o(jSONObject.getJSONObject("result"));
            } else if (i == 1) {
                com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuWindow", "购物车点击确认按钮关闭");
                RouterService.getInstance().builder(this.L, jSONObject.getString(BaseFragment.EXTRA_KEY_PUSH_URL).replaceAll(",", "%2C").replaceAll(":", "%3A")).r();
            }
            D(false);
        } catch (Exception e) {
            Logger.e("MultiSkuWindow", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(boolean z) {
        int i;
        this.ac.c = z;
        int i2 = 8;
        if (this.ac.b) {
            s sVar = this.ac;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            sVar.g(i);
        }
        TextView textView = this.ad;
        if (!z) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        if (!z) {
            this.X.d();
            this.W.p();
        }
    }

    public GoodsNumberLayoutN r() {
        return this.X.b;
    }

    public u(Activity activity, com.xunmeng.pinduoduo.sku_checkout.d.d dVar, int i, int i2, boolean z, boolean z2) {
        super(activity, R.style.pdd_res_0x7f110261);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.d = false;
        this.e = false;
        this.f = false;
        this.ak = 0;
        this.al = false;
        this.am = 0;
        this.g = false;
        this.an = false;
        setOwnerActivity(activity);
        this.L = activity;
        this.Q = dVar;
        this.ak = i;
        this.am = i2;
        this.al = z;
        this.an = z2;
        this.N = new q(this, dVar, activity);
        View ao = ao(activity);
        this.M = ao;
        setContentView(ao);
        ap();
    }

    public void A(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.R = iCommonCallBack;
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void C(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public boolean K() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public View P() {
        return this.V;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public boolean ai() {
        return true;
    }
}
