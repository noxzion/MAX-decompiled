package defpackage;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import androidx.work.WorkRequest;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ygb implements s88, i75, dj7, ij7, ujc {
    public static final Map d1;
    public static final xu5 e1;
    public final ul7 B0;
    public q88 G0;
    public po6 H0;
    public boolean K0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public nxc O0;
    public vtc P0;
    public long Q0;
    public boolean R0;
    public boolean T0;
    public boolean U0;
    public int V0;
    public boolean W0;
    public final jn X;
    public long X0;
    public final fo4 Y;
    public final dhb Z;
    public boolean Z0;
    public final Uri a;
    public int a1;
    public final qz3 b;
    public boolean b1;
    public final no4 c;
    public boolean c1;
    public final mk9 o;
    public final l34 w0;
    public final String x0;
    public final long y0;
    public final long z0;
    public final ul7 A0 = new ul7("ProgressiveMediaPeriod", 1);
    public final ga3 C0 = new ga3(false, 1);
    public final pgb D0 = new pgb(this, 1);
    public final pgb E0 = new pgb(this, 2);
    public final Handler F0 = oze.o(null);
    public wgb[] J0 = new wgb[0];
    public wjc[] I0 = new wjc[0];
    public long Y0 = -9223372036854775807L;
    public int S0 = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        d1 = Collections.unmodifiableMap(map);
        uu5 uu5Var = new uu5();
        uu5Var.a = "icy";
        uu5Var.m = c49.l("application/x-icy");
        e1 = uu5Var.a();
    }

    public ygb(Uri uri, qz3 qz3Var, ul7 ul7Var, no4 no4Var, fo4 fo4Var, mk9 mk9Var, jn jnVar, dhb dhbVar, l34 l34Var, String str, int i, long j) {
        this.a = uri;
        this.b = qz3Var;
        this.c = no4Var;
        this.Y = fo4Var;
        this.o = mk9Var;
        this.X = jnVar;
        this.Z = dhbVar;
        this.w0 = l34Var;
        this.x0 = str;
        this.y0 = i;
        this.B0 = ul7Var;
        this.z0 = j;
    }

    public final boolean A() {
        return this.U0 || n();
    }

    @Override // defpackage.i75
    /* renamed from: B */
    public final bpe mo130B(int i, int i2) {
        return y(new wgb(i, false));
    }

    @Override // defpackage.dj7
    public final void E(gj7 gj7Var, long j, long j2) {
        vtc vtcVar;
        sgb sgbVar = (sgb) gj7Var;
        if (this.Q0 == -9223372036854775807L && (vtcVar = this.P0) != null) {
            boolean zC = vtcVar.c();
            long j3 = j(true);
            long j4 = j3 == Long.MIN_VALUE ? 0L : j3 + WorkRequest.MIN_BACKOFF_MILLIS;
            this.Q0 = j4;
            this.Z.v(j4, zC, this.R0);
        }
        Uri uri = sgbVar.c.c;
        yi7 yi7Var = new yi7(j2);
        this.o.getClass();
        this.X.z(yi7Var, 1, -1, null, 0, null, sgbVar.y0, this.Q0);
        this.b1 = true;
        q88 q88Var = this.G0;
        q88Var.getClass();
        q88Var.j(this);
    }

    @Override // defpackage.i75
    public final void M(vtc vtcVar) {
        this.F0.post(new hg9(this, 24, vtcVar));
    }

    @Override // defpackage.dj7
    public final sz0 U(gj7 gj7Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        sz0 sz0Var;
        vtc vtcVar;
        sgb sgbVar = (sgb) gj7Var;
        Uri uri = sgbVar.c.c;
        yi7 yi7Var = new yi7(j2);
        int i2 = oze.a;
        this.o.getClass();
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException)) {
            jMin = -9223372036854775807L;
            break;
        }
        int i3 = DataSourceException.b;
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).a == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
        }
        jMin = Math.min((i - 1) * 1000, 5000);
        if (jMin == -9223372036854775807L) {
            sz0Var = ul7.Y;
        } else {
            int iE = e();
            int i4 = iE > this.a1 ? 1 : 0;
            if (this.W0 || !((vtcVar = this.P0) == null || vtcVar.f() == -9223372036854775807L)) {
                this.a1 = iE;
            } else if (!this.L0 || A()) {
                this.U0 = this.L0;
                this.X0 = 0L;
                this.a1 = 0;
                for (wjc wjcVar : this.I0) {
                    wjcVar.y(false);
                }
                sgbVar.Z.a = 0L;
                sgbVar.y0 = 0L;
                sgbVar.x0 = true;
                sgbVar.B0 = false;
            } else {
                this.Z0 = true;
                sz0Var = ul7.X;
            }
            sz0Var = new sz0(jMin, i4, 5, false);
        }
        sz0 sz0Var2 = sz0Var;
        this.X.B(yi7Var, 1, -1, null, 0, null, sgbVar.y0, this.Q0, iOException, !sz0Var2.a());
        return sz0Var2;
    }

    @Override // defpackage.ij7
    public final void a() {
        for (wjc wjcVar : this.I0) {
            wjcVar.y(true);
            zn4 zn4Var = wjcVar.h;
            if (zn4Var != null) {
                zn4Var.f(wjcVar.e);
                wjcVar.h = null;
                wjcVar.g = null;
            }
        }
        ul7 ul7Var = this.B0;
        e75 e75Var = (e75) ul7Var.b;
        if (e75Var != null) {
            e75Var.release();
            ul7Var.b = null;
        }
        ul7Var.c = null;
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.A0.A() && this.C0.e();
    }

    @Override // defpackage.ujc
    public final void c() {
        this.F0.post(this.D0);
    }

    public final void d() {
        oyb.k(this.L0);
        this.O0.getClass();
        this.P0.getClass();
    }

    public final int e() {
        int i = 0;
        for (wjc wjcVar : this.I0) {
            i += wjcVar.q + wjcVar.p;
        }
        return i;
    }

    @Override // defpackage.kyc
    public final long f() {
        return r();
    }

    @Override // defpackage.s88
    public final long g(g55[] g55VarArr, boolean[] zArr, yjc[] yjcVarArr, boolean[] zArr2, long j) {
        boolean[] zArr3;
        g55 g55Var;
        d();
        nxc nxcVar = this.O0;
        woe woeVar = (woe) nxcVar.a;
        int i = this.V0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = g55VarArr.length;
            zArr3 = (boolean[]) nxcVar.c;
            if (i3 >= length) {
                break;
            }
            yjc yjcVar = yjcVarArr[i3];
            if (yjcVar != null && (g55VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((ugb) yjcVar).a;
                oyb.k(zArr3[i4]);
                this.V0--;
                zArr3[i4] = false;
                yjcVarArr[i3] = null;
            }
            i3++;
        }
        boolean z = !this.T0 ? j == 0 || this.N0 : i != 0;
        for (int i5 = 0; i5 < g55VarArr.length; i5++) {
            if (yjcVarArr[i5] == null && (g55Var = g55VarArr[i5]) != null) {
                oyb.k(g55Var.length() == 1);
                oyb.k(g55Var.f(0) == 0);
                int iB = woeVar.b(g55Var.a());
                oyb.k(!zArr3[iB]);
                this.V0++;
                zArr3[iB] = true;
                yjcVarArr[i5] = new ugb(this, iB);
                zArr2[i5] = true;
                if (!z) {
                    wjc wjcVar = this.I0[iB];
                    z = (wjcVar.n() == 0 || wjcVar.A(j, true)) ? false : true;
                }
            }
        }
        if (this.V0 == 0) {
            this.Z0 = false;
            this.U0 = false;
            ul7 ul7Var = this.A0;
            if (ul7Var.A()) {
                wjc[] wjcVarArr = this.I0;
                int length2 = wjcVarArr.length;
                while (i2 < length2) {
                    wjcVarArr[i2].h();
                    i2++;
                }
                ul7Var.s();
            } else {
                this.b1 = false;
                for (wjc wjcVar2 : this.I0) {
                    wjcVar2.y(false);
                }
            }
        } else if (z) {
            j = k(j);
            while (i2 < yjcVarArr.length) {
                if (yjcVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.T0 = true;
        return j;
    }

    @Override // defpackage.s88
    public final long h(long j, xtc xtcVar) {
        d();
        if (!this.P0.c()) {
            return 0L;
        }
        ttc ttcVarE = this.P0.e(j);
        return xtcVar.a(j, ttcVarE.a.a, ttcVarE.b.a);
    }

    @Override // defpackage.s88
    public final void i() throws IOException {
        int iK = this.o.k(this.S0);
        ul7 ul7Var = this.A0;
        IOException iOException = (IOException) ul7Var.c;
        if (iOException != null) {
            throw iOException;
        }
        ej7 ej7Var = (ej7) ul7Var.b;
        if (ej7Var != null) {
            if (iK == Integer.MIN_VALUE) {
                iK = ej7Var.b;
            }
            IOException iOException2 = ej7Var.o;
            if (iOException2 != null && ej7Var.X > iK) {
                throw iOException2;
            }
        }
        if (this.b1 && !this.L0) {
            throw ParserException.a(null, "Loading finished before preparation is complete.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long j(boolean r7) {
        /*
            r6 = this;
            r0 = -9223372036854775808
            r2 = 0
        L3:
            wjc[] r3 = r6.I0
            int r3 = r3.length
            if (r2 >= r3) goto L29
            if (r7 != 0) goto L17
            nxc r3 = r6.O0
            r3.getClass()
            java.lang.Object r3 = r3.c
            boolean[] r3 = (boolean[]) r3
            boolean r3 = r3[r2]
            if (r3 == 0) goto L23
        L17:
            wjc[] r3 = r6.I0
            r3 = r3[r2]
            monitor-enter(r3)
            long r4 = r3.v     // Catch: java.lang.Throwable -> L26
            monitor-exit(r3)
            long r0 = java.lang.Math.max(r0, r4)
        L23:
            int r2 = r2 + 1
            goto L3
        L26:
            r6 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            throw r6
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ygb.j(boolean):long");
    }

    @Override // defpackage.s88
    public final long k(long j) {
        boolean z;
        d();
        boolean[] zArr = (boolean[]) this.O0.b;
        if (!this.P0.c()) {
            j = 0;
        }
        this.U0 = false;
        this.X0 = j;
        if (n()) {
            this.Y0 = j;
            return j;
        }
        int i = this.S0;
        ul7 ul7Var = this.A0;
        if (i != 7 && (this.b1 || ul7Var.A())) {
            int length = this.I0.length;
            for (int i2 = 0; i2 < length; i2++) {
                wjc wjcVar = this.I0[i2];
                if (!(this.N0 ? wjcVar.z(wjcVar.q) : wjcVar.A(j, false)) && (zArr[i2] || !this.M0)) {
                    z = false;
                    break;
                }
            }
            z = true;
            if (z) {
                return j;
            }
        }
        this.Z0 = false;
        this.Y0 = j;
        this.b1 = false;
        if (ul7Var.A()) {
            for (wjc wjcVar2 : this.I0) {
                wjcVar2.h();
            }
            ul7Var.s();
        } else {
            ul7Var.c = null;
            for (wjc wjcVar3 : this.I0) {
                wjcVar3.y(false);
            }
        }
        return j;
    }

    @Override // defpackage.s88
    public final void l(q88 q88Var, long j) {
        this.G0 = q88Var;
        this.C0.g();
        z();
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        if (this.b1) {
            return false;
        }
        ul7 ul7Var = this.A0;
        if (ul7Var.w() || this.Z0) {
            return false;
        }
        if (this.L0 && this.V0 == 0) {
            return false;
        }
        boolean zG = this.C0.g();
        if (ul7Var.A()) {
            return zG;
        }
        z();
        return true;
    }

    public final boolean n() {
        return this.Y0 != -9223372036854775807L;
    }

    @Override // defpackage.s88
    public final long o() {
        if (!this.U0) {
            return -9223372036854775807L;
        }
        if (!this.b1 && e() <= this.a1) {
            return -9223372036854775807L;
        }
        this.U0 = false;
        return this.X0;
    }

    @Override // defpackage.s88
    public final woe p() {
        d();
        return (woe) this.O0.a;
    }

    public final void q() {
        long j;
        int i;
        if (this.c1 || this.L0 || !this.K0 || this.P0 == null) {
            return;
        }
        for (wjc wjcVar : this.I0) {
            if (wjcVar.q() == null) {
                return;
            }
        }
        this.C0.c();
        int length = this.I0.length;
        uoe[] uoeVarArr = new uoe[length];
        boolean[] zArr = new boolean[length];
        int i2 = 0;
        while (true) {
            j = this.z0;
            if (i2 >= length) {
                break;
            }
            xu5 xu5VarQ = this.I0[i2].q();
            xu5VarQ.getClass();
            String str = xu5VarQ.n;
            boolean zH = c49.h(str);
            boolean z = zH || c49.k(str);
            zArr[i2] = z;
            this.M0 = z | this.M0;
            this.N0 = j != -9223372036854775807L && length == 1 && c49.i(str);
            po6 po6Var = this.H0;
            if (po6Var != null) {
                if (zH || this.J0[i2].b) {
                    a39 a39Var = xu5VarQ.k;
                    a39 a39Var2 = a39Var == null ? new a39(po6Var) : a39Var.a(po6Var);
                    uu5 uu5VarA = xu5VarQ.a();
                    uu5VarA.j = a39Var2;
                    xu5VarQ = new xu5(uu5VarA);
                }
                if (zH && xu5VarQ.g == -1 && xu5VarQ.h == -1 && (i = po6Var.a) != -1) {
                    uu5 uu5VarA2 = xu5VarQ.a();
                    uu5VarA2.g = i;
                    xu5VarQ = new xu5(uu5VarA2);
                }
            }
            int iD = this.c.d(xu5VarQ);
            uu5 uu5VarA3 = xu5VarQ.a();
            uu5VarA3.J = iD;
            uoeVarArr[i2] = new uoe(Integer.toString(i2), uu5VarA3.a());
            i2++;
        }
        woe woeVar = new woe(uoeVarArr);
        nxc nxcVar = new nxc();
        nxcVar.a = woeVar;
        nxcVar.b = zArr;
        int i3 = woeVar.a;
        nxcVar.c = new boolean[i3];
        nxcVar.o = new boolean[i3];
        this.O0 = nxcVar;
        if (this.N0 && this.Q0 == -9223372036854775807L) {
            this.Q0 = j;
            this.P0 = new qgb(this, this.P0);
        }
        this.Z.v(this.Q0, this.P0.c(), this.R0);
        this.L0 = true;
        q88 q88Var = this.G0;
        q88Var.getClass();
        q88Var.c(this);
    }

    @Override // defpackage.kyc
    public final long r() {
        long j;
        boolean z;
        long j2;
        d();
        if (this.b1 || this.V0 == 0) {
            return Long.MIN_VALUE;
        }
        if (n()) {
            return this.Y0;
        }
        if (this.M0) {
            int length = this.I0.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                nxc nxcVar = this.O0;
                if (((boolean[]) nxcVar.b)[i] && ((boolean[]) nxcVar.c)[i]) {
                    wjc wjcVar = this.I0[i];
                    synchronized (wjcVar) {
                        z = wjcVar.w;
                    }
                    if (z) {
                        continue;
                    } else {
                        wjc wjcVar2 = this.I0[i];
                        synchronized (wjcVar2) {
                            j2 = wjcVar2.v;
                        }
                        j = Math.min(j, j2);
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = j(false);
        }
        return j == Long.MIN_VALUE ? this.X0 : j;
    }

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
        if (this.N0) {
            return;
        }
        d();
        if (n()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.O0.c;
        int length = this.I0.length;
        for (int i = 0; i < length; i++) {
            this.I0[i].g(j, z, zArr[i]);
        }
    }

    public final void t(int i) {
        d();
        nxc nxcVar = this.O0;
        boolean[] zArr = (boolean[]) nxcVar.o;
        if (zArr[i]) {
            return;
        }
        xu5 xu5Var = ((woe) nxcVar.a).a(i).d[0];
        this.X.n(c49.g(xu5Var.n), xu5Var, 0, null, this.X0);
        zArr[i] = true;
    }

    @Override // defpackage.kyc
    public final void u(long j) {
    }

    public final void v(int i) {
        d();
        boolean[] zArr = (boolean[]) this.O0.b;
        if (this.Z0 && zArr[i] && !this.I0[i].s(false)) {
            this.Y0 = 0L;
            this.Z0 = false;
            this.U0 = true;
            this.X0 = 0L;
            this.a1 = 0;
            for (wjc wjcVar : this.I0) {
                wjcVar.y(false);
            }
            q88 q88Var = this.G0;
            q88Var.getClass();
            q88Var.j(this);
        }
    }

    @Override // defpackage.i75
    public final void w() {
        this.K0 = true;
        this.F0.post(this.D0);
    }

    @Override // defpackage.dj7
    public final void x(gj7 gj7Var, long j, long j2, boolean z) {
        sgb sgbVar = (sgb) gj7Var;
        Uri uri = sgbVar.c.c;
        yi7 yi7Var = new yi7(j2);
        this.o.getClass();
        this.X.x(yi7Var, 1, -1, null, 0, null, sgbVar.y0, this.Q0);
        if (z) {
            return;
        }
        for (wjc wjcVar : this.I0) {
            wjcVar.y(false);
        }
        if (this.V0 > 0) {
            q88 q88Var = this.G0;
            q88Var.getClass();
            q88Var.j(this);
        }
    }

    public final bpe y(wgb wgbVar) {
        int length = this.I0.length;
        for (int i = 0; i < length; i++) {
            if (wgbVar.equals(this.J0[i])) {
                return this.I0[i];
            }
        }
        if (this.K0) {
            ez3.j0("Extractor added new track (id=" + wgbVar.a + ") after finishing tracks.");
            return new qh4();
        }
        no4 no4Var = this.c;
        no4Var.getClass();
        fo4 fo4Var = this.Y;
        fo4Var.getClass();
        wjc wjcVar = new wjc(this.w0, no4Var, fo4Var);
        wjcVar.f = this;
        int i2 = length + 1;
        wgb[] wgbVarArr = (wgb[]) Arrays.copyOf(this.J0, i2);
        wgbVarArr[length] = wgbVar;
        int i3 = oze.a;
        this.J0 = wgbVarArr;
        wjc[] wjcVarArr = (wjc[]) Arrays.copyOf(this.I0, i2);
        wjcVarArr[length] = wjcVar;
        this.I0 = wjcVarArr;
        return wjcVar;
    }

    public final void z() {
        sgb sgbVar = new sgb(this, this.a, this.b, this.B0, this, this.C0);
        if (this.L0) {
            oyb.k(n());
            long j = this.Q0;
            if (j != -9223372036854775807L && this.Y0 > j) {
                this.b1 = true;
                this.Y0 = -9223372036854775807L;
                return;
            }
            vtc vtcVar = this.P0;
            vtcVar.getClass();
            long j2 = vtcVar.e(this.Y0).a.b;
            long j3 = this.Y0;
            sgbVar.Z.a = j2;
            sgbVar.y0 = j3;
            sgbVar.x0 = true;
            sgbVar.B0 = false;
            for (wjc wjcVar : this.I0) {
                wjcVar.t = this.Y0;
            }
            this.Y0 = -9223372036854775807L;
        }
        this.a1 = e();
        this.X.F(new yi7(sgbVar.a, sgbVar.z0, this.A0.F(sgbVar, this, this.o.k(this.S0))), 1, -1, null, 0, null, sgbVar.y0, this.Q0);
    }
}
