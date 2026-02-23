package com.xunmeng.pinduoduo.wallet.common.fingerprint;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.c;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class FingerprintAuthenticateDialogFragment extends DialogFragment implements View.OnClickListener {
    private TextView j;
    private TextView k;
    private TextView l;
    private View m;
    private View n;
    private TextView o;
    private String p;
    private String q;
    private String r;
    private String s;
    private View.OnClickListener t;
    private View.OnClickListener u;
    private View.OnClickListener v;
    private boolean w;
    private c.InterfaceC0936c x;
    private View y;
    private int z = 0;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        private boolean g;
        private String h;
        private String i;
        private View.OnClickListener j;
        private int k;

        public FingerprintAuthenticateDialogFragment f() {
            FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment = new FingerprintAuthenticateDialogFragment();
            fingerprintAuthenticateDialogFragment.p = this.h;
            fingerprintAuthenticateDialogFragment.q = this.i;
            fingerprintAuthenticateDialogFragment.w = this.g;
            fingerprintAuthenticateDialogFragment.v = this.j;
            fingerprintAuthenticateDialogFragment.z = this.k;
            return fingerprintAuthenticateDialogFragment;
        }

        private a() {
            this.k = 0;
        }

        public a a(String str) {
            this.h = str;
            return this;
        }

        public a b(String str) {
            this.i = str;
            return this;
        }

        public a c(boolean z) {
            this.g = z;
            return this;
        }

        public a d(int i) {
            this.k = i;
            return this;
        }

        public a e(View.OnClickListener onClickListener) {
            this.j = onClickListener;
            return this;
        }
    }

    public static a d() {
        return new a();
    }

    public void b(String str) {
        int i;
        this.p = str;
        l.O(this.j, str);
        TextView textView = this.j;
        if (!TextUtils.isEmpty(this.p)) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void c(String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2) {
        this.r = str2;
        this.t = onClickListener2;
        this.s = str;
        this.u = onClickListener;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.j.getLayoutParams();
        if (!TextUtils.isEmpty(this.r) && !TextUtils.isEmpty(this.s)) {
            l.O(this.l, this.r);
            l.O(this.k, this.s);
            l.T(this.n, 0);
            l.T(this.m, 0);
            this.o.setVisibility(8);
            if (layoutParams != null) {
                layoutParams.topMargin = ScreenUtil.dip2px(18.0f);
                this.j.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        l.T(this.n, 8);
        l.T(this.m, 8);
        this.o.setVisibility(0);
        if (layoutParams != null) {
            layoutParams.topMargin = ScreenUtil.dip2px(22.0f);
            this.j.setLayoutParams(layoutParams);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075G0", "0");
        super.onDestroy();
        c.InterfaceC0936c interfaceC0936c = this.x;
        if (interfaceC0936c != null) {
            interfaceC0936c.f();
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075FZ", "0");
        super.onDismiss(dialogInterface);
        c.InterfaceC0936c interfaceC0936c = this.x;
        if (interfaceC0936c != null) {
            interfaceC0936c.e();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075FY", "0");
        super.onPause();
        c.InterfaceC0936c interfaceC0936c = this.x;
        if (interfaceC0936c != null) {
            interfaceC0936c.e();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075FX", "0");
        super.onResume();
        c.InterfaceC0936c interfaceC0936c = this.x;
        if (interfaceC0936c != null) {
            interfaceC0936c.c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Window window;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090382) {
            if (isAdded() && getFragmentManager() != null) {
                dismissAllowingStateLoss();
            }
            View.OnClickListener onClickListener = this.t;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } else if (id == R.id.pdd_res_0x7f090384) {
            if (isAdded() && getFragmentManager() != null) {
                dismissAllowingStateLoss();
            }
            View.OnClickListener onClickListener2 = this.u;
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
            }
        } else if (id == R.id.pdd_res_0x7f090969) {
            if (isAdded() && getFragmentManager() != null) {
                dismissAllowingStateLoss();
            }
            View.OnClickListener onClickListener3 = this.v;
            if (onClickListener3 != null) {
                onClickListener3.onClick(view);
            }
        } else if (id == R.id.pdd_res_0x7f090a86) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075G2", "0");
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            Context context = getContext();
            if (context != null && window != null) {
                ActivityToastUtil.showActivityToastWithWindow(context, window, (int) R.string.wallet_common_finger_dialog_toast);
            }
            if (this.z != 0) {
                ITracker.event().with(context).click().pageElSn(this.z).track();
            }
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.pdd_res_0x7f110296);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        Window window = getDialog().getWindow();
        if (window != null && this.w) {
            window.setBackgroundDrawableResource(R.color.pdd_res_0x7f060089);
        }
        getDialog().setCanceledOnTouchOutside(false);
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c0913, viewGroup, false);
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setCancelable(false);
        this.j = (TextView) view.findViewById(R.id.tv_title);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f090382);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f090384);
        this.m = view.findViewById(R.id.pdd_res_0x7f090fe7);
        this.n = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.y = view.findViewById(R.id.pdd_res_0x7f090969);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09187c);
        this.o = textView;
        l.O(textView, com.xunmeng.pinduoduo.wallet.common.c.a.c(R.string.wallet_common_finger_dialog_guide_info, this.q));
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a86);
        if (imageView != null) {
            imageView.setOnClickListener(this);
            DynamicImageRegistry.buildGlide(imageView.getContext(), DynamicImageRegistry.DynamicImage.FINGER_ICON).imageCDNParams(80, 80).into(imageView);
        }
        this.y.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.k.setOnClickListener(this);
        b(this.p);
        c(this.s, this.u, this.r, this.t);
    }

    public void a(c.InterfaceC0936c interfaceC0936c) {
        this.x = interfaceC0936c;
    }
}
