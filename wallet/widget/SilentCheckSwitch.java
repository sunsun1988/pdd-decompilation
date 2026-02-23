package com.xunmeng.pinduoduo.wallet.widget;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.util.aa;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SilentCheckSwitch extends Switch {
    private static final String TAG = "DDPay.SilentCheckSwitch";
    private CompoundButton.OnCheckedChangeListener listener;

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.setOnCheckedChangeListener(null);
        super.onRestoreInstanceState(parcelable);
        super.setOnCheckedChangeListener(this.listener);
    }

    public void setCheckedSilently(boolean z) {
        super.setOnCheckedChangeListener(null);
        super.setChecked(z);
        super.setOnCheckedChangeListener(this.listener);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.listener = onCheckedChangeListener;
        super.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    @Override // android.widget.Switch, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        if (aa.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075NL", "0");
        } else {
            super.setChecked(z);
        }
    }

    public SilentCheckSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SilentCheckSwitch(Context context) {
        super(context);
    }
}
