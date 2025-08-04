package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class rgb implements fj7 {
    public vjc B0;
    public boolean C0;
    public final /* synthetic */ xgb D0;
    public final h75 X;
    public final ga3 Y;
    public final Uri b;
    public final esd c;
    public final it4 o;
    public volatile boolean w0;
    public long y0;
    public final le4 Z = new le4();
    public boolean x0 = true;
    public long A0 = -1;
    public final long a = xi7.h.getAndIncrement();
    public xz3 z0 = b(0);

    public rgb(xgb xgbVar, Uri uri, oz3 oz3Var, it4 it4Var, h75 h75Var, ga3 ga3Var) {
        this.D0 = xgbVar;
        this.b = uri;
        this.c = new esd(oz3Var);
        this.o = it4Var;
        this.X = h75Var;
        this.Y = ga3Var;
    }

    @Override // defpackage.fj7
    public final void a() {
        this.w0 = true;
    }

    public final xz3 b(long j) {
        Collections.emptyMap();
        String str = this.D0.x0;
        Map map = xgb.b1;
        Uri uri = this.b;
        if (uri != null) {
            return new xz3(uri, 0L, 1, null, map, j, -1L, str, 6, null);
        }
        throw new IllegalStateException("The uri must be set.");
    }

    @Override // defpackage.fj7
    public final void load() {
        oz3 ko6Var;
        int i;
        int i2 = 0;
        while (i2 == 0 && !this.w0) {
            try {
                long j = this.Z.a;
                xz3 xz3VarB = b(j);
                this.z0 = xz3VarB;
                long jN = this.c.N(xz3VarB);
                this.A0 = jN;
                if (jN != -1) {
                    this.A0 = jN + j;
                }
                this.D0.G0 = oo6.a(this.c.a.a());
                esd esdVar = this.c;
                oo6 oo6Var = this.D0.G0;
                if (oo6Var == null || (i = oo6Var.Y) == -1) {
                    ko6Var = esdVar;
                } else {
                    ko6Var = new ko6(esdVar, i, this);
                    xgb xgbVar = this.D0;
                    xgbVar.getClass();
                    vjc vjcVarT = xgbVar.t(new vgb(0, true));
                    this.B0 = vjcVarT;
                    vjcVarT.d(xgb.c1);
                }
                long jI = j;
                this.o.p(ko6Var, this.b, this.c.a.a(), j, this.A0, this.X);
                if (this.D0.G0 != null) {
                    d75 d75Var = (d75) this.o.b;
                    if (d75Var instanceof l79) {
                        ((l79) d75Var).r = true;
                    }
                }
                if (this.x0) {
                    it4 it4Var = this.o;
                    long j2 = this.y0;
                    d75 d75Var2 = (d75) it4Var.b;
                    d75Var2.getClass();
                    d75Var2.d(jI, j2);
                    this.x0 = false;
                }
                while (true) {
                    long j3 = jI;
                    while (i2 == 0 && !this.w0) {
                        try {
                            this.Y.a();
                            it4 it4Var2 = this.o;
                            le4 le4Var = this.Z;
                            d75 d75Var3 = (d75) it4Var2.b;
                            d75Var3.getClass();
                            q74 q74Var = (q74) it4Var2.c;
                            q74Var.getClass();
                            i2 = d75Var3.i(q74Var, le4Var);
                            jI = this.o.i();
                            if (jI > this.D0.y0 + j3) {
                                ga3 ga3Var = this.Y;
                                synchronized (ga3Var) {
                                    ga3Var.b = false;
                                }
                                xgb xgbVar2 = this.D0;
                                xgbVar2.E0.post(xgbVar2.D0);
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    break;
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.o.i() != -1) {
                    this.Z.a = this.o.i();
                }
                bm3.f(this.c);
            } catch (Throwable th) {
                if (i2 != 1 && this.o.i() != -1) {
                    this.Z.a = this.o.i();
                }
                bm3.f(this.c);
                throw th;
            }
        }
    }
}
