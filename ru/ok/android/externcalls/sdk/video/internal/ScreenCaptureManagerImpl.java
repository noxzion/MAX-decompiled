package ru.ok.android.externcalls.sdk.video.internal;

import defpackage.ac9;
import defpackage.cc9;
import defpackage.ema;
import defpackage.g41;
import defpackage.gx0;
import defpackage.py7;
import defpackage.qb1;
import defpackage.sl1;
import defpackage.zn1;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.video.ScreenCaptureManager;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lru/ok/android/externcalls/sdk/video/internal/ScreenCaptureManagerImpl;", "Lru/ok/android/externcalls/sdk/video/ScreenCaptureManager;", "Lgx0;", "call", "<init>", "(Lgx0;)V", "", "enabled", "isFastScreenShareEnabled", "Ljue;", "setScreenCaptureEnabled", "(ZZ)V", "setAudioCaptureEnabled", "(Z)V", "Lgx0;", "isScreenCaptureEnabled", "()Z", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class ScreenCaptureManagerImpl implements ScreenCaptureManager {
    private final gx0 call;

    public ScreenCaptureManagerImpl(gx0 gx0Var) {
        this.call = gx0Var;
    }

    @Override // ru.ok.android.externcalls.sdk.video.ScreenCaptureManager
    public boolean isScreenCaptureEnabled() {
        return this.call.C1.b;
    }

    @Override // ru.ok.android.externcalls.sdk.video.ScreenCaptureManager
    public void setAudioCaptureEnabled(boolean enabled) {
        this.call.D(enabled);
    }

    @Override // ru.ok.android.externcalls.sdk.video.ScreenCaptureManager
    public void setScreenCaptureEnabled(boolean enabled, boolean isFastScreenShareEnabled) {
        gx0 gx0Var = this.call;
        if (gx0Var.i() && gx0Var.i()) {
            if (enabled) {
                gx0Var.v("rtc.screencapture.enabled");
            }
            qb1 qb1Var = gx0Var.P1;
            qb1Var.getClass();
            if (!enabled || qb1.d(new zn1(0, 2, ac9.class, qb1Var.i, "screenshareState", "getScreenshareState()Lru/ok/android/webrtc/media_options/MediaOptionState;"))) {
                cc9 cc9Var = gx0Var.C1;
                if (cc9Var.b != enabled) {
                    cc9Var.b = enabled;
                    cc9Var.c = isFastScreenShareEnabled;
                    cc9Var.a();
                    gx0Var.x();
                    gx0Var.k(g41.X, null);
                }
                sl1 sl1Var = gx0Var.x1;
                if (sl1Var != null) {
                    ema emaVar = (!cc9Var.b || gx0Var.h2) ? gx0Var.q2 : gx0Var.p2;
                    if (emaVar != null) {
                        if (sl1Var.I()) {
                            sl1 sl1Var2 = gx0Var.x1;
                            sl1Var2.F0 = emaVar;
                            py7 py7Var = sl1Var2.B0;
                            if (py7Var != null) {
                                py7Var.e(emaVar);
                            }
                        } else {
                            sl1 sl1Var3 = gx0Var.x1;
                            sl1Var3.F0 = emaVar;
                            py7 py7Var2 = sl1Var3.B0;
                            if (py7Var2 != null) {
                                py7Var2.e(emaVar);
                            } else {
                                sl1Var3.U(emaVar);
                            }
                        }
                    }
                }
            }
        }
        if (enabled) {
            return;
        }
        gx0Var.D(false);
    }
}
