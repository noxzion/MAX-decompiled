package defpackage;

import android.content.Context;
import android.opengl.EGLContext;
import android.util.SparseArray;
import androidx.media3.common.util.GlUtil$GlException;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class pqe implements tqe, a5f {
    public final ArrayDeque A0;
    public final SparseArray B0;
    public final long C0;
    public rc4 D0;
    public jc4 E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public boolean I0;
    public long J0;
    public volatile boolean K0;
    public final z4f X;
    public final Executor Y;
    public final lk9 Z;
    public final Context a;
    public final z23 b;
    public final b2b c;
    public final pv0 o;
    public final ArrayList w0;
    public final SparseArray x0;
    public final ScheduledExecutorService y0;
    public final qc4 z0;

    public pqe(Context context, z23 z23Var, pv0 pv0Var, z4f z4fVar, lk9 lk9Var, List list, long j) {
        lh4 lh4Var = lh4.a;
        this.a = context;
        this.b = z23Var;
        this.o = pv0Var;
        this.X = z4fVar;
        this.Y = lh4Var;
        this.Z = lk9Var;
        this.w0 = new ArrayList(list);
        this.C0 = j;
        this.J0 = -9223372036854775807L;
        this.x0 = new SparseArray();
        int i = oze.a;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new v93(3, "Effect:MultipleInputVideoGraph:Thread"));
        this.y0 = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        b2b b2bVar = new b2b(26);
        this.c = b2bVar;
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$Builder = new DefaultVideoFrameProcessor$Factory$Builder();
        defaultVideoFrameProcessor$Factory$Builder.a = 2;
        defaultVideoFrameProcessor$Factory$Builder.c = b2bVar;
        defaultVideoFrameProcessor$Factory$Builder.b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.z0 = defaultVideoFrameProcessor$Factory$Builder.build();
        this.A0 = new ArrayDeque();
        this.B0 = new SparseArray();
    }

    @Override // defpackage.a5f
    public final void a() {
        oyb.k(this.x0.size() == 0 && this.E0 == null && this.D0 == null && !this.I0);
        rc4 rc4VarB = this.z0.b(this.a, this.o, this.b, true, lh4.a, new mod(23, this));
        this.D0 = rc4VarB;
        la9 la9Var = new la9(this);
        SparseArray sparseArray = rc4VarB.d.g;
        oyb.k(oze.l(sparseArray, 3));
        ((my6) sparseArray.get(3)).a.x(la9Var);
        this.E0 = new jc4(this.a, this.c, this.Z, this.y0, new gvf(21, this), new la9(this));
    }

    public final void b() {
        boolean z;
        oyb.l(this.D0);
        if (this.G0) {
            ArrayDeque arrayDeque = this.A0;
            ma9 ma9Var = (ma9) arrayDeque.peek();
            if (ma9Var == null) {
                return;
            }
            rc4 rc4Var = this.D0;
            rc4Var.getClass();
            int i = ma9Var.a.a;
            if (rc4Var.k.e()) {
                v2 v2Var = rc4Var.d.k;
                oyb.l(v2Var);
                v2Var.r(i, ma9Var.b);
                z = true;
            } else {
                z = false;
            }
            oyb.k(z);
            arrayDeque.remove();
            if (this.H0 && arrayDeque.isEmpty()) {
                rc4 rc4Var2 = this.D0;
                rc4Var2.getClass();
                rc4Var2.f();
            }
        }
    }

    @Override // defpackage.tqe
    public final ob6 h(int i) {
        oyb.k(!oze.l(this.x0, i));
        jc4 jc4Var = this.E0;
        jc4Var.getClass();
        synchronized (jc4Var) {
            oyb.k(!oze.l(jc4Var.g, i));
            jc4Var.g.put(i, new ic4());
            if (jc4Var.o == -1) {
                jc4Var.o = i;
            }
        }
        qc4 qc4Var = this.z0;
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$Builder = new DefaultVideoFrameProcessor$Factory$Builder();
        defaultVideoFrameProcessor$Factory$Builder.a = qc4Var.a;
        defaultVideoFrameProcessor$Factory$Builder.b = qc4Var.d;
        defaultVideoFrameProcessor$Factory$Builder.c = qc4Var.c;
        defaultVideoFrameProcessor$Factory$Builder.f = !qc4Var.b;
        boolean z = qc4Var.g;
        boolean z2 = qc4Var.h;
        defaultVideoFrameProcessor$Factory$Builder.d = new hc0(i, 8, this);
        defaultVideoFrameProcessor$Factory$Builder.e = 2;
        this.x0.put(i, defaultVideoFrameProcessor$Factory$Builder.build().b(this.a, pv0.o, this.b, true, this.Y, new og0(i, 13, this)));
        SparseArray sparseArray = this.x0;
        oyb.k(oze.l(sparseArray, i));
        return new j4f((m4f) sparseArray.get(i), null, this.C0);
    }

    @Override // defpackage.a5f
    public final boolean k() {
        return this.K0;
    }

    @Override // defpackage.a5f
    public final void l(p4e p4eVar) {
        rc4 rc4Var = this.D0;
        rc4Var.getClass();
        rc4Var.e(p4eVar);
    }

    @Override // defpackage.a5f
    public final void release() throws InterruptedException {
        if (this.I0) {
            return;
        }
        for (int i = 0; i < this.x0.size(); i++) {
            SparseArray sparseArray = this.x0;
            ((rc4) ((m4f) sparseArray.get(sparseArray.keyAt(i)))).d();
        }
        this.x0.clear();
        jc4 jc4Var = this.E0;
        if (jc4Var != null) {
            synchronized (jc4Var) {
                oyb.k(jc4Var.h);
                try {
                    jc4Var.f.t(new ec4(jc4Var, 1));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.E0 = null;
        }
        rc4 rc4Var = this.D0;
        if (rc4Var != null) {
            rc4Var.d();
            this.D0 = null;
        }
        try {
            if (((EGLContext) this.c.c) != null) {
                gt0.r((EGLContext) this.c.c, gt0.x());
            }
        } catch (GlUtil$GlException e2) {
            ez3.B("Error releasing GL context", e2);
        }
        this.y0.shutdown();
        try {
            this.y0.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            this.Y.execute(new zo5(this, 28, e3));
        }
        this.I0 = true;
    }
}
