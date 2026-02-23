package com.xunmeng.pinduoduo.pddplaycontrol.manager.volume;

import com.xunmeng.router.Router;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static IAudioVolumeService a() {
        return (IAudioVolumeService) Router.build("moore.IAudioVolumeService").getGlobalService(IAudioVolumeService.class);
    }
}
