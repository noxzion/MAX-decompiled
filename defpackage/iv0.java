package defpackage;

import android.net.Uri;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.cache.Cache$CacheException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class iv0 implements qz3 {
    public qz3 A0;
    public long B0;
    public long C0;
    public long D0;
    public pgd E0;
    public boolean F0;
    public boolean G0;
    public long H0;
    public final pv0 X;
    public final boolean Y;
    public final boolean Z;
    public final av0 a;
    public final qz3 b;
    public final qee c;
    public final qz3 o;
    public final boolean w0;
    public Uri x0;
    public yz3 y0;
    public yz3 z0;

    public iv0(av0 av0Var, qz3 qz3Var, qz3 qz3Var2, ev0 ev0Var, int i) {
        pv0 pv0Var = pv0.c;
        this.a = av0Var;
        this.b = qz3Var2;
        this.X = pv0Var;
        this.Y = (i & 1) != 0;
        this.Z = (i & 2) != 0;
        this.w0 = (i & 4) != 0;
        if (qz3Var != null) {
            this.o = qz3Var;
            this.c = ev0Var != null ? new qee(qz3Var, ev0Var) : null;
        } else {
            this.o = gxa.a;
            this.c = null;
        }
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) {
        av0 av0Var = this.a;
        try {
            String strG = this.X.g(yz3Var);
            long j = yz3Var.f;
            wz3 wz3VarA = yz3Var.a();
            wz3VarA.i = strG;
            yz3 yz3VarB = wz3VarA.b();
            this.y0 = yz3VarB;
            Uri uri = yz3VarB.a;
            byte[] bArr = (byte[]) ((mgd) av0Var).i(strG).b.get("exo_redir");
            Uri uri2 = null;
            String str = bArr != null ? new String(bArr, f22.c) : null;
            if (str != null) {
                uri2 = Uri.parse(str);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.x0 = uri;
            this.C0 = j;
            boolean z = this.Z;
            long j2 = yz3Var.g;
            boolean z2 = (z && this.F0) || (this.w0 && j2 == -1);
            this.G0 = z2;
            if (z2) {
                this.D0 = -1L;
            } else {
                long jA = zp3.a(((mgd) av0Var).i(strG));
                this.D0 = jA;
                if (jA != -1) {
                    long j3 = jA - j;
                    this.D0 = j3;
                    if (j3 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            if (j2 != -1) {
                long j4 = this.D0;
                this.D0 = j4 == -1 ? j2 : Math.min(j4, j2);
            }
            long j5 = this.D0;
            if (j5 > 0 || j5 == -1) {
                c(yz3VarB, false);
            }
            return j2 != -1 ? j2 : this.D0;
        } catch (Throwable th) {
            if (this.A0 == this.b || (th instanceof Cache$CacheException)) {
                this.F0 = true;
            }
            throw th;
        }
    }

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        cqeVar.getClass();
        this.b.H(cqeVar);
        this.o.H(cqeVar);
    }

    @Override // defpackage.qz3
    public final Map a() {
        return (this.A0 == this.b) ^ true ? this.o.a() : Collections.emptyMap();
    }

    public final void b() {
        av0 av0Var = this.a;
        qz3 qz3Var = this.A0;
        if (qz3Var == null) {
            return;
        }
        try {
            qz3Var.close();
        } finally {
            this.z0 = null;
            this.A0 = null;
            pgd pgdVar = this.E0;
            if (pgdVar != null) {
                ((mgd) av0Var).k(pgdVar);
                this.E0 = null;
            }
        }
    }

    public final void c(yz3 yz3Var, boolean z) throws InterruptedIOException {
        pgd pgdVarO;
        yz3 yz3VarB;
        qz3 qz3Var;
        String str = yz3Var.h;
        int i = oze.a;
        if (this.G0) {
            pgdVarO = null;
        } else if (this.Y) {
            try {
                av0 av0Var = this.a;
                long j = this.C0;
                long j2 = this.D0;
                mgd mgdVar = (mgd) av0Var;
                synchronized (mgdVar) {
                    mgdVar.d();
                    while (true) {
                        pgdVarO = mgdVar.o(j, str, j2);
                        if (pgdVarO != null) {
                            break;
                        } else {
                            mgdVar.wait();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            pgdVarO = ((mgd) this.a).o(this.C0, str, this.D0);
        }
        if (pgdVarO == null) {
            qz3Var = this.o;
            wz3 wz3VarA = yz3Var.a();
            wz3VarA.g = this.C0;
            wz3VarA.h = this.D0;
            yz3VarB = wz3VarA.b();
        } else if (pgdVarO.o) {
            Uri uriFromFile = Uri.fromFile(pgdVarO.X);
            long j3 = pgdVarO.b;
            long j4 = this.C0 - j3;
            long jMin = pgdVarO.c - j4;
            pgd pgdVar = pgdVarO;
            long j5 = this.D0;
            if (j5 != -1) {
                jMin = Math.min(jMin, j5);
            }
            wz3 wz3VarA2 = yz3Var.a();
            wz3VarA2.b = uriFromFile;
            wz3VarA2.c = j3;
            wz3VarA2.g = j4;
            wz3VarA2.h = jMin;
            yz3VarB = wz3VarA2.b();
            qz3Var = this.b;
            pgdVarO = pgdVar;
        } else {
            long jMin2 = pgdVarO.c;
            if (jMin2 == -1) {
                jMin2 = this.D0;
            } else {
                long j6 = this.D0;
                if (j6 != -1) {
                    jMin2 = Math.min(jMin2, j6);
                }
            }
            wz3 wz3VarA3 = yz3Var.a();
            wz3VarA3.g = this.C0;
            wz3VarA3.h = jMin2;
            yz3VarB = wz3VarA3.b();
            qz3Var = this.c;
            if (qz3Var == null) {
                qz3Var = this.o;
                ((mgd) this.a).k(pgdVarO);
                pgdVarO = null;
            }
        }
        this.H0 = (this.G0 || qz3Var != this.o) ? Long.MAX_VALUE : this.C0 + 102400;
        if (z) {
            oyb.k(this.A0 == this.o);
            if (qz3Var == this.o) {
                return;
            }
            try {
                b();
            } finally {
            }
        }
        if (pgdVarO != null && (!pgdVarO.o)) {
            this.E0 = pgdVarO;
        }
        this.A0 = qz3Var;
        this.z0 = yz3VarB;
        this.B0 = 0L;
        long jG = qz3Var.G(yz3VarB);
        nu7 nu7Var = new nu7(13, false);
        if (yz3VarB.g == -1 && jG != -1) {
            this.D0 = jG;
            nu7Var.j(Long.valueOf(this.C0 + jG), "exo_len");
        }
        if (!(this.A0 == this.b)) {
            Uri uri = qz3Var.getUri();
            this.x0 = uri;
            Uri uri2 = yz3Var.a.equals(uri) ^ true ? this.x0 : null;
            if (uri2 == null) {
                ((ArrayList) nu7Var.b).add("exo_redir");
                ((HashMap) nu7Var.a).remove("exo_redir");
            } else {
                nu7Var.j(uri2.toString(), "exo_redir");
            }
        }
        if (this.A0 == this.c) {
            ((mgd) this.a).c(str, nu7Var);
        }
    }

    @Override // defpackage.qz3
    public final void close() {
        this.y0 = null;
        this.x0 = null;
        this.C0 = 0L;
        try {
            b();
        } catch (Throwable th) {
            if (this.A0 == this.b || (th instanceof Cache$CacheException)) {
                this.F0 = true;
            }
            throw th;
        }
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        return this.x0;
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        qz3 qz3Var = this.b;
        if (i2 == 0) {
            return 0;
        }
        if (this.D0 == 0) {
            return -1;
        }
        yz3 yz3Var = this.y0;
        yz3Var.getClass();
        yz3 yz3Var2 = this.z0;
        yz3Var2.getClass();
        try {
            if (this.C0 >= this.H0) {
                c(yz3Var, true);
            }
            qz3 qz3Var2 = this.A0;
            qz3Var2.getClass();
            int i4 = qz3Var2.read(bArr, i, i2);
            if (i4 != -1) {
                long j = i4;
                this.C0 += j;
                this.B0 += j;
                long j2 = this.D0;
                if (j2 != -1) {
                    this.D0 = j2 - j;
                }
                return i4;
            }
            qz3 qz3Var3 = this.A0;
            if (!(qz3Var3 == qz3Var)) {
                i3 = i4;
                long j3 = yz3Var2.g;
                if (j3 == -1 || this.B0 < j3) {
                    String str = yz3Var.h;
                    int i5 = oze.a;
                    this.D0 = 0L;
                    if (!(qz3Var3 == this.c)) {
                        return i3;
                    }
                    nu7 nu7Var = new nu7(13, false);
                    nu7Var.j(Long.valueOf(this.C0), "exo_len");
                    ((mgd) this.a).c(str, nu7Var);
                    return i3;
                }
            } else {
                i3 = i4;
            }
            long j4 = this.D0;
            if (j4 <= 0 && j4 != -1) {
                return i3;
            }
            b();
            c(yz3Var, false);
            return read(bArr, i, i2);
        } catch (Throwable th) {
            if (this.A0 == qz3Var || (th instanceof Cache$CacheException)) {
                this.F0 = true;
            }
            throw th;
        }
    }
}
