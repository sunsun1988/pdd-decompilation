package com.xunmeng.pinduoduo.wallet.common.widget;

import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.widget.CustomDialogFragment;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CustomDialogFragment extends DialogFragment {
    private Map<Integer, a> c = null;
    private b d = null;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        boolean a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void a(View view);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public int f25667a;
        public Map<Integer, a> b;
        public boolean c;
        public b d;

        public c e(int i, a aVar) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, Integer.valueOf(i), aVar);
            return this;
        }

        public c(int i) {
            this.f25667a = i;
        }

        public CustomDialogFragment h() {
            return CustomDialogFragment.a(this);
        }

        public c f(boolean z) {
            this.c = z;
            return this;
        }

        public c g(b bVar) {
            this.d = bVar;
            return this;
        }
    }

    public static CustomDialogFragment a(c cVar) {
        CustomDialogFragment customDialogFragment = new CustomDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("extra_layout_id", cVar.f25667a);
        bundle.putBoolean("extra_is_transparent", cVar.c);
        customDialogFragment.setArguments(bundle);
        customDialogFragment.c = cVar.b;
        customDialogFragment.d = cVar.d;
        return customDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(a aVar, View view) {
        if (aVar.a() && isAdded() && getFragmentManager() != null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.pdd_res_0x7f110296);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getInt("extra_layout_id", 0) != 0) {
            getDialog().requestWindowFeature(1);
            Window window = getDialog().getWindow();
            if (window != null && arguments.getBoolean("extra_is_transparent")) {
                window.setBackgroundDrawableResource(R.color.pdd_res_0x7f060089);
            }
            getDialog().setCanceledOnTouchOutside(false);
            return layoutInflater.inflate(arguments.getInt("extra_layout_id"), viewGroup, false);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075It", "0");
        WalletMarmot.d(WalletMarmot.MarmotError.CUSTOM_FRAGMENT_ILLEGAL).l();
        if (isAdded() && getFragmentManager() != null) {
            dismissAllowingStateLoss();
            return null;
        }
        return null;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setCancelable(false);
        Map<Integer, a> map = this.c;
        if (map != null) {
            for (Integer num : map.keySet()) {
                int b2 = p.b(num);
                final a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.c, Integer.valueOf(b2));
                View findViewById = view.findViewById(b2);
                if (findViewById != null && aVar != null) {
                    findViewById.setOnClickListener(new View.OnClickListener(this, aVar) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.a

                        /* renamed from: a  reason: collision with root package name */
                        private final CustomDialogFragment f25672a;
                        private final CustomDialogFragment.a b;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            this.f25672a.b(this.b, view2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25672a = this;
                            this.b = aVar;
                        }
                    });
                }
            }
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(view);
        }
    }
}
