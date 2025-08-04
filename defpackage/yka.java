package defpackage;

import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoEncoderFactory;

/* loaded from: classes2.dex */
public final class yka implements VideoEncoderFactory.VideoEncoderSelector, iy7 {
    public volatile nyf X = new nyf(1, false);
    public final wka a;
    public final xwb b;
    public VideoCodecInfo c;
    public VideoCodecInfo o;

    public yka(wka wkaVar, xwb xwbVar) {
        this.a = wkaVar;
        this.b = xwbVar;
    }

    public static VideoCodecInfo b(VideoCodecInfo[] videoCodecInfoArr, String str) {
        if (videoCodecInfoArr != null) {
            for (VideoCodecInfo videoCodecInfo : videoCodecInfoArr) {
                if (hhd.f(videoCodecInfo.name, str)) {
                    return videoCodecInfo;
                }
            }
        }
        return null;
    }

    public final VideoCodecInfo a() {
        VideoCodecInfo videoCodecInfoB;
        if (this.o == null) {
            return null;
        }
        nyf nyfVar = this.X;
        if (xka.$EnumSwitchMapping$0[hr1.t(nyfVar.a)] == 1) {
            videoCodecInfoB = this.o;
        } else if (nyfVar.b) {
            VideoCodecInfo[] supportedCodecs = this.a.a.getSupportedCodecs();
            VideoCodecInfo videoCodecInfoB2 = b(supportedCodecs, "VP9");
            if (videoCodecInfoB2 == null) {
                videoCodecInfoB = b(supportedCodecs, "VP8");
                if (videoCodecInfoB == null) {
                    videoCodecInfoB = b(this.a.b.getSupportedCodecs(), "VP8");
                }
            } else {
                videoCodecInfoB = videoCodecInfoB2;
            }
        } else {
            videoCodecInfoB = b(this.a.b.getSupportedCodecs(), "VP8");
            if (videoCodecInfoB == null) {
                this.b.log("PatchedVideoEncoderFactoryCodecSelector", "Software VP8 encoder not found");
            }
        }
        if (hhd.f(videoCodecInfoB, this.c)) {
            return null;
        }
        this.b.log("PatchedVideoEncoderFactoryCodecSelector", "Selected encoder " + videoCodecInfoB + " differs from current one " + this.c + ". Let us suggest an update");
        return videoCodecInfoB;
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public final VideoCodecInfo onAvailableBitrate(int i) {
        return a();
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public final void onCurrentEncoder(VideoCodecInfo videoCodecInfo) {
        if (this.o == null && videoCodecInfo != null) {
            this.b.log("PatchedVideoEncoderFactoryCodecSelector", "Encoder  " + videoCodecInfo + " was selected as default");
            this.o = videoCodecInfo;
        }
        this.c = videoCodecInfo;
        this.b.log("PatchedVideoEncoderFactoryCodecSelector", "Codec selected: " + videoCodecInfo + " for condition " + this.X);
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public final VideoCodecInfo onEncoderBroken() {
        boolean zF = hhd.f(this.c, this.o);
        xwb xwbVar = this.b;
        if (zF) {
            VideoCodecInfo videoCodecInfo = this.o;
            if (videoCodecInfo != null) {
                xwbVar.log("PatchedVideoEncoderFactoryCodecSelector", "Default encoder " + videoCodecInfo + " was broken. reset");
            }
            this.o = null;
        }
        VideoCodecInfo videoCodecInfo2 = this.c;
        if (videoCodecInfo2 != null) {
            xwbVar.log("PatchedVideoEncoderFactoryCodecSelector", "Current encoder " + videoCodecInfo2 + " was broken. reset");
        }
        this.c = null;
        return a();
    }

    @Override // org.webrtc.VideoEncoderFactory.VideoEncoderSelector
    public final VideoCodecInfo onResolutionChange(int i, int i2) {
        return a();
    }

    @Override // defpackage.iy7
    public final void q(jy7 jy7Var) {
        this.b.log("PatchedVideoEncoderFactoryCodecSelector", "Network condition did change. New condition is " + jy7Var);
        this.X = new nyf(jy7Var.a, jy7Var.c);
    }
}
