package com.xunmeng.pinduoduo.web.meepo.ui;

import com.xunmeng.pinduoduo.meepo.core.base.p;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class n extends p {
    private final String c;

    public n() {
        String uuid = UUID.randomUUID().toString();
        this.c = uuid;
        a("uno_container_id", uuid);
    }
}
