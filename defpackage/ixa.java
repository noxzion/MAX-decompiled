package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;

/* loaded from: classes.dex */
public final class ixa extends Surface {
    public static boolean X;
    public static int o;
    public final boolean a;
    public final vp4 b;
    public boolean c;

    public ixa(vp4 vp4Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = vp4Var;
        this.a = z;
    }

    public static synchronized boolean a(Context context) {
        try {
            if (!X) {
                int i = oze.a;
                o = (i >= 24 && ((i >= 26 || (!"samsung".equals(oze.c) && !"XT1650".equals(oze.d))) && (i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? gt0.B("EGL_EXT_protected_content") : false ? gt0.B("EGL_KHR_surfaceless_context") ? 1 : 2 : 0;
                X = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return o != 0;
    }

    public static ixa b(Context context, boolean z) {
        boolean z2 = false;
        oyb.k(!z || a(context));
        vp4 vp4Var = new vp4("ExoPlayer:PlaceholderSurface", 1);
        int i = z ? o : 0;
        vp4Var.start();
        Handler handler = new Handler(vp4Var.getLooper(), vp4Var);
        vp4Var.b = handler;
        vp4Var.X = new hr4(handler, 1);
        synchronized (vp4Var) {
            vp4Var.b.obtainMessage(1, i, 0).sendToTarget();
            while (((ixa) vp4Var.Y) == null && vp4Var.o == null && vp4Var.c == null) {
                try {
                    vp4Var.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = vp4Var.o;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = vp4Var.c;
        if (error != null) {
            throw error;
        }
        ixa ixaVar = (ixa) vp4Var.Y;
        ixaVar.getClass();
        return ixaVar;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.c) {
                    vp4 vp4Var = this.b;
                    vp4Var.b.getClass();
                    vp4Var.b.sendEmptyMessage(2);
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
