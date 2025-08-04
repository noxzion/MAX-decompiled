package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class pp4 implements r4e, SurfaceTexture.OnFrameAvailableListener {
    public int X;
    public boolean Y;
    public final AtomicBoolean Z;
    public final np4 a;
    public final HandlerThread b;
    public final vd6 c;
    public final Handler o;
    public final LinkedHashMap w0;
    public SurfaceTexture x0;
    public SurfaceTexture y0;

    public pp4(zq4 zq4Var, q97 q97Var, q97 q97Var2) {
        Map mapEmptyMap = Collections.emptyMap();
        this.X = 0;
        this.Y = false;
        this.Z = new AtomicBoolean(false);
        this.w0 = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.o = handler;
        this.c = new vd6(handler);
        this.a = new np4(q97Var, q97Var2);
        try {
            try {
                hwf.f(new xz(this, zq4Var, mapEmptyMap, 8)).get();
            } catch (InterruptedException | ExecutionException e) {
                e = e;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e2) {
            release();
            throw e2;
        }
    }

    @Override // defpackage.r4e
    public final void a(y4e y4eVar) {
        if (this.Z.get()) {
            y4eVar.d();
        } else {
            e(new ii4(this, 3, y4eVar), new za4(y4eVar, 0));
        }
    }

    @Override // defpackage.r4e
    public final void c(q4e q4eVar) {
        if (this.Z.get()) {
            q4eVar.close();
            return;
        }
        ii4 ii4Var = new ii4(this, 4, q4eVar);
        Objects.requireNonNull(q4eVar);
        e(ii4Var, new ds1(28, q4eVar));
    }

    public final void d() {
        if (this.Y && this.X == 0) {
            LinkedHashMap linkedHashMap = this.w0;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((q4e) it.next()).close();
            }
            linkedHashMap.clear();
            this.a.q();
            this.b.quit();
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new g5(this, runnable2, runnable, 24));
        } catch (RejectedExecutionException unused) {
            runnable2.run();
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.Z.get() || (surfaceTexture2 = this.x0) == null || this.y0 == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.y0.updateTexImage();
        for (Map.Entry entry : this.w0.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            q4e q4eVar = (q4e) entry.getKey();
            if (q4eVar.c == 34) {
                try {
                    this.a.w(surfaceTexture.getTimestamp(), surface, q4eVar, this.x0, this.y0);
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    @Override // defpackage.r4e
    public final void release() {
        if (this.Z.getAndSet(true)) {
            return;
        }
        e(new oc4(5, this), new lc(5));
    }
}
