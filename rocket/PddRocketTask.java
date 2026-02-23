package com.xunmeng.pinduoduo.rocket;

import com.xunmeng.pinduoduo.appinit.annotations.PRIORITY;
import com.xunmeng.pinduoduo.appinit.annotations.PROCESS;
import com.xunmeng.pinduoduo.appinit.annotations.STAGE;
import com.xunmeng.pinduoduo.appinit.annotations.THREAD;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public interface PddRocketTask extends com.xunmeng.pinduoduo.appinit.annotations.a {
    String j();

    Set<String> k();

    PRIORITY l();

    List<PROCESS> m();

    THREAD n();

    STAGE o();
}
