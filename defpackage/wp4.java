package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;

/* loaded from: classes.dex */
public final class wp4 extends Surface {
    public static boolean X;
    public static int o;
    public final boolean a;
    public final vp4 b;
    public boolean c;

    public wp4(vp4 vp4Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = vp4Var;
        this.a = z;
    }

    public static int a(Context context) {
        String strEglQueryString;
        String strEglQueryString2;
        int i = mze.a;
        if (i >= 24 && ((i >= 26 || !("samsung".equals(mze.c) || "XT1650".equals(mze.d))) && ((i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
            return (i >= 17 && (strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context")) ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!X) {
                o = a(context);
                X = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return o != 0;
    }

    public static wp4 c(Context context, boolean z) {
        boolean z2 = false;
        swb.h(!z || b(context));
        vp4 vp4Var = new vp4("ExoPlayer:DummySurface", 0);
        int i = z ? o : 0;
        vp4Var.start();
        Handler handler = new Handler(vp4Var.getLooper(), vp4Var);
        vp4Var.b = handler;
        vp4Var.X = new hr4(handler, 0);
        synchronized (vp4Var) {
            vp4Var.b.obtainMessage(1, i, 0).sendToTarget();
            while (((wp4) vp4Var.Y) == null && vp4Var.o == null && vp4Var.c == null) {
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
        wp4 wp4Var = (wp4) vp4Var.Y;
        wp4Var.getClass();
        return wp4Var;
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
