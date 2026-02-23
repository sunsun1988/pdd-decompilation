package com.xunmeng.pinduoduo.oaid.a;

import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k implements IRomOsUtil {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18614a;

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public String getEmuiVersion() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22537);
        if (c.f1422a) {
            return (String) c.b;
        }
        return RomOsUtil.A();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public String getName() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22535);
        if (c.f1422a) {
            return (String) c.b;
        }
        return RomOsUtil.j();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public String getVersion() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22536);
        if (c.f1422a) {
            return (String) c.b;
        }
        return RomOsUtil.k();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public boolean isEmui() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22529);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return RomOsUtil.a();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public boolean isFlyme() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22533);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return RomOsUtil.e();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public boolean isHonerManufacture() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22534);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return RomOsUtil.q();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public boolean isMiui() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22530);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return RomOsUtil.b();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public boolean isOppo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22532);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return RomOsUtil.d();
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil
    public boolean isVivo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18614a, false, 22531);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return RomOsUtil.c();
    }
}
