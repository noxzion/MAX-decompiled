package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.MediaStore;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class bv6 implements gl7, ou3 {
    public static final String I0 = gl7.class.getSimpleName();
    public final bc A0;
    public final AtomicInteger B0;
    public g37 C0;
    public final AtomicInteger D0;
    public final ConcurrentHashMap E0;
    public final ConcurrentHashMap F0;
    public qod G0;
    public final Object H0;
    public final t97 X;
    public final grd Y;
    public final ik5 Z;
    public final /* synthetic */ ContextScope a;
    public final ku3 b;
    public final pae c;
    public final ContentResolver o;
    public final grd w0;
    public final grd x0;
    public final ik5 y0;
    public final grd z0;

    public bv6(Context context, ku3 ku3Var, pae paeVar, t97 t97Var) {
        this.a = n1g.a(x87.c().plus(((n3a) paeVar).b()));
        this.b = ku3Var;
        this.c = paeVar;
        this.o = context.getContentResolver();
        this.X = t97Var;
        grd grdVarA = hrd.a(new o46(k46.a, 0, false, true));
        this.Y = grdVarA;
        this.Z = new ik5(new t0c(grdVarA), 6);
        this.w0 = hrd.a(new o46(l46.a, 0, false, false));
        grd grdVarA2 = hrd.a(new o46(j46.a, 0, false, true));
        this.x0 = grdVarA2;
        this.y0 = new ik5(new t0c(grdVarA2), 7);
        grd grdVarA3 = hrd.a(null);
        this.z0 = grdVarA3;
        this.A0 = new bc(new ik5(grdVarA3, 2), 24, this);
        this.B0 = new AtomicInteger(0);
        this.D0 = new AtomicInteger(-1);
        this.E0 = new ConcurrentHashMap();
        this.F0 = new ConcurrentHashMap();
        bx3 bx3Var = new bx3(this);
        Iterator it = p23.B(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, MediaStore.Images.Media.INTERNAL_CONTENT_URI, MediaStore.Video.Media.INTERNAL_CONTENT_URI).iterator();
        while (it.hasNext()) {
            try {
                this.o.registerContentObserver((Uri) it.next(), true, bx3Var);
            } catch (Throwable th) {
                this.b.g(bw4.a, th);
            }
        }
        new ez2(this, this.b, new nfc(17, this), this.c, new gz3(21, this));
        this.H0 = new Object();
    }

    public static final Object a(n46 n46Var, bv6 bv6Var, Continuation continuation) {
        return xs7.U(((n3a) bv6Var.c).b(), new zu6(n46Var, bv6Var, null), continuation);
    }

    public final boolean b(o46 o46Var) {
        List list;
        return (o46Var.b == 0 || (list = (List) this.E0.get(o46Var.a)) == null || list.size() >= o46Var.b) ? false : true;
    }

    public final List c(n46 n46Var) {
        List list = (List) this.E0.get(n46Var);
        return list == null ? hw4.a : list;
    }

    public final Object d(o46 o46Var, int i, Continuation continuation) {
        return xs7.U(((n3a) this.c).b(), new qu6(o46Var, i, this, null), continuation);
    }

    public final void e() {
        qod qodVar;
        synchronized (this.H0) {
            try {
                udd.q(I0, "onContentChanged()");
                qod qodVar2 = this.G0;
                if (qodVar2 != null && qodVar2.isActive() && (qodVar = this.G0) != null) {
                    qodVar.cancel((CancellationException) null);
                }
                this.G0 = xs7.E(this, this.b, null, new ru6(this, null), 2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        g37 g37Var = this.C0;
        AtomicInteger atomicInteger = this.B0;
        String str = I0;
        if (g37Var != null) {
            int i = atomicInteger.get();
            g37 g37Var2 = this.C0;
            Boolean boolValueOf = g37Var2 != null ? Boolean.valueOf(g37Var2.isActive()) : null;
            g37 g37Var3 = this.C0;
            udd.q(str, "prefetch " + i + " is not null, prefetchJob.isActive = " + boolValueOf + ", prefetchJob.isCompleted = " + (g37Var3 != null ? Boolean.valueOf(g37Var3.isCompleted()) : null));
            return;
        }
        if (!((qna) this.X.getValue()).c()) {
            udd.q(str, "permission is not granted");
            return;
        }
        final int iIncrementAndGet = atomicInteger.incrementAndGet();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        udd.q(str, "prefetch " + iIncrementAndGet + " start");
        qod qodVarE = xs7.E(this, this.b, null, new vu6(this, iIncrementAndGet, null), 2);
        qodVarE.invokeOnCompletion(new u16() { // from class: bu6
            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                Throwable th = (Throwable) obj;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                String str2 = bv6.I0;
                int i2 = iIncrementAndGet;
                if (th == null) {
                    udd.q(str2, "prefetch " + i2 + " completed, all time = " + jElapsedRealtime2 + "ms");
                } else {
                    udd.s(str2, "prefetch " + i2 + " completion error, all time = " + jElapsedRealtime2 + "ms", th);
                }
                return jue.a;
            }
        });
        this.C0 = qodVarE;
    }

    @Override // defpackage.ou3
    public final hu3 getCoroutineContext() {
        return this.a.getCoroutineContext();
    }
}
