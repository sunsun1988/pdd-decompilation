package com.xunmeng.pinduoduo.wallet.common.widget;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletDialog extends o implements View.OnClickListener {
    protected int index;
    private ViewGroup itemView;
    private Runnable onCancelListener;
    protected ViewGroup vgContent;

    @SafeVarargs
    public final WalletDialog setData(int i, Pair<String, View.OnClickListener>... pairArr) {
        for (int i2 = 0; i2 < pairArr.length; i2++) {
            final Pair<String, View.OnClickListener> pair = pairArr[i2];
            if (pair != null) {
                FlexibleTextView flexibleTextView = new FlexibleTextView(getContext());
                flexibleTextView.setText((CharSequence) pair.first);
                flexibleTextView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.wallet.common.widget.WalletDialog.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (pair.second != null) {
                            ((View.OnClickListener) pair.second).onClick(view);
                        }
                        WalletDialog.this.dismiss();
                    }
                });
                flexibleTextView.setTextColor(i);
                flexibleTextView.setTextSize(1, 17.0f);
                flexibleTextView.setGravity(17);
                flexibleTextView.getRender().T(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060086)).V(335544320);
                ViewGroup viewGroup = this.vgContent;
                int i3 = this.index;
                this.index = i3 + 1;
                viewGroup.addView(flexibleTextView, i3, new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(48.0f)));
                if (i2 != pairArr.length - 1) {
                    View view = new View(getContext());
                    view.setBackgroundResource(R.color.pdd_res_0x7f0603a9);
                    ViewGroup viewGroup2 = this.vgContent;
                    int i4 = this.index;
                    this.index = i4 + 1;
                    viewGroup2.addView(view, i4, new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(0.5f)));
                }
            }
        }
        return this;
    }

    public WalletDialog setTitle(String str, float f) {
        TextView textView = new TextView(getContext());
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        textView.setBackgroundColor(-1);
        textView.setTextColor(-6513508);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        int dip2px = ScreenUtil.dip2px(f);
        textView.setPadding(dip2px, ScreenUtil.dip2px(11.0f), dip2px, ScreenUtil.dip2px(10.0f));
        ViewGroup viewGroup = this.vgContent;
        int i = this.index;
        this.index = i + 1;
        viewGroup.addView(textView, i, new LinearLayout.LayoutParams(-1, -2));
        View view = new View(getContext());
        view.setBackgroundResource(R.color.pdd_res_0x7f0603a9);
        ViewGroup viewGroup2 = this.vgContent;
        int i2 = this.index;
        this.index = i2 + 1;
        viewGroup2.addView(view, i2, new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(0.5f)));
        return this;
    }

    public WalletDialog(Context context) {
        super(context, R.style.pdd_res_0x7f110291);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.index = 0;
        init();
    }

    private void init() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0940, (ViewGroup) null);
        this.itemView = viewGroup;
        setContentView(viewGroup);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setWindowAnimations(R.style.pdd_res_0x7f110211);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.8f;
            window.setAttributes(attributes);
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.width = ScreenUtil.getDisplayWidth();
        this.itemView.setLayoutParams(layoutParams);
        this.itemView.setOnClickListener(this);
        this.vgContent = (ViewGroup) this.itemView.findViewById(R.id.pdd_res_0x7f090072);
        TextView textView = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091783);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.wallet_common_wallet_feature_cancel));
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f091783) {
            Runnable runnable = this.onCancelListener;
            if (runnable != null) {
                runnable.run();
            }
            dismiss();
        }
    }

    @SafeVarargs
    public final WalletDialog setData(Pair<String, View.OnClickListener>... pairArr) {
        return setData(-15395562, pairArr);
    }

    public WalletDialog setOnCancelListener(Runnable runnable) {
        this.onCancelListener = runnable;
        return this;
    }
}
