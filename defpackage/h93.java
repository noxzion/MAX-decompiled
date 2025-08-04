package defpackage;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class h93 {
    public final Context a;
    public final int b;
    public final ArrayList c;
    public uw7 d;
    public m4f e;
    public xu5 f;
    public int g;
    public long h;
    public long i;
    public boolean j;
    public long k;
    public long l;
    public boolean m;
    public long n;
    public p8f o;
    public Executor p;
    public final /* synthetic */ i93 q;

    public h93(i93 i93Var, Context context) {
        this.q = i93Var;
        this.a = context;
        this.b = oze.M(context) ? 1 : 5;
        this.c = new ArrayList();
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.o = p8f.v0;
        this.p = i93.E0;
    }

    public final void a(boolean z) throws InterruptedException {
        if (c()) {
            rc4 rc4Var = (rc4) this.e;
            ew0 ew0Var = rc4Var.e;
            ny6 ny6Var = rc4Var.d;
            if (ny6Var.k != null) {
                try {
                    ew0Var.c();
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    v2 v2Var = ny6Var.k;
                    oyb.l(v2Var);
                    v2Var.v();
                    mc4 mc4Var = new mc4(0, countDownLatch);
                    synchronized (v2Var.b) {
                        v2Var.c = mc4Var;
                    }
                    tg5 tg5Var = rc4Var.i;
                    Objects.requireNonNull(tg5Var);
                    ew0Var.v(new mc4(1, tg5Var));
                    countDownLatch.await();
                    synchronized (v2Var.b) {
                        v2Var.c = null;
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        this.m = false;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        i93 i93Var = this.q;
        if (i93Var.C0 == 1) {
            i93Var.B0++;
            i93Var.o.a();
            h8e h8eVar = i93Var.y0;
            oyb.l(h8eVar);
            h8eVar.d(new ds1(14, i93Var));
        }
        if (z) {
            n4f n4fVar = i93Var.c;
            u4f u4fVar = n4fVar.b;
            u4fVar.k = 0L;
            u4fVar.n = -1L;
            u4fVar.l = -1L;
            n4fVar.h = -9223372036854775807L;
            n4fVar.f = -9223372036854775807L;
            n4fVar.d(1);
            n4fVar.i = -9223372036854775807L;
        }
    }

    public final void b(xu5 xu5Var) throws VideoSink$VideoSinkException {
        z23 z23Var;
        oyb.k(!c());
        i93 i93Var = this.q;
        oyb.k(i93Var.C0 == 0);
        z23 z23Var2 = xu5Var.A;
        if (z23Var2 == null || !z23Var2.e()) {
            z23Var2 = z23.h;
        }
        if (z23Var2.c != 7 || oze.a >= 34) {
            z23Var = z23Var2;
        } else {
            x23 x23VarA = z23Var2.a();
            x23VarA.c = 6;
            z23Var = new z23(x23VarA.a, x23VarA.b, x23VarA.c, x23VarA.e, x23VarA.f, x23VarA.d);
        }
        Looper looperMyLooper = Looper.myLooper();
        oyb.l(looperMyLooper);
        h8e h8eVarA = i93Var.Y.a(looperMyLooper, null);
        i93Var.y0 = h8eVarA;
        try {
            i93Var.z0 = i93Var.X.a(i93Var.a, z23Var, i93Var, new c93(h8eVarA, 0), e8c.X);
            Pair pair = i93Var.A0;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                gjd gjdVar = (gjd) pair.second;
                i93Var.a(surface, gjdVar.a, gjdVar.b);
            }
            i93Var.z0.c(0);
            i93Var.C0 = 1;
            this.e = i93Var.z0.b(0);
        } catch (VideoFrameProcessingException e) {
            throw new VideoSink$VideoSinkException(e, xu5Var);
        }
    }

    public final boolean c() {
        return this.e != null;
    }

    public final void d() {
        if (this.f == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        uw7 uw7Var = this.d;
        if (uw7Var != null) {
            arrayList.add(uw7Var);
        }
        arrayList.addAll(this.c);
        xu5 xu5Var = this.f;
        xu5Var.getClass();
        m4f m4fVar = this.e;
        oyb.l(m4fVar);
        int i = this.g;
        z23 z23Var = xu5Var.A;
        if (z23Var == null || !z23Var.e()) {
            z23Var = z23.h;
        }
        z23 z23Var2 = z23Var;
        rc4 rc4Var = (rc4) m4fVar;
        rc4Var.c(i, arrayList, new bz5(z23Var2, xu5Var.t, xu5Var.u, xu5Var.x, 0L));
        this.k = -9223372036854775807L;
    }

    public final void e(long j, long j2) throws VideoSink$VideoSinkException {
        try {
            this.q.b(j, j2);
        } catch (ExoPlaybackException e) {
            xu5 xu5VarA = this.f;
            if (xu5VarA == null) {
                xu5VarA = new uu5().a();
            }
            throw new VideoSink$VideoSinkException(e, xu5VarA);
        }
    }

    public final void f(Surface surface, gjd gjdVar) {
        i93 i93Var = this.q;
        Pair pair = i93Var.A0;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((gjd) i93Var.A0.second).equals(gjdVar)) {
            return;
        }
        i93Var.A0 = Pair.create(surface, gjdVar);
        i93Var.a(surface, gjdVar.a, gjdVar.b);
    }
}
