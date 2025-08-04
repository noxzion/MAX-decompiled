package defpackage;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.muxer.Muxer$MuxerException;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class oqe {
    public final Context a;
    public final j93 b;
    public final boolean c;
    public final ydc d;
    public final k2e e;
    public final zd6 f;
    public final z7e g;
    public final long h;
    public final HandlerThread i;
    public final h8e j;
    public final ArrayList k;
    public final Object l;
    public final stf m;
    public final ArrayList n;
    public final ad9 o;
    public final ga3 p;
    public final Object q;
    public final Object r;
    public final ii5 s;
    public boolean t;
    public long u;
    public int v;
    public RuntimeException w;
    public int x;
    public int y;
    public volatile boolean z;

    public oqe(Context context, j93 j93Var, iqe iqeVar, ys ysVar, gf6 gf6Var, k4f k4fVar, l13 l13Var, ad9 ad9Var, k2e k2eVar, s39 s39Var, zd6 zd6Var, pv0 pv0Var, z7e z7eVar, long j) {
        ws6 ws6Var;
        int i;
        this.a = context;
        this.b = j93Var;
        this.d = new ydc(l13Var);
        this.e = k2eVar;
        this.f = zd6Var;
        this.g = z7eVar;
        this.h = j;
        this.o = ad9Var;
        Integer.toHexString(System.identityHashCode(this));
        int i2 = oze.a;
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.i = handlerThread;
        handlerThread.start();
        this.k = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.l = new Object();
        stf stfVar = new stf();
        stfVar.a = new ArrayList();
        for (int i3 = 0; i3 < j93Var.a.size(); i3++) {
            ((ArrayList) stfVar.a).add(new lqe());
        }
        stfVar.b = new SparseArray();
        stfVar.c = new SparseArray();
        stfVar.o = new SparseArray();
        this.m = stfVar;
        int i4 = 0;
        while (true) {
            ws6Var = j93Var.a;
            if (i4 >= ws6Var.size()) {
                break;
            }
            nqe nqeVar = new nqe(this, i4, j93Var, iqeVar, gf6Var, k4fVar, s39Var, pv0Var);
            hs4 hs4Var = (hs4) ws6Var.get(i4);
            this.k.add(new fyc(hs4Var, j93Var.d, ysVar, new s93(iqeVar.d, j93Var.h), nqeVar, z7eVar, looper));
            if (hs4Var.b) {
                i = 1;
            } else {
                i = 1;
                this.v++;
            }
            i4 += i;
        }
        this.c = this.v != ws6Var.size();
        this.q = new Object();
        this.p = new ga3(1, false);
        this.r = new Object();
        this.s = new ii5(9);
        this.n = new ArrayList();
        this.j = z7eVar.a(looper, new fi4(6, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqe.c():void");
    }

    public final void d(int i, ExportException exportException) {
        int i2 = 0;
        int i3 = 4;
        ts6 ts6Var = new ts6(4);
        for (int i4 = 0; i4 < this.k.size(); i4++) {
            fyc fycVar = (fyc) this.k.get(i4);
            fycVar.h();
            ts6Var.e(fycVar.j.j());
        }
        boolean z = i == 1;
        boolean z2 = this.z;
        ExportException exportExceptionD = null;
        if (!this.z) {
            this.z = true;
            synchronized (this.r) {
                this.x = 0;
                this.y = 0;
            }
            Integer.toHexString(System.identityHashCode(this));
            int i5 = oze.a;
            g78.b();
            for (int i6 = 0; i6 < this.n.size(); i6++) {
                try {
                    ((qjc) this.n.get(i6)).o();
                } catch (RuntimeException e) {
                    if (exportExceptionD == null) {
                        exportExceptionD = ExportException.e(e);
                        this.w = e;
                    }
                }
            }
            for (int i7 = 0; i7 < this.k.size(); i7++) {
                try {
                    ((fyc) this.k.get(i7)).release();
                } catch (RuntimeException e2) {
                    if (exportExceptionD == null) {
                        exportExceptionD = ExportException.e(e2);
                        this.w = e2;
                    }
                }
            }
            try {
                ad9 ad9Var = this.o;
                if (i != 0) {
                    if (i == 1) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                        if (i != 2) {
                            throw new IllegalStateException(wn6.h(i, "Unexpected end reason "));
                        }
                    }
                }
                ad9Var.c(i2);
            } catch (Muxer$MuxerException e3) {
                if (exportExceptionD == null) {
                    exportExceptionD = ExportException.d(e3, 7001);
                }
            } catch (RuntimeException e4) {
                if (exportExceptionD == null) {
                    ExportException exportExceptionE = ExportException.e(e4);
                    this.w = e4;
                    exportExceptionD = exportExceptionE;
                }
            }
            h8e h8eVar = this.j;
            HandlerThread handlerThread = this.i;
            Objects.requireNonNull(handlerThread);
            h8eVar.d(new pfe(5, handlerThread));
        }
        if (z) {
            this.p.g();
            return;
        }
        if (exportException == null) {
            exportException = exportExceptionD;
        }
        if (exportException != null) {
            if (z2) {
                return;
            }
            oyb.k(((h8e) this.f).a.post(new ncd(this, ts6Var, exportException, 7)));
            return;
        }
        if (z2) {
            return;
        }
        oyb.k(((h8e) this.f).a.post(new zbe(this, i3, ts6Var)));
    }

    public final int e(ii5 ii5Var) {
        int i;
        if (this.z) {
            return 0;
        }
        synchronized (this.r) {
            try {
                i = this.x;
                if (i == 2) {
                    ii5Var.b = this.y;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final void f(qjc qjcVar) {
        this.n.add(qjcVar);
        if (this.t) {
            return;
        }
        this.j.f(3);
        this.t = true;
    }

    public final void g() {
        oyb.j("Internal thread is dead.", this.i.isAlive());
    }
}
