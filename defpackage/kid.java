package defpackage;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class kid implements s88, dj7 {
    public boolean A0;
    public byte[] B0;
    public int C0;
    public final jn X;
    public final woe Y;
    public final yz3 a;
    public final nz3 b;
    public final cqe c;
    public final mk9 o;
    public final long w0;
    public final xu5 y0;
    public final boolean z0;
    public final ArrayList Z = new ArrayList();
    public final ul7 x0 = new ul7("SingleSampleMediaPeriod", 1);

    public kid(yz3 yz3Var, nz3 nz3Var, cqe cqeVar, xu5 xu5Var, long j, mk9 mk9Var, jn jnVar, boolean z) {
        this.a = yz3Var;
        this.b = nz3Var;
        this.c = cqeVar;
        this.y0 = xu5Var;
        this.w0 = j;
        this.o = mk9Var;
        this.X = jnVar;
        this.z0 = z;
        this.Y = new woe(new uoe("", xu5Var));
    }

    @Override // defpackage.dj7
    public final void E(gj7 gj7Var, long j, long j2) {
        jid jidVar = (jid) gj7Var;
        this.C0 = (int) jidVar.c.b;
        byte[] bArr = jidVar.o;
        bArr.getClass();
        this.B0 = bArr;
        this.A0 = true;
        Uri uri = jidVar.c.c;
        yi7 yi7Var = new yi7(j2);
        this.o.getClass();
        this.X.z(yi7Var, 1, -1, this.y0, 0, null, 0L, this.w0);
    }

    @Override // defpackage.dj7
    public final sz0 U(gj7 gj7Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        sz0 sz0Var;
        Uri uri = ((jid) gj7Var).c.c;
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
        boolean z = jMin == -9223372036854775807L || i >= 3;
        if (this.z0 && z) {
            ez3.k0("Loading failed, treating as end-of-stream.", iOException);
            this.A0 = true;
            sz0Var = ul7.X;
        } else {
            sz0Var = jMin != -9223372036854775807L ? new sz0(jMin, 0, 5, false) : ul7.Y;
        }
        sz0 sz0Var2 = sz0Var;
        this.X.B(yi7Var, 1, -1, this.y0, 0, null, 0L, this.w0, iOException, !sz0Var2.a());
        return sz0Var2;
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.x0.A();
    }

    @Override // defpackage.kyc
    public final long f() {
        return (this.A0 || this.x0.A()) ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.s88
    public final long g(g55[] g55VarArr, boolean[] zArr, yjc[] yjcVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < g55VarArr.length; i++) {
            yjc yjcVar = yjcVarArr[i];
            ArrayList arrayList = this.Z;
            if (yjcVar != null && (g55VarArr[i] == null || !zArr[i])) {
                arrayList.remove(yjcVar);
                yjcVarArr[i] = null;
            }
            if (yjcVarArr[i] == null && g55VarArr[i] != null) {
                iid iidVar = new iid(this);
                arrayList.add(iidVar);
                yjcVarArr[i] = iidVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // defpackage.s88
    public final long h(long j, xtc xtcVar) {
        return j;
    }

    @Override // defpackage.s88
    public final void i() {
    }

    @Override // defpackage.s88
    public final long k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Z;
            if (i >= arrayList.size()) {
                return j;
            }
            iid iidVar = (iid) arrayList.get(i);
            if (iidVar.a == 2) {
                iidVar.a = 1;
            }
            i++;
        }
    }

    @Override // defpackage.s88
    public final void l(q88 q88Var, long j) {
        q88Var.c(this);
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        if (this.A0) {
            return false;
        }
        ul7 ul7Var = this.x0;
        if (ul7Var.A() || ul7Var.w()) {
            return false;
        }
        qz3 qz3VarA = this.b.a();
        cqe cqeVar = this.c;
        if (cqeVar != null) {
            qz3VarA.H(cqeVar);
        }
        jid jidVar = new jid(qz3VarA, this.a);
        this.o.getClass();
        this.X.F(new yi7(jidVar.a, this.a, ul7Var.F(jidVar, this, 3)), 1, -1, this.y0, 0, null, 0L, this.w0);
        return true;
    }

    @Override // defpackage.s88
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // defpackage.s88
    public final woe p() {
        return this.Y;
    }

    @Override // defpackage.kyc
    public final long r() {
        return this.A0 ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
    }

    @Override // defpackage.kyc
    public final void u(long j) {
    }

    @Override // defpackage.dj7
    public final void x(gj7 gj7Var, long j, long j2, boolean z) {
        Uri uri = ((jid) gj7Var).c.c;
        yi7 yi7Var = new yi7(j2);
        this.o.getClass();
        this.X.x(yi7Var, 1, -1, null, 0, null, 0L, this.w0);
    }
}
