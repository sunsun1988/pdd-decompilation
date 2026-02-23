package com.xunmeng.pinduoduo.msg_base_resource.util;

import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static Animation c() {
        return new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
    }

    public static Animation d() {
        return new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
    }

    public static Animation e() {
        return new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
    }

    public static Animation f() {
        return new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
    }

    public static Animation g() {
        return new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
    }

    public static Animation h() {
        return new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
    }

    public static Animation i() {
        return new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
    }

    public static Animation j() {
        return new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
    }

    public static Animation k() {
        return new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
    }

    public static Animation l() {
        return new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
    }

    public static Animation a(String str) {
        Animation animation = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Logger.logI("LFS.FloatAnimationUtil", "EnterAnimationName = " + str, "0");
        char c = 65535;
        switch (l.i(str)) {
            case 83253:
                if (l.R(str, "TOP")) {
                    c = 0;
                    break;
                }
                break;
            case 2332679:
                if (l.R(str, "LEFT")) {
                    c = 1;
                    break;
                }
                break;
            case 77974012:
                if (l.R(str, "RIGHT")) {
                    c = 2;
                    break;
                }
                break;
            case 1965067819:
                if (l.R(str, "BOTTOM")) {
                    c = 3;
                    break;
                }
                break;
            case 1984282709:
                if (l.R(str, "CENTER")) {
                    c = 4;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            animation = c();
                        }
                    } else {
                        animation = f();
                    }
                } else {
                    animation = g();
                }
            } else {
                animation = e();
            }
        } else {
            animation = d();
        }
        if (animation != null) {
            animation.setDuration(400L);
        }
        return animation;
    }

    public static Animation b(String str) {
        Animation animation = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Logger.logI("LFS.FloatAnimationUtil", "ExitAnimationName = " + str, "0");
        char c = 65535;
        switch (l.i(str)) {
            case 83253:
                if (l.R(str, "TOP")) {
                    c = 0;
                    break;
                }
                break;
            case 2332679:
                if (l.R(str, "LEFT")) {
                    c = 1;
                    break;
                }
                break;
            case 77974012:
                if (l.R(str, "RIGHT")) {
                    c = 2;
                    break;
                }
                break;
            case 1965067819:
                if (l.R(str, "BOTTOM")) {
                    c = 3;
                    break;
                }
                break;
            case 1984282709:
                if (l.R(str, "CENTER")) {
                    c = 4;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            animation = h();
                        }
                    } else {
                        animation = k();
                    }
                } else {
                    animation = l();
                }
            } else {
                animation = j();
            }
        } else {
            animation = i();
        }
        if (animation != null) {
            animation.setDuration(400L);
        }
        return animation;
    }
}
