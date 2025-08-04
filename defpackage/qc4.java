package defpackage;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class qc4 implements k4f {
    public final int a;
    public final boolean b;
    public final h96 c;
    public final ExecutorService d;
    public final q96 e;
    public final int f;
    public final boolean g = false;
    public final boolean h = false;

    public qc4(int i, boolean z, h96 h96Var, ScheduledExecutorService scheduledExecutorService, hc0 hc0Var, int i2) {
        this.a = i;
        this.b = z;
        this.c = h96Var;
        this.d = scheduledExecutorService;
        this.e = hc0Var;
        this.f = i2;
    }

    @Override // defpackage.k4f
    public final /* bridge */ /* synthetic */ m4f a(Context context, pv0 pv0Var, z23 z23Var, boolean z, xw2 xw2Var) {
        return b(context, pv0Var, z23Var, z, lh4.a, xw2Var);
    }

    public final rc4 b(final Context context, final pv0 pv0Var, final z23 z23Var, final boolean z, final Executor executor, final l4f l4fVar) {
        ExecutorService executorServiceNewSingleThreadExecutor = this.d;
        boolean z2 = executorServiceNewSingleThreadExecutor == null;
        if (executorServiceNewSingleThreadExecutor == null) {
            int i = oze.a;
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new v93(2, "Effect:DefaultVideoFrameProcessor:GlThread"));
        }
        ExecutorService executorService = executorServiceNewSingleThreadExecutor;
        final ew0 ew0Var = new ew0(executorService, z2, new kc4(l4fVar, 1));
        try {
            return (rc4) executorService.submit(new Callable() { // from class: pc4
                @Override // java.util.concurrent.Callable
                public final Object call() throws GlUtil$GlException {
                    Pair pairCreate;
                    qc4 qc4Var = this.a;
                    qc4Var.getClass();
                    int i2 = rc4.s;
                    EGLDisplay eGLDisplayX = gt0.x();
                    z23 z23Var2 = z23Var;
                    int[] iArr = z23.g(z23Var2) ? gt0.c : gt0.b;
                    int i3 = oze.a;
                    h96 h96Var = qc4Var.c;
                    if (i3 < 29) {
                        EGLContext eGLContextJ = h96Var.j(eGLDisplayX, 2, iArr);
                        pairCreate = Pair.create(eGLContextJ, h96Var.p(eGLContextJ, eGLDisplayX));
                    } else {
                        try {
                            EGLContext eGLContextJ2 = h96Var.j(eGLDisplayX, 3, iArr);
                            pairCreate = Pair.create(eGLContextJ2, h96Var.p(eGLContextJ2, eGLDisplayX));
                        } catch (GlUtil$GlException unused) {
                            EGLContext eGLContextJ3 = h96Var.j(eGLDisplayX, 2, iArr);
                            pairCreate = Pair.create(eGLContextJ3, h96Var.p(eGLContextJ3, eGLDisplayX));
                        }
                    }
                    x23 x23VarA = z23Var2.a();
                    x23VarA.c = 1;
                    x23VarA.d = null;
                    z23 z23Var3 = new z23(x23VarA.a, x23VarA.b, x23VarA.c, x23VarA.e, x23VarA.f, x23VarA.d);
                    boolean zG = z23.g(z23Var2);
                    int i4 = qc4Var.a;
                    z23 z23Var4 = (zG || i4 == 2) ? z23Var3 : z23Var2;
                    l4f l4fVar2 = l4fVar;
                    Objects.requireNonNull(l4fVar2);
                    kc4 kc4Var = new kc4(l4fVar2, 0);
                    boolean z3 = qc4Var.g;
                    Context context2 = context;
                    ew0 ew0Var2 = ew0Var;
                    Executor executor2 = executor;
                    ny6 ny6Var = new ny6(context2, z23Var4, h96Var, ew0Var2, executor2, kc4Var, i4, qc4Var.b, z3, qc4Var.h);
                    EGLContext eGLContext = (EGLContext) pairCreate.first;
                    EGLSurface eGLSurface = (EGLSurface) pairCreate.second;
                    pv0 pv0Var2 = pv0Var;
                    q96 q96Var = qc4Var.e;
                    int i5 = qc4Var.f;
                    boolean z4 = z;
                    return new rc4(context2, h96Var, eGLDisplayX, ny6Var, ew0Var2, l4fVar2, executor2, new tg5(context2, eGLDisplayX, eGLContext, eGLSurface, pv0Var2, z23Var2, ew0Var2, executor2, l4fVar2, q96Var, i5, i4, z4), z4, z23Var2);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new VideoFrameProcessingException(e);
        } catch (ExecutionException e2) {
            throw new VideoFrameProcessingException(e2);
        }
    }
}
