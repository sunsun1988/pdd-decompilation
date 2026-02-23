package com.xunmeng.pinduoduo.effect.effect_ui.fragment;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.xunmeng.android_ui.util.g;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.effect.effect_ui.font.utils.EffectEventTrackUtils;
import com.xunmeng.pinduoduo.effect.effect_ui.fragment.view.ItemSelectorView;
import java.util.ArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EffectFontEditFragment extends PDDFragment {
    private static final String n = com.xunmeng.pinduoduo.effect.effect_ui.font.utils.b.a("FontEditFragment");
    private com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c o;
    private com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.a p;
    private com.xunmeng.pinduoduo.effect.effect_ui.fragment.b.a q;
    private Button r;
    private Button s;
    private EditText t;
    private RelativeLayout u;
    private ItemSelectorView v;
    private g z;
    private boolean w = true;
    private boolean x = false;
    private String y = "unknown";
    private int A = -1;

    private void B() {
        if (this.z == null && getActivity() != null) {
            this.A = getActivity().getWindow().getAttributes().softInputMode;
            g gVar = new g(getActivity());
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.android_ui.util.KeyboardMonitor");
            this.z = gVar;
            getActivity().getWindow().setSoftInputMode(16);
            this.z.c();
            this.z.f2281a = new g.a() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.fragment.EffectFontEditFragment.2
                @Override // com.xunmeng.android_ui.util.g.a
                public void onKeyboardShowingStatusChanged(boolean z) {
                    o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                    String str = EffectFontEditFragment.n;
                    LOG.e(str, "onKeyboardShowingStatusChanged() called with: showing = [" + z + "]");
                    if (!z) {
                        EffectFontEditFragment.this.F();
                    }
                }
            };
        }
    }

    private void C(int i) {
        this.t.setTextColor(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(String str) {
        this.t.setText(str);
    }

    private void E() {
        if (this.o == null) {
            this.o = new com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        if (this.x) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().j(n, "click cancel twice in one edit");
            return;
        }
        this.x = true;
        if (this.q != null) {
            com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.b bVar = new com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.b();
            String obj = this.t.getText().toString();
            E();
            this.o.b(obj);
            this.o.d(this.v.getSelectedColor());
            int i = 0;
            if (!TextUtils.isEmpty(obj) && this.p.d() && l.d(this.p.b(), 0) > 0.0f) {
                bVar.d(G(this.o));
            }
            bVar.b(this.o);
            EffectEventTrackUtils e = new EffectEventTrackUtils(getContext()).a(6307588).d(70106).e("text_edit_confirm");
            if (!TextUtils.isEmpty(obj)) {
                i = l.m(obj);
            }
            e.b("text_num", i).c(EffectEventTrackUtils.EffectEventTrackOp.CLICK).f();
            this.q.c(bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Bitmap G(com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c r18) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.effect.effect_ui.fragment.EffectFontEditFragment.G(com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c):android.graphics.Bitmap");
    }

    private void H() {
        int i;
        int i2;
        g gVar = this.z;
        if (gVar != null) {
            gVar.dismiss();
            this.z = null;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                i = activity.getWindow().getAttributes().softInputMode;
            } else {
                i = -1;
            }
            if (activity != null && (i2 = this.A) != -1 && i != i2) {
                activity.getWindow().setSoftInputMode(i);
            }
        }
    }

    public void c(com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c cVar) {
        this.o = cVar;
        if (cVar == null) {
            com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.a aVar = this.p;
            if (aVar != null && !aVar.a().isEmpty()) {
                C(p.b((Integer) l.z(this.p.a(), 0)));
                this.v.setSelectedColor(p.b((Integer) l.z(this.p.a(), 0)));
            } else {
                C(-1);
            }
            D(com.pushsdk.a.d);
        } else {
            C(cVar.c());
            D(this.o.a());
            this.v.setSelectedColor(this.o.c());
        }
        this.x = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        if (this.q != null) {
            new EffectEventTrackUtils(getContext()).a(6307587).d(70106).e("text_edit_cancel").c(EffectEventTrackUtils.EffectEventTrackOp.CLICK).f();
            this.q.d();
        }
    }

    public static EffectFontEditFragment a(String str, com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.a aVar, com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c cVar, com.xunmeng.pinduoduo.effect.effect_ui.fragment.b.a aVar2) {
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = n;
        LOG.e(str2, "newInstance() called with: effectFontEditConfiguration = [" + aVar + "], fontInfo = [" + cVar + "]");
        Bundle bundle = new Bundle();
        if (aVar == null) {
            aVar = new com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.a();
        }
        bundle.putString("font_edit_configuration", JSONFormatUtils.toJson(aVar));
        if (cVar != null) {
            bundle.putString("font_edit_info", JSONFormatUtils.toJson(cVar));
        }
        bundle.putString("biz_type", str);
        EffectFontEditFragment effectFontEditFragment = new EffectFontEditFragment();
        effectFontEditFragment.b(aVar2);
        effectFontEditFragment.setArguments(bundle);
        return effectFontEditFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i) {
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str = n;
        LOG.e(str, "onColorSelected() called with: item = [" + i + "]");
        if (this.o == null) {
            this.o = new com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c();
        }
        C(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str = n;
        LOG.e(str, "initView() called with: inflater = [" + layoutInflater + "], container = [" + viewGroup + "], savedInstanceState = [" + bundle + "]");
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0907, viewGroup, false);
        this.r = (Button) inflate.findViewById(R.id.pdd_res_0x7f090067);
        this.u = (RelativeLayout) inflate.findViewById(R.id.pdd_res_0x7f0905f3);
        this.s = (Button) inflate.findViewById(R.id.pdd_res_0x7f09051f);
        this.t = (EditText) inflate.findViewById(R.id.pdd_res_0x7f0907b4);
        this.v = (ItemSelectorView) inflate.findViewById(R.id.pdd_res_0x7f0904f8);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.fragment.a

            /* renamed from: a  reason: collision with root package name */
            private final EffectFontEditFragment f14456a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14456a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14456a = this;
            }
        });
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.fragment.b

            /* renamed from: a  reason: collision with root package name */
            private final EffectFontEditFragment f14460a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14460a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14460a = this;
            }
        });
        this.t.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.fragment.EffectFontEditFragment.1
            private String b;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String obj = editable.toString();
                int selectionStart = EffectFontEditFragment.this.t.getSelectionStart();
                if (EffectFontEditFragment.this.p != null && l.m(obj) > EffectFontEditFragment.this.p.f()) {
                    com.xunmeng.effect_core_api.foundation.d.a().LOG().j(EffectFontEditFragment.n, "length exceed limit");
                    int i = 0;
                    if (selectionStart >= EffectFontEditFragment.this.p.f()) {
                        EffectFontEditFragment.this.D(i.b(obj, 0, EffectFontEditFragment.this.p.f()));
                        EffectFontEditFragment.this.t.setSelection(EffectFontEditFragment.this.p.f());
                    } else {
                        if (!TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(obj)) {
                            i = l.m(obj) - l.m(this.b);
                        }
                        EffectFontEditFragment.this.D(this.b);
                        EffectFontEditFragment.this.t.setSelection(selectionStart - i);
                    }
                    if (EffectFontEditFragment.this.q != null) {
                        EffectFontEditFragment.this.q.e(EffectFontEditFragment.this.p.f());
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.b = charSequence.toString();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        this.v.a(new com.xunmeng.pinduoduo.effect.effect_ui.fragment.b.b(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.fragment.c
            private final EffectFontEditFragment b;

            @Override // com.xunmeng.pinduoduo.effect.effect_ui.fragment.b.b
            public void a(int i) {
                this.b.e(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.u.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.fragment.d

            /* renamed from: a  reason: collision with root package name */
            private final EffectFontEditFragment f14461a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14461a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14461a = this;
            }
        });
        B();
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        H();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            H();
        } else {
            B();
        }
        if (z) {
            v.a(getContext(), this.t);
            return;
        }
        this.t.requestFocus();
        String obj = this.t.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            this.t.setSelection(l.m(obj));
        }
        v.b(getContext(), this.t);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str = n;
        LOG.e(str, "onViewCreated() called with: view = [" + view + "], savedInstanceState = [" + bundle + "]");
        if (this.w) {
            this.w = false;
            if (getArguments() != null) {
                String string = getArguments().getString("font_edit_configuration");
                if (!TextUtils.isEmpty(string)) {
                    this.p = (com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.a) JSONFormatUtils.fromJson(string, com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.a.class);
                }
                String string2 = getArguments().getString("biz_type");
                if (!TextUtils.isEmpty(string2)) {
                    this.y = string2;
                }
                String string3 = getArguments().getString("font_edit_info");
                if (!TextUtils.isEmpty(string3)) {
                    this.o = (com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c) JSONFormatUtils.fromJson(string3, com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c.class);
                }
            }
        }
        com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.a aVar = this.p;
        if (aVar != null) {
            ArrayList<Integer> a2 = aVar.a();
            if (l.v(a2) != 0) {
                this.v.setColorList(a2);
                this.v.setSelectedColor(p.b((Integer) l.z(a2, 0)));
            }
        }
        com.xunmeng.pinduoduo.effect.effect_ui.fragment.c.c cVar = this.o;
        if (cVar != null) {
            this.v.setSelectedColor(cVar.c());
            this.t.setText(this.o.a());
            this.t.setSelection(l.m(this.o.a()));
            this.t.setTextColor(this.o.c());
        } else {
            this.t.setText(com.pushsdk.a.d);
            this.t.setTextColor(this.v.getSelectedColor());
        }
        v.b(getContext(), this.t);
    }

    public void b(com.xunmeng.pinduoduo.effect.effect_ui.fragment.b.a aVar) {
        this.q = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        F();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        F();
    }
}
