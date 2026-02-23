package com.xunmeng.pinduoduo.popup.template.base;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class i extends a {
    private void a(int i, String str) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        dismiss();
                        return;
                    } else {
                        dismissWithHostAndForward(str);
                        return;
                    }
                }
                dismissAndForward(str);
                return;
            }
            dismissWithHost();
            return;
        }
        dismiss(true);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void complete(int i, Object obj) {
        Object[] objArr = {Integer.valueOf(i)};
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074x3\u0005\u0007%s", "0", objArr);
        if (this.completeCallback != null) {
            try {
                this.completeCallback.invoke(i, obj);
            } catch (Exception e) {
                Logger.e("UniPopup.CompleteProtocolTemplate", "Caught exception when invoke complete callback", e);
                com.xunmeng.pinduoduo.popup.base.f.b("UniPopup.CompleteProtocolTemplate", e, this.popupEntity);
                dismiss(-8);
            }
            dismiss(-8);
        } else if (i == 0) {
            if (!(obj instanceof JSONObject)) {
                dismiss();
                return;
            }
            JSONObject jSONObject = (JSONObject) obj;
            int optInt = jSONObject.optInt("type", -1);
            if (optInt != -1) {
                a(optInt, jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d));
            } else {
                c(jSONObject);
            }
        } else {
            if (obj != null) {
                str = obj.toString();
            }
            dismissWithError(i, str);
        }
    }

    private void c(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!jSONObject.optBoolean("confirmed") && jSONObject.optInt("confirmed", 0) != 1 && jSONObject.optInt("confirmed", 0) != -1) {
            z = false;
        } else {
            z = true;
        }
        if (!jSONObject.optBoolean("replace") && jSONObject.optInt("replace", 0) != 1 && jSONObject.optInt("replace", 0) != -1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.popupEntity.getOccasion() == 2) {
            z3 = !z;
        }
        if (z) {
            String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
            if (TextUtils.isEmpty(optString)) {
                dismiss(true);
            } else if (z2) {
                dismissWithHostAndForward(optString);
            } else {
                dismissAndForward(optString);
            }
        } else if (z3) {
            dismissWithHost();
        } else {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void realDismissHost() {
        if (this.hostActivity instanceof LifecycleOwner) {
            ((LifecycleOwner) this.hostActivity).getLifecycle().a(new android.arch.lifecycle.f() { // from class: com.xunmeng.pinduoduo.popup.template.base.CompleteProtocolTemplate$1
                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public void onResume() {
                    super/*com.xunmeng.pinduoduo.popup.template.base.a*/.realDismissHost();
                    ((LifecycleOwner) i.this.hostActivity).getLifecycle().b(this);
                }
            });
        } else {
            super.realDismissHost();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void realDismiss() {
        super.realDismiss();
        com.xunmeng.pinduoduo.popup.template.a.a.c();
    }

    public i(PopupEntity popupEntity) {
        super(popupEntity);
    }
}
