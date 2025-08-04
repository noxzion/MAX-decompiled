package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraValidator$CameraIdListIncorrectException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class gv1 implements Runnable {
    public final /* synthetic */ int X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ sn1 Z;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ hv1 b;
    public final /* synthetic */ Executor c;
    public final /* synthetic */ long o;

    public /* synthetic */ gv1(hv1 hv1Var, Context context, Executor executor, int i, sn1 sn1Var, long j) {
        this.b = hv1Var;
        this.Y = context;
        this.c = executor;
        this.X = i;
        this.Z = sn1Var;
        this.o = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.a) {
            case 0:
                hv1 hv1Var = this.b;
                Context context = this.Y;
                Executor executor = this.c;
                int i = this.X;
                sn1 sn1Var = this.Z;
                long j = this.o;
                hv1Var.getClass();
                Trace.beginSection(am7.C("CX:initAndRetryRecursively"));
                Context contextG = fja.g(context);
                try {
                    try {
                        try {
                        } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e) {
                            e = e;
                        }
                    } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e2) {
                        e = e2;
                        obj = obj;
                    }
                    if (hv1Var.c.c() == null) {
                        throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                    }
                    v80 v80Var = new v80(hv1Var.d, hv1Var.e);
                    wu1 wu1VarA = hv1Var.c.a();
                    try {
                        hv1Var.f = new zd2(contextG, v80Var, wu1VarA, hv1Var.c.e());
                    } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e3) {
                        e = e3;
                        obj = null;
                        tcc tccVarB = hv1Var.i.b(new tu1(j, e));
                        if (kne.a()) {
                            Trace.setCounter(am7.C("CX:CameraProvider-RetryStatus"), r5.a);
                        }
                        if (!tccVarB.b || i >= Integer.MAX_VALUE) {
                            synchronized (hv1Var.b) {
                                hv1Var.k = 3;
                            }
                            if (tccVarB.c) {
                                synchronized (hv1Var.b) {
                                    hv1Var.k = 4;
                                }
                                sn1Var.b(obj);
                            } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                sn1Var.d(new InitializationException(new CameraUnavailableException("Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).a)));
                            } else if (e instanceof InitializationException) {
                                sn1Var.d(e);
                            } else {
                                sn1Var.d(new InitializationException(e));
                            }
                        } else {
                            SystemClock.elapsedRealtime();
                            hv1Var.e.postDelayed(new gv1(hv1Var, executor, j, i, contextG, sn1Var), "retry_token", tccVarB.a);
                        }
                        Trace.endSection();
                        return;
                    }
                    if (hv1Var.c.g() == null) {
                        throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                    }
                    zd2 zd2Var = hv1Var.f;
                    hv1Var.g = is1.a(contextG, (ku1) zd2Var.f, new LinkedHashSet((ArrayList) zd2Var.g));
                    if (hv1Var.c.j() == null) {
                        throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                    }
                    hv1Var.h = new ls1(contextG);
                    if (executor instanceof yt1) {
                        ((yt1) executor).a(hv1Var.f);
                    }
                    hv1Var.a.K(hv1Var.f);
                    fv1.a(contextG, hv1Var.a, wu1VarA);
                    if (i > 1 && kne.a()) {
                        Trace.setCounter(am7.C("CX:CameraProvider-RetryStatus"), -1);
                    }
                    synchronized (hv1Var.b) {
                        try {
                            hv1Var.k = 4;
                        } finally {
                            th = th;
                            while (true) {
                                try {
                                } catch (Throwable th) {
                                    th = th;
                                }
                            }
                        }
                    }
                    sn1Var.b(null);
                    Trace.endSection();
                    return;
                } finally {
                    Trace.endSection();
                }
            default:
                int i2 = this.X + 1;
                hv1 hv1Var2 = this.b;
                hv1Var2.getClass();
                Context context2 = this.Y;
                Executor executor2 = this.c;
                executor2.execute(new gv1(hv1Var2, context2, executor2, i2, this.Z, this.o));
                return;
        }
    }

    public /* synthetic */ gv1(hv1 hv1Var, Executor executor, long j, int i, Context context, sn1 sn1Var) {
        this.b = hv1Var;
        this.c = executor;
        this.o = j;
        this.X = i;
        this.Y = context;
        this.Z = sn1Var;
    }
}
