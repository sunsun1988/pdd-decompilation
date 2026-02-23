package com.xunmeng.pinduoduo.search.viewmodel;

import android.arch.lifecycle.ViewModel;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OptionsViewModel extends ViewModel {
    private int g;

    public boolean c() {
        if ((this.g & 2) == 2) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if ((this.g & 8) == 8) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if ((this.g & TDnsSourceType.kDSourceSession) == 128) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if ((this.g & TDnsSourceType.kDSourceProxy) == 256) {
            return true;
        }
        return false;
    }

    public void b(int i) {
        this.g = i;
    }

    public int a() {
        return this.g;
    }
}
