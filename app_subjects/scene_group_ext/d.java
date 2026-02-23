package com.xunmeng.pinduoduo.app_subjects.scene_group_ext;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ImageView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_subjects.a.a_1;
import com.xunmeng.pinduoduo.app_subjects.entity.SkinConfig;
import com.xunmeng.pinduoduo.app_subjects.search.SubjectsViewPager;
import com.xunmeng.pinduoduo.app_subjects.tab_view.SubjectsTabView;
import com.xunmeng.pinduoduo.app_subjects.ui.cache.PlaceHolderFragment;
import com.xunmeng.pinduoduo.app_subjects.ui.fragment.SubjectsExtFragment;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements View.OnClickListener {
    private final String B;

    /* renamed from: a  reason: collision with root package name */
    protected ImageView f7939a;
    protected com.xunmeng.pinduoduo.app_subjects.general.c b;
    protected ViewGroup c;
    protected SubjectsViewPager d;
    protected View e;
    protected SubjectsTabView f;
    protected SubjectsExtFragment g;
    protected com.xunmeng.pinduoduo.app_subjects.entity.c i;
    protected a_1 j;
    protected int h = 0;
    private boolean C = false;
    private Map<Integer, String> D = new HashMap();

    private void F(SkinConfig skinConfig) {
        if (skinConfig != null) {
            PLog.logI("PddHome.SceneGroupUIController", "onSkinChanged, config = " + skinConfig.toString(), "0");
            this.f7939a.setImageDrawable(new ColorDrawable(I(skinConfig.bg_color, -1)));
            if (!TextUtils.isEmpty(skinConfig.bg_url)) {
                GlideUtils.with(this.f7939a.getContext()).load(skinConfig.bg_url).into(this.f7939a);
            }
        } else if (this.i != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ib", "0");
            this.f7939a.setImageDrawable(new ColorDrawable(I(this.i.d, -1)));
            if (!TextUtils.isEmpty(this.i.f7917a)) {
                GlideUtils.with(this.f7939a.getContext()).load(this.i.f7917a).into(this.f7939a);
            }
        }
        this.f.e(skinConfig);
    }

    private int G() {
        List<com.xunmeng.pinduoduo.app_subjects.entity.b> h = this.i.h();
        if (h == null) {
            return 0;
        }
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < l.u(h); i3++) {
            com.xunmeng.pinduoduo.app_subjects.entity.b bVar = (com.xunmeng.pinduoduo.app_subjects.entity.b) l.y(h, i3);
            if (bVar != null) {
                i = Math.max(i, bVar.e);
                i2 = Math.min(i2, bVar.e);
            }
        }
        return ScreenUtil.dip2px(i - i2);
    }

    public void l(int i) {
        try {
            Fragment findFragmentByTag = this.g.getChildFragmentManager().findFragmentByTag(m(this.i.c));
            if (findFragmentByTag instanceof PlaceHolderFragment) {
                ((PlaceHolderFragment) findFragmentByTag).b(i);
            }
        } catch (Exception unused) {
        }
    }

    public String m(long j) {
        int e = this.b.e(j);
        if (e == -1) {
            e = (int) this.b.getItemId(0);
        }
        return (String) l.h(this.D, Integer.valueOf(e));
    }

    public BaseFragment n(int i) {
        List<com.xunmeng.pinduoduo.app_subjects.entity.b> h;
        com.xunmeng.pinduoduo.app_subjects.entity.c cVar = this.i;
        if (cVar != null && (h = cVar.h()) != null && i >= 0 && l.u(h) > i && l.y(h, i) != null) {
            Fragment findFragmentByTag = this.g.getChildFragmentManager().findFragmentByTag(m(((com.xunmeng.pinduoduo.app_subjects.entity.b) l.y(h, i)).f7916a));
            if (findFragmentByTag instanceof BaseFragment) {
                return (BaseFragment) findFragmentByTag;
            }
        }
        return null;
    }

    public BaseFragment o() {
        SubjectsViewPager subjectsViewPager = this.d;
        if (subjectsViewPager != null) {
            return n(subjectsViewPager.getCurrentItem());
        }
        return null;
    }

    public void p() {
        if (this.g.isAdded() && this.e != null) {
            if (this.g.getActivity() != null) {
                View decorView = this.g.getActivity().getWindow().getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
            }
            this.e.setPadding(0, 0, 0, 0);
            if (Build.VERSION.SDK_INT >= 20) {
                this.e.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group_ext.d.1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return windowInsets.consumeSystemWindowInsets();
                    }
                });
            }
            this.d.setFitsSystemWindows(true);
        }
    }

    public void q(int i, boolean z) {
        com.xunmeng.pinduoduo.app_subjects.d.d.a(this.g, i, z);
    }

    public Fragment r(int i) {
        int c = this.b.c(i);
        if (c < 0) {
            PLog.logE("PddHome.SceneGroupUIController", "invalid tab index of " + i, "0");
            return null;
        }
        BaseFragment d = this.b.d(c, this.g);
        if (com.xunmeng.pinduoduo.app_subjects.d.a.a()) {
            BaseFragment n = n(this.f.getPrePosition());
            if (d != null && n != null) {
                c cVar = new c(d);
                PLog.logI("PddHome.SceneGroupUIController", "set refer page context: " + n.getPageContext(), "0");
                cVar.a(n.getPageContext());
                d.setPageContextDelegate(cVar);
            }
        }
        l.I(this.D, Integer.valueOf(i), com.xunmeng.pinduoduo.fragment.a.w(this.d.getId(), i));
        return d;
    }

    public void s(com.xunmeng.pinduoduo.app_subjects.entity.c cVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072hW", "0");
        this.i = cVar;
        this.f.c(cVar, 0);
        this.b.a(cVar, this.j, this.B);
    }

    public void t(com.xunmeng.pinduoduo.app_subjects.entity.c cVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072hX", "0");
        this.i = cVar;
        int dip2px = ScreenUtil.dip2px(cVar.b);
        int dip2px2 = ScreenUtil.dip2px(cVar.e);
        this.f.getLayoutParams().height = G() + dip2px;
        this.f.setPadding(0, 0, 0, dip2px2);
        this.f7939a.getLayoutParams().height = dip2px;
        int H = H(cVar);
        if (cVar.c == -1 && AbTest.instance().isFlowControl("ab_subjects_no_default_tab_5630", false)) {
            this.C = true;
        } else {
            this.b.b(cVar);
            if (H < 0) {
                H = 0;
            }
        }
        this.f.c(cVar, H);
        this.f.setVisibility(0);
        F(this.f.j(H));
    }

    public void u(int i) {
        if (this.C) {
            this.b.b(this.i);
            this.C = false;
        }
        F(this.f.j(i));
    }

    public void v() {
        ImageView imageView = this.f7939a;
        if (imageView != null && this.f != null) {
            l.U(imageView, 0);
            this.f.setVisibility(0);
        }
    }

    public void w() {
        ImageView imageView = this.f7939a;
        if (imageView != null && this.f != null) {
            l.U(imageView, 8);
            this.f.setVisibility(8);
        }
    }

    public void x(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        SubjectsTabView subjectsTabView = this.f;
        if (subjectsTabView != null) {
            subjectsTabView.d(jSONObject, iCommonCallBack);
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    public void y(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        if (this.f != null && this.i != null) {
            long optLong = jSONObject.optLong("tab_id", -1L);
            List<com.xunmeng.pinduoduo.app_subjects.entity.b> h = this.i.h();
            int i = -1;
            int i2 = 0;
            while (true) {
                if (i2 >= l.u(h)) {
                    break;
                } else if (((com.xunmeng.pinduoduo.app_subjects.entity.b) l.y(h, i2)).f7916a == optLong) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
            this.f.i(i, iCommonCallBack);
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }

    public int z() {
        return this.d.getCurrentItem();
    }

    public d(SubjectsExtFragment subjectsExtFragment, a_1 a_1Var, String str) {
        this.g = subjectsExtFragment;
        this.j = a_1Var;
        this.B = str;
    }

    private View E(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c074e, viewGroup, false);
        this.e = inflate;
        this.f7939a = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f091616);
        this.c = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f0902a7);
        SubjectsTabView subjectsTabView = (SubjectsTabView) inflate.findViewById(R.id.pdd_res_0x7f091615);
        this.f = subjectsTabView;
        subjectsTabView.f(this.g);
        SubjectsViewPager subjectsViewPager = (SubjectsViewPager) inflate.findViewById(R.id.pdd_res_0x7f091127);
        this.d = subjectsViewPager;
        this.g.c(subjectsViewPager);
        com.xunmeng.pinduoduo.app_subjects.general.c cVar = new com.xunmeng.pinduoduo.app_subjects.general.c(this.g.getChildFragmentManager(), this.d);
        this.b = cVar;
        this.g.d(cVar);
        this.d.setAdapter(this.b);
        this.d.addOnPageChangeListener(this.g);
        this.d.setDisAllowScroll(true);
        this.f.h(this.d);
        return inflate;
    }

    private int H(com.xunmeng.pinduoduo.app_subjects.entity.c cVar) {
        List<com.xunmeng.pinduoduo.app_subjects.entity.b> h = cVar.h();
        if (h == null) {
            return -1;
        }
        for (int i = 0; i < l.u(h); i++) {
            if (((com.xunmeng.pinduoduo.app_subjects.entity.b) l.y(h, i)).f7916a == cVar.c) {
                PLog.logI("PddHome.SceneGroupUIController", "getDefaultSelectedTabIndex: " + i, "0");
                return i;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072is", "0");
        return -1;
    }

    private int I(String str, int i) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View E = E(layoutInflater, viewGroup);
        this.e = E;
        return E;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public com.xunmeng.pinduoduo.interfaces.l A() {
        return null;
    }
}
