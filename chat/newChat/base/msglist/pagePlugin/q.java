package com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin;

import android.text.InputFilter;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.deprecated.chat.entity.TopAction;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class q {
    public abstract List<ImageAction> b();

    public List<Integer> c() {
        return Collections.singletonList(1);
    }

    public abstract String d();

    public boolean e() {
        return false;
    }

    public AbsUIComponent f() {
        return null;
    }

    public boolean g() {
        return false;
    }

    public String h() {
        return null;
    }

    public boolean i() {
        return true;
    }

    public boolean j() {
        return true;
    }

    public boolean k() {
        return true;
    }

    public boolean l() {
        return true;
    }

    public InputFilter[] m() {
        return null;
    }

    public boolean n() {
        return false;
    }

    public List<TopAction> o() {
        return null;
    }
}
