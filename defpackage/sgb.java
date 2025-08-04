package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class sgb implements gj7 {
    public bpe A0;
    public boolean B0;
    public final /* synthetic */ ygb C0;
    public final i75 X;
    public final ga3 Y;
    public final Uri b;
    public final fsd c;
    public final ul7 o;
    public volatile boolean w0;
    public long y0;
    public final le4 Z = new le4();
    public boolean x0 = true;
    public final long a = yi7.b.getAndIncrement();
    public yz3 z0 = b(0);

    public sgb(ygb ygbVar, Uri uri, qz3 qz3Var, ul7 ul7Var, i75 i75Var, ga3 ga3Var) {
        this.C0 = ygbVar;
        this.b = uri;
        this.c = new fsd(qz3Var);
        this.o = ul7Var;
        this.X = i75Var;
        this.Y = ga3Var;
    }

    @Override // defpackage.gj7
    public final void a() {
        this.w0 = true;
    }

    public final yz3 b(long j) {
        Collections.emptyMap();
        String str = this.C0.x0;
        Map map = ygb.d1;
        Uri uri = this.b;
        oyb.m(uri, "The uri must be set.");
        return new yz3(uri, 0L, 1, null, map, j, -1L, str, 6, null);
    }

    @Override // defpackage.gj7
    public final void load() {
        qz3 lo6Var;
        e75 e75Var;
        int i;
        int iG = 0;
        while (iG == 0 && !this.w0) {
            try {
                long j = this.Z.a;
                yz3 yz3VarB = b(j);
                this.z0 = yz3VarB;
                long jG = this.c.G(yz3VarB);
                if (this.w0) {
                    if (iG != 1 && this.o.v() != -1) {
                        this.Z.a = this.o.v();
                    }
                    vx3.i(this.c);
                    return;
                }
                if (jG != -1) {
                    jG += j;
                    ygb ygbVar = this.C0;
                    ygbVar.F0.post(new pgb(ygbVar, 0));
                }
                long j2 = jG;
                this.C0.H0 = po6.a(this.c.a.a());
                fsd fsdVar = this.c;
                po6 po6Var = this.C0.H0;
                if (po6Var == null || (i = po6Var.Y) == -1) {
                    lo6Var = fsdVar;
                } else {
                    lo6Var = new lo6(fsdVar, i, this);
                    ygb ygbVar2 = this.C0;
                    ygbVar2.getClass();
                    bpe bpeVarY = ygbVar2.y(new wgb(0, true));
                    this.A0 = bpeVarY;
                    bpeVarY.e(ygb.e1);
                }
                long jV = j;
                this.o.z(lo6Var, this.b, this.c.a.a(), j, j2, this.X);
                if (this.C0.H0 != null && (e75Var = (e75) this.o.b) != null) {
                    e75 e75VarM = e75Var.m();
                    if (e75VarM instanceof m79) {
                        ((m79) e75VarM).G0 = true;
                    }
                }
                if (this.x0) {
                    ul7 ul7Var = this.o;
                    long j3 = this.y0;
                    e75 e75Var2 = (e75) ul7Var.b;
                    e75Var2.getClass();
                    e75Var2.d(jV, j3);
                    this.x0 = false;
                }
                while (true) {
                    long j4 = jV;
                    while (iG == 0 && !this.w0) {
                        try {
                            this.Y.a();
                            ul7 ul7Var2 = this.o;
                            le4 le4Var = this.Z;
                            e75 e75Var3 = (e75) ul7Var2.b;
                            e75Var3.getClass();
                            r74 r74Var = (r74) ul7Var2.c;
                            r74Var.getClass();
                            iG = e75Var3.g(r74Var, le4Var);
                            jV = this.o.v();
                            if (jV > this.C0.y0 + j4) {
                                break;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    this.Y.c();
                    ygb ygbVar3 = this.C0;
                    ygbVar3.F0.post(ygbVar3.E0);
                }
                if (iG == 1) {
                    iG = 0;
                } else if (this.o.v() != -1) {
                    this.Z.a = this.o.v();
                }
                vx3.i(this.c);
            } catch (Throwable th) {
                if (iG != 1 && this.o.v() != -1) {
                    this.Z.a = this.o.v();
                }
                vx3.i(this.c);
                throw th;
            }
        }
    }
}
