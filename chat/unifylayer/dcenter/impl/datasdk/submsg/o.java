package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg;

import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.LiaoliaoGoodsMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.ImageMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoMessage;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    public static MMessage a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    if (i != 14) {
                        if (i != 16) {
                            if (i != 31) {
                                if (i != 48) {
                                    if (i != 67) {
                                        if (i != 1004) {
                                            if (i != 52) {
                                                if (i != 53) {
                                                    if (i != 64) {
                                                        if (i != 65) {
                                                            if (i != 71) {
                                                                if (i != 72) {
                                                                    switch (i) {
                                                                        case 57:
                                                                            return new LiaoliaoSpeakMessage();
                                                                        case 58:
                                                                            return new MergeForwardMessage();
                                                                        case 59:
                                                                            return new BusinessCardMessage();
                                                                        default:
                                                                            return new DefaultMessage();
                                                                    }
                                                                }
                                                                return new GeneralSystemMessage();
                                                            }
                                                            return new ResourceGifMessage();
                                                        }
                                                        return new VoiceMsgMessage();
                                                    }
                                                    return new DynamicLegoCardMessage();
                                                }
                                                return new LiaoliaoGoodsMessage();
                                            }
                                            return new CenterFloorMessage();
                                        }
                                        return new LiaoLiaoGroupEventMessage();
                                    }
                                    return new CustomGifMessage();
                                }
                                return new MultiFloorMessage();
                            }
                            return new CommonLinkTextMessage();
                        }
                        return new FileMessage();
                    }
                    return new VideoMessage();
                }
                return new GifMessage();
            }
            return new ImageMessage();
        }
        return new TextMessage();
    }
}
