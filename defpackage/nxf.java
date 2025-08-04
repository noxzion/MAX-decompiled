package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class nxf {
    public static final long E;
    public static final String[] F;
    public static final long G;
    public final ew A;
    public boolean B;
    public volatile boolean C;
    public int D;
    public final xwb a;
    public final joc b;
    public final byte[] c = new byte[8192];
    public final HandlerThread d;
    public final Handler e;
    public iw9 f;
    public r24 g;
    public final long h;
    public long i;
    public Integer j;
    public Integer k;
    public final AtomicInteger l;
    public final AtomicInteger m;
    public final AtomicInteger n;
    public final AtomicInteger o;
    public final AtomicInteger p;
    public final AtomicInteger q;
    public final AtomicInteger r;
    public final AtomicInteger s;
    public final AtomicInteger t;
    public final lje u;
    public final lje v;
    public final lje w;
    public final lje x;
    public final AtomicInteger y;
    public final AtomicInteger z;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        E = timeUnit.toNanos(1L) / 10;
        F = new String[]{"OMX.google.", "OMX.SEC.", "c2.android"};
        G = timeUnit.toMillis(3L);
    }

    public nxf(xwb xwbVar, eje ejeVar, joc jocVar) {
        HandlerThread handlerThread = new HandlerThread("DecoderWrapperControl");
        this.d = handlerThread;
        this.f = null;
        this.h = -1L;
        this.i = 0L;
        this.l = new AtomicInteger(0);
        this.m = new AtomicInteger(0);
        this.n = new AtomicInteger(0);
        this.o = new AtomicInteger(0);
        this.p = new AtomicInteger(0);
        this.q = new AtomicInteger(0);
        this.r = new AtomicInteger(0);
        this.s = new AtomicInteger(0);
        this.t = new AtomicInteger(0);
        this.u = new lje();
        this.v = new lje();
        this.w = new lje();
        this.x = new lje();
        this.y = new AtomicInteger(0);
        this.z = new AtomicInteger(0);
        this.B = false;
        this.a = xwbVar;
        this.b = jocVar;
        handlerThread.start();
        this.e = new Handler(handlerThread.getLooper());
        this.A = new ew(ejeVar);
    }

    public final void a() {
        if (this.C) {
            return;
        }
        this.C = true;
        HandlerThread handlerThread = this.d;
        Handler handler = this.e;
        pfe pfeVar = new pfe(19, this);
        handler.removeCallbacksAndMessages(null);
        handler.post(pfeVar);
        handlerThread.quitSafely();
    }

    public final void b() {
        iw9 iw9Var = this.f;
        if (iw9Var != null) {
            try {
                ((ByteArrayOutputStream) iw9Var.e).close();
            } catch (IOException unused) {
            }
        }
        this.f = null;
    }
}
