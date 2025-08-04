package defpackage;

import android.net.Uri;
import android.os.Handler;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class xgb implements r88, h75, cj7, hj7, tjc {
    public static final Map b1;
    public static final vu5 c1;
    public final it4 A0;
    public final ogb C0;
    public final ogb D0;
    public p88 F0;
    public oo6 G0;
    public boolean J0;
    public boolean K0;
    public boolean L0;
    public stf M0;
    public utc N0;
    public boolean P0;
    public boolean R0;
    public boolean S0;
    public int T0;
    public long V0;
    public final af8 X;
    public boolean X0;
    public final eo4 Y;
    public int Y0;
    public final chb Z;
    public boolean Z0;
    public final Uri a;
    public boolean a1;
    public final oz3 b;
    public final mo4 c;
    public final lk9 o;
    public final l34 w0;
    public final long y0;
    public final String x0 = null;
    public final jj7 z0 = new jj7("ProgressiveMediaPeriod");
    public final ga3 B0 = new ga3(false, 0);
    public final Handler E0 = mze.m(null);
    public vgb[] I0 = new vgb[0];
    public vjc[] H0 = new vjc[0];
    public long W0 = -9223372036854775807L;
    public long U0 = -1;
    public long O0 = -9223372036854775807L;
    public int Q0 = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        b1 = Collections.unmodifiableMap(map);
        tu5 tu5Var = new tu5();
        tu5Var.a = "icy";
        tu5Var.k = "application/x-icy";
        c1 = tu5Var.a();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [ogb] */
    /* JADX WARN: Type inference failed for: r2v4, types: [ogb] */
    public xgb(Uri uri, oz3 oz3Var, it4 it4Var, mo4 mo4Var, eo4 eo4Var, lk9 lk9Var, af8 af8Var, chb chbVar, l34 l34Var, int i) {
        this.a = uri;
        this.b = oz3Var;
        this.c = mo4Var;
        this.Y = eo4Var;
        this.o = lk9Var;
        this.X = af8Var;
        this.Z = chbVar;
        this.w0 = l34Var;
        this.y0 = i;
        this.A0 = it4Var;
        final int i2 = 0;
        this.C0 = new Runnable(this) { // from class: ogb
            public final /* synthetic */ xgb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.l();
                        break;
                    default:
                        xgb xgbVar = this.b;
                        if (!xgbVar.a1) {
                            p88 p88Var = xgbVar.F0;
                            p88Var.getClass();
                            p88Var.c(xgbVar);
                            break;
                        }
                        break;
                }
            }
        };
        final int i3 = 1;
        this.D0 = new Runnable(this) { // from class: ogb
            public final /* synthetic */ xgb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.b.l();
                        break;
                    default:
                        xgb xgbVar = this.b;
                        if (!xgbVar.a1) {
                            p88 p88Var = xgbVar.F0;
                            p88Var.getClass();
                            p88Var.c(xgbVar);
                            break;
                        }
                        break;
                }
            }
        };
    }

    @Override // defpackage.h75
    public final ape B(int i, int i2) {
        return t(new vgb(i, false));
    }

    @Override // defpackage.r88
    public final long D(long j, wtc wtcVar) {
        d();
        if (!this.N0.c()) {
            return 0L;
        }
        stc stcVarE = this.N0.e(j);
        return wtcVar.a(j, stcVarE.a.a, stcVarE.b.a);
    }

    @Override // defpackage.jyc
    public final boolean F(long j) {
        if (this.Z0) {
            return false;
        }
        jj7 jj7Var = this.z0;
        if (jj7Var.B() || this.X0) {
            return false;
        }
        if (this.K0 && this.T0 == 0) {
            return false;
        }
        boolean zG = this.B0.g();
        if (jj7Var.C()) {
            return zG;
        }
        v();
        return true;
    }

    @Override // defpackage.h75
    public final void K(utc utcVar) {
        this.E0.post(new hg9(this, 23, utcVar));
    }

    @Override // defpackage.r88
    public final void L(p88 p88Var, long j) {
        this.F0 = p88Var;
        this.B0.g();
        v();
    }

    @Override // defpackage.r88
    public final long M(f55[] f55VarArr, boolean[] zArr, xjc[] xjcVarArr, boolean[] zArr2, long j) {
        boolean[] zArr3;
        f55 f55Var;
        d();
        stf stfVar = this.M0;
        voe voeVar = (voe) stfVar.a;
        int i = this.T0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = f55VarArr.length;
            zArr3 = (boolean[]) stfVar.c;
            if (i3 >= length) {
                break;
            }
            xjc xjcVar = xjcVarArr[i3];
            if (xjcVar != null && (f55VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((tgb) xjcVar).a;
                swb.h(zArr3[i4]);
                this.T0--;
                zArr3[i4] = false;
                xjcVarArr[i3] = null;
            }
            i3++;
        }
        boolean z = !this.R0 ? j == 0 : i != 0;
        for (int i5 = 0; i5 < f55VarArr.length; i5++) {
            if (xjcVarArr[i5] == null && (f55Var = f55VarArr[i5]) != null) {
                swb.h(f55Var.length() == 1);
                swb.h(f55Var.f(0) == 0);
                int iB = voeVar.b(f55Var.a());
                swb.h(!zArr3[iB]);
                this.T0++;
                zArr3[iB] = true;
                xjcVarArr[i5] = new tgb(this, iB);
                zArr2[i5] = true;
                if (!z) {
                    vjc vjcVar = this.H0[iB];
                    z = (vjcVar.A(j, true) || vjcVar.o() == 0) ? false : true;
                }
            }
        }
        if (this.T0 == 0) {
            this.X0 = false;
            this.S0 = false;
            jj7 jj7Var = this.z0;
            if (jj7Var.C()) {
                vjc[] vjcVarArr = this.H0;
                int length2 = vjcVarArr.length;
                while (i2 < length2) {
                    vjcVarArr[i2].i();
                    i2++;
                }
                jj7Var.o();
            } else {
                for (vjc vjcVar2 : this.H0) {
                    vjcVar2.z(false);
                }
            }
        } else if (z) {
            j = k(j);
            while (i2 < xjcVarArr.length) {
                if (xjcVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.R0 = true;
        return j;
    }

    @Override // defpackage.hj7
    public final void a() {
        for (vjc vjcVar : this.H0) {
            vjcVar.z(true);
            yn4 yn4Var = vjcVar.h;
            if (yn4Var != null) {
                yn4Var.f(vjcVar.e);
                vjcVar.h = null;
                vjcVar.g = null;
            }
        }
        it4 it4Var = this.A0;
        d75 d75Var = (d75) it4Var.b;
        if (d75Var != null) {
            d75Var.release();
            it4Var.b = null;
        }
        it4Var.c = null;
    }

    @Override // defpackage.jyc
    public final boolean b() {
        boolean z;
        if (this.z0.C()) {
            ga3 ga3Var = this.B0;
            synchronized (ga3Var) {
                z = ga3Var.b;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tjc
    public final void c() {
        this.E0.post(this.C0);
    }

    public final void d() {
        swb.h(this.K0);
        this.M0.getClass();
        this.N0.getClass();
    }

    public final int e() {
        int i = 0;
        for (vjc vjcVar : this.H0) {
            i += vjcVar.q + vjcVar.p;
        }
        return i;
    }

    @Override // defpackage.jyc
    public final long f() {
        if (this.T0 == 0) {
            return Long.MIN_VALUE;
        }
        return r();
    }

    @Override // defpackage.cj7
    public final void g(fj7 fj7Var, long j, long j2, boolean z) {
        rgb rgbVar = (rgb) fj7Var;
        esd esdVar = rgbVar.c;
        xi7 xi7Var = new xi7(rgbVar.a, rgbVar.z0, esdVar.c, esdVar.o, j, j2, esdVar.b);
        this.o.getClass();
        this.X.d(xi7Var, 1, -1, null, 0, null, rgbVar.y0, this.O0);
        if (z) {
            return;
        }
        if (this.U0 == -1) {
            this.U0 = rgbVar.A0;
        }
        for (vjc vjcVar : this.H0) {
            vjcVar.z(false);
        }
        if (this.T0 > 0) {
            p88 p88Var = this.F0;
            p88Var.getClass();
            p88Var.c(this);
        }
    }

    public final long h() {
        long j;
        long jMax = Long.MIN_VALUE;
        for (vjc vjcVar : this.H0) {
            synchronized (vjcVar) {
                j = vjcVar.v;
            }
            jMax = Math.max(jMax, j);
        }
        return jMax;
    }

    @Override // defpackage.r88
    public final void i() throws IOException {
        int iH = this.o.h(this.Q0);
        jj7 jj7Var = this.z0;
        IOException iOException = (IOException) jj7Var.c;
        if (iOException != null) {
            throw iOException;
        }
        ej7 ej7Var = (ej7) jj7Var.b;
        if (ej7Var != null) {
            if (iH == Integer.MIN_VALUE) {
                iH = ej7Var.b;
            }
            IOException iOException2 = ej7Var.o;
            if (iOException2 != null && ej7Var.X > iH) {
                throw iOException2;
            }
        }
        if (this.Z0 && !this.K0) {
            throw ParserException.a(null, "Loading finished before preparation is complete.");
        }
    }

    public final boolean j() {
        return this.W0 != -9223372036854775807L;
    }

    @Override // defpackage.r88
    public final long k(long j) {
        d();
        boolean[] zArr = (boolean[]) this.M0.b;
        if (!this.N0.c()) {
            j = 0;
        }
        this.S0 = false;
        this.V0 = j;
        if (j()) {
            this.W0 = j;
            return j;
        }
        if (this.Q0 != 7) {
            int length = this.H0.length;
            for (int i = 0; i < length; i++) {
                if (this.H0[i].A(j, false) || (!zArr[i] && this.L0)) {
                }
            }
            return j;
        }
        this.X0 = false;
        this.W0 = j;
        this.Z0 = false;
        jj7 jj7Var = this.z0;
        if (jj7Var.C()) {
            for (vjc vjcVar : this.H0) {
                vjcVar.i();
            }
            jj7Var.o();
        } else {
            jj7Var.c = null;
            for (vjc vjcVar2 : this.H0) {
                vjcVar2.z(false);
            }
        }
        return j;
    }

    public final void l() {
        y29 y29Var;
        int i;
        if (this.a1 || this.K0 || !this.J0 || this.N0 == null) {
            return;
        }
        for (vjc vjcVar : this.H0) {
            if (vjcVar.r() == null) {
                return;
            }
        }
        ga3 ga3Var = this.B0;
        synchronized (ga3Var) {
            ga3Var.b = false;
        }
        int length = this.H0.length;
        toe[] toeVarArr = new toe[length];
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            vu5 vu5VarR = this.H0[i2].r();
            vu5VarR.getClass();
            String str = vu5VarR.A0;
            boolean zH = b49.h(str);
            boolean z = zH || b49.j(str);
            zArr[i2] = z;
            this.L0 = z | this.L0;
            oo6 oo6Var = this.G0;
            if (oo6Var != null) {
                if (zH || this.I0[i2].b) {
                    y29 y29Var2 = vu5VarR.y0;
                    if (y29Var2 == null) {
                        y29Var = new y29(oo6Var);
                    } else {
                        int i3 = mze.a;
                        w29[] w29VarArr = y29Var2.a;
                        Object[] objArrCopyOf = Arrays.copyOf(w29VarArr, w29VarArr.length + 1);
                        System.arraycopy(new w29[]{oo6Var}, 0, objArrCopyOf, w29VarArr.length, 1);
                        y29Var = new y29((w29[]) objArrCopyOf);
                    }
                    tu5 tu5VarA = vu5VarR.a();
                    tu5VarA.i = y29Var;
                    vu5VarR = new vu5(tu5VarA);
                }
                if (zH && vu5VarR.Y == -1 && vu5VarR.Z == -1 && (i = oo6Var.a) != -1) {
                    tu5 tu5VarA2 = vu5VarR.a();
                    tu5VarA2.f = i;
                    vu5VarR = new vu5(tu5VarA2);
                }
            }
            int iB = this.c.b(vu5VarR);
            tu5 tu5VarA3 = vu5VarR.a();
            tu5VarA3.D = iB;
            toeVarArr[i2] = new toe(Integer.toString(i2), tu5VarA3.a());
        }
        voe voeVar = new voe(toeVarArr);
        stf stfVar = new stf();
        stfVar.a = voeVar;
        stfVar.b = zArr;
        int i4 = voeVar.a;
        stfVar.c = new boolean[i4];
        stfVar.o = new boolean[i4];
        this.M0 = stfVar;
        this.K0 = true;
        p88 p88Var = this.F0;
        p88Var.getClass();
        p88Var.d(this);
    }

    public final void m(int i) {
        d();
        stf stfVar = this.M0;
        boolean[] zArr = (boolean[]) stfVar.o;
        if (zArr[i]) {
            return;
        }
        vu5 vu5Var = ((voe) stfVar.a).a(i).c[0];
        this.X.b(b49.g(vu5Var.A0), vu5Var, 0, null, this.V0);
        zArr[i] = true;
    }

    public final void n(int i) {
        d();
        boolean[] zArr = (boolean[]) this.M0.b;
        if (this.X0 && zArr[i] && !this.H0[i].t(false)) {
            this.W0 = 0L;
            this.X0 = false;
            this.S0 = true;
            this.V0 = 0L;
            this.Y0 = 0;
            for (vjc vjcVar : this.H0) {
                vjcVar.z(false);
            }
            p88 p88Var = this.F0;
            p88Var.getClass();
            p88Var.c(this);
        }
    }

    @Override // defpackage.r88
    public final long o() {
        if (!this.S0) {
            return -9223372036854775807L;
        }
        if (!this.Z0 && e() <= this.Y0) {
            return -9223372036854775807L;
        }
        this.S0 = false;
        return this.V0;
    }

    @Override // defpackage.r88
    public final voe p() {
        d();
        return (voe) this.M0.a;
    }

    @Override // defpackage.cj7
    public final void q(fj7 fj7Var, long j, long j2) {
        utc utcVar;
        rgb rgbVar = (rgb) fj7Var;
        if (this.O0 == -9223372036854775807L && (utcVar = this.N0) != null) {
            boolean zC = utcVar.c();
            long jH = h();
            long j3 = jH == Long.MIN_VALUE ? 0L : jH + WorkRequest.MIN_BACKOFF_MILLIS;
            this.O0 = j3;
            this.Z.q(j3, zC, this.P0);
        }
        esd esdVar = rgbVar.c;
        xi7 xi7Var = new xi7(rgbVar.a, rgbVar.z0, esdVar.c, esdVar.o, j, j2, esdVar.b);
        this.o.getClass();
        this.X.f(xi7Var, 1, -1, null, 0, null, rgbVar.y0, this.O0);
        if (this.U0 == -1) {
            this.U0 = rgbVar.A0;
        }
        this.Z0 = true;
        p88 p88Var = this.F0;
        p88Var.getClass();
        p88Var.c(this);
    }

    @Override // defpackage.jyc
    public final long r() {
        long jH;
        boolean z;
        long j;
        d();
        boolean[] zArr = (boolean[]) this.M0.b;
        if (this.Z0) {
            return Long.MIN_VALUE;
        }
        if (j()) {
            return this.W0;
        }
        if (this.L0) {
            int length = this.H0.length;
            jH = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i]) {
                    vjc vjcVar = this.H0[i];
                    synchronized (vjcVar) {
                        z = vjcVar.w;
                    }
                    if (z) {
                        continue;
                    } else {
                        vjc vjcVar2 = this.H0[i];
                        synchronized (vjcVar2) {
                            j = vjcVar2.v;
                        }
                        jH = Math.min(jH, j);
                    }
                }
            }
        } else {
            jH = Long.MAX_VALUE;
        }
        if (jH == Long.MAX_VALUE) {
            jH = h();
        }
        return jH == Long.MIN_VALUE ? this.V0 : jH;
    }

    @Override // defpackage.r88
    public final void s(long j, boolean z) {
        d();
        if (j()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.M0.c;
        int length = this.H0.length;
        for (int i = 0; i < length; i++) {
            this.H0[i].h(j, z, zArr[i]);
        }
    }

    public final vjc t(vgb vgbVar) {
        int length = this.H0.length;
        for (int i = 0; i < length; i++) {
            if (vgbVar.equals(this.I0[i])) {
                return this.H0[i];
            }
        }
        mo4 mo4Var = this.c;
        mo4Var.getClass();
        eo4 eo4Var = this.Y;
        eo4Var.getClass();
        vjc vjcVar = new vjc(this.w0, mo4Var, eo4Var);
        vjcVar.f = this;
        int i2 = length + 1;
        vgb[] vgbVarArr = (vgb[]) Arrays.copyOf(this.I0, i2);
        vgbVarArr[length] = vgbVar;
        int i3 = mze.a;
        this.I0 = vgbVarArr;
        vjc[] vjcVarArr = (vjc[]) Arrays.copyOf(this.H0, i2);
        vjcVarArr[length] = vjcVar;
        this.H0 = vjcVarArr;
        return vjcVar;
    }

    @Override // defpackage.jyc
    public final void u(long j) {
    }

    public final void v() {
        rgb rgbVar = new rgb(this, this.a, this.b, this.A0, this, this.B0);
        if (this.K0) {
            swb.h(j());
            long j = this.O0;
            if (j != -9223372036854775807L && this.W0 > j) {
                this.Z0 = true;
                this.W0 = -9223372036854775807L;
                return;
            }
            utc utcVar = this.N0;
            utcVar.getClass();
            long j2 = utcVar.e(this.W0).a.b;
            long j3 = this.W0;
            rgbVar.Z.a = j2;
            rgbVar.y0 = j3;
            rgbVar.x0 = true;
            rgbVar.C0 = false;
            for (vjc vjcVar : this.H0) {
                vjcVar.t = this.W0;
            }
            this.W0 = -9223372036854775807L;
        }
        this.Y0 = e();
        this.X.k(new xi7(rgbVar.a, rgbVar.z0, this.z0.G(rgbVar, this, this.o.h(this.Q0))), 1, -1, null, 0, null, rgbVar.y0, this.O0);
    }

    @Override // defpackage.h75
    public final void w() {
        this.J0 = true;
        this.E0.post(this.C0);
    }

    public final boolean x() {
        return this.S0 || j();
    }

    @Override // defpackage.cj7
    public final sz0 y(fj7 fj7Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        sz0 sz0Var;
        utc utcVar;
        rgb rgbVar = (rgb) fj7Var;
        if (this.U0 == -1) {
            this.U0 = rgbVar.A0;
        }
        esd esdVar = rgbVar.c;
        xi7 xi7Var = new xi7(rgbVar.a, rgbVar.z0, esdVar.c, esdVar.o, j, j2, esdVar.b);
        int i2 = mze.a;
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
            sz0Var = jj7.Y;
        } else {
            int iE = e();
            int i4 = iE > this.Y0 ? 1 : 0;
            if (this.U0 != -1 || ((utcVar = this.N0) != null && utcVar.f() != -9223372036854775807L)) {
                this.Y0 = iE;
            } else if (!this.K0 || x()) {
                this.S0 = this.K0;
                this.V0 = 0L;
                this.Y0 = 0;
                for (vjc vjcVar : this.H0) {
                    vjcVar.z(false);
                }
                rgbVar.Z.a = 0L;
                rgbVar.y0 = 0L;
                rgbVar.x0 = true;
                rgbVar.C0 = false;
            } else {
                this.X0 = true;
                sz0Var = jj7.X;
            }
            sz0Var = new sz0(jMin, i4, 4, false);
        }
        sz0 sz0Var2 = sz0Var;
        this.X.h(xi7Var, 1, -1, null, 0, null, rgbVar.y0, this.O0, iOException, !sz0Var2.a());
        return sz0Var2;
    }
}
