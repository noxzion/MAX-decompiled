package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class iv1 implements gde {
    public final hga a;
    public static final z80 b = new z80(hs1.class, null, "camerax.core.appConfig.cameraFactoryProvider");
    public static final z80 c = new z80(is1.class, null, "camerax.core.appConfig.deviceSurfaceManagerProvider");
    public static final z80 o = new z80(hs1.class, null, "camerax.core.appConfig.useCaseConfigFactoryProvider");
    public static final z80 X = new z80(Executor.class, null, "camerax.core.appConfig.cameraExecutor");
    public static final z80 Y = new z80(Handler.class, null, "camerax.core.appConfig.schedulerHandler");
    public static final z80 Z = new z80(Integer.TYPE, null, "camerax.core.appConfig.minimumLoggingLevel");
    public static final z80 w0 = new z80(wu1.class, null, "camerax.core.appConfig.availableCamerasLimiter");
    public static final z80 x0 = new z80(Long.TYPE, null, "camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming");
    public static final z80 y0 = new z80(ucc.class, null, "camerax.core.appConfig.cameraProviderInitRetryPolicy");
    public static final z80 z0 = new z80(alb.class, null, "camerax.core.appConfig.quirksSettings");

    public iv1(hga hgaVar) {
        this.a = hgaVar;
    }

    public final wu1 a() {
        Object objH;
        z80 z80Var = w0;
        hga hgaVar = this.a;
        hgaVar.getClass();
        try {
            objH = hgaVar.h(z80Var);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (wu1) objH;
    }

    public final hs1 c() {
        Object objH;
        z80 z80Var = b;
        hga hgaVar = this.a;
        hgaVar.getClass();
        try {
            objH = hgaVar.h(z80Var);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (hs1) objH;
    }

    public final long e() {
        z80 z80Var = x0;
        Object objH = -1L;
        hga hgaVar = this.a;
        hgaVar.getClass();
        try {
            objH = hgaVar.h(z80Var);
        } catch (IllegalArgumentException unused) {
        }
        return ((Long) objH).longValue();
    }

    public final is1 g() {
        Object objH;
        z80 z80Var = c;
        hga hgaVar = this.a;
        hgaVar.getClass();
        try {
            objH = hgaVar.h(z80Var);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (is1) objH;
    }

    @Override // defpackage.q0c
    public final ia3 getConfig() {
        return this.a;
    }

    public final hs1 j() {
        Object objH;
        z80 z80Var = o;
        hga hgaVar = this.a;
        hgaVar.getClass();
        try {
            objH = hgaVar.h(z80Var);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (hs1) objH;
    }
}
