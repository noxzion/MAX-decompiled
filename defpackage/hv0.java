package defpackage;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.cache.Cache$CacheException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class hv0 implements oz3 {
    public oz3 A0;
    public long B0;
    public long C0;
    public long D0;
    public ogd E0;
    public boolean F0;
    public boolean G0;
    public long H0;
    public final pv0 X;
    public final boolean Y;
    public final boolean Z;
    public final bv0 a;
    public final oz3 b;
    public final pee c;
    public final oz3 o;
    public final boolean w0;
    public Uri x0;
    public xz3 y0;
    public xz3 z0;

    public hv0(bv0 bv0Var, oz3 oz3Var, oz3 oz3Var2, ev0 ev0Var, int i) {
        pv0 pv0Var = pv0.b;
        this.a = bv0Var;
        this.b = oz3Var2;
        this.X = pv0Var;
        this.Y = (i & 1) != 0;
        this.Z = (i & 2) != 0;
        this.w0 = (i & 4) != 0;
        if (oz3Var != null) {
            this.o = oz3Var;
            this.c = ev0Var != null ? new pee(oz3Var, ev0Var) : null;
        } else {
            this.o = up4.a;
            this.c = null;
        }
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) {
        bv0 bv0Var = this.a;
        try {
            this.X.getClass();
            String string = xz3Var.h;
            if (string == null) {
                string = xz3Var.a.toString();
            }
            long j = xz3Var.f;
            wz3 wz3VarA = xz3Var.a();
            wz3VarA.i = string;
            xz3 xz3VarA = wz3VarA.a();
            this.y0 = xz3VarA;
            Uri uri = xz3VarA.a;
            byte[] bArr = (byte[]) ((lgd) bv0Var).g(string).b.get("exo_redir");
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
            long j2 = xz3Var.g;
            boolean z2 = (z && this.F0) || (this.w0 && j2 == -1);
            this.G0 = z2;
            if (z2) {
                this.D0 = -1L;
            } else {
                long jA = yp3.a(((lgd) bv0Var).g(string));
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
                c(xz3VarA, false);
            }
            return j2 != -1 ? j2 : this.D0;
        } catch (Throwable th) {
            if (this.A0 == this.b || (th instanceof Cache$CacheException)) {
                this.F0 = true;
            }
            throw th;
        }
    }

    @Override // defpackage.oz3
    public final void O(bqe bqeVar) {
        bqeVar.getClass();
        this.b.O(bqeVar);
        this.o.O(bqeVar);
    }

    @Override // defpackage.oz3
    public final Map a() {
        return (this.A0 == this.b) ^ true ? this.o.a() : Collections.emptyMap();
    }

    public final void b() {
        bv0 bv0Var = this.a;
        oz3 oz3Var = this.A0;
        if (oz3Var == null) {
            return;
        }
        try {
            oz3Var.close();
        } finally {
            this.z0 = null;
            this.A0 = null;
            ogd ogdVar = this.E0;
            if (ogdVar != null) {
                ((lgd) bv0Var).i(ogdVar);
                this.E0 = null;
            }
        }
    }

    public final void c(xz3 xz3Var, boolean z) throws InterruptedIOException {
        ogd ogdVarL;
        xz3 xz3VarA;
        oz3 oz3Var;
        String str = xz3Var.h;
        int i = mze.a;
        if (this.G0) {
            ogdVarL = null;
        } else if (this.Y) {
            try {
                bv0 bv0Var = this.a;
                long j = this.C0;
                long j2 = this.D0;
                lgd lgdVar = (lgd) bv0Var;
                synchronized (lgdVar) {
                    lgdVar.d();
                    while (true) {
                        ogdVarL = lgdVar.l(j, str, j2);
                        if (ogdVarL != null) {
                            break;
                        } else {
                            lgdVar.wait();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            ogdVarL = ((lgd) this.a).l(this.C0, str, this.D0);
        }
        if (ogdVarL == null) {
            oz3Var = this.o;
            wz3 wz3VarA = xz3Var.a();
            wz3VarA.g = this.C0;
            wz3VarA.h = this.D0;
            xz3VarA = wz3VarA.a();
        } else if (ogdVarL.o) {
            Uri uriFromFile = Uri.fromFile(ogdVarL.X);
            long j3 = ogdVarL.b;
            long j4 = this.C0 - j3;
            long jMin = ogdVarL.c - j4;
            long j5 = this.D0;
            if (j5 != -1) {
                jMin = Math.min(jMin, j5);
            }
            wz3 wz3VarA2 = xz3Var.a();
            wz3VarA2.b = uriFromFile;
            wz3VarA2.c = j3;
            wz3VarA2.g = j4;
            wz3VarA2.h = jMin;
            xz3VarA = wz3VarA2.a();
            oz3Var = this.b;
        } else {
            long jMin2 = ogdVarL.c;
            if (jMin2 == -1) {
                jMin2 = this.D0;
            } else {
                long j6 = this.D0;
                if (j6 != -1) {
                    jMin2 = Math.min(jMin2, j6);
                }
            }
            wz3 wz3VarA3 = xz3Var.a();
            wz3VarA3.g = this.C0;
            wz3VarA3.h = jMin2;
            xz3VarA = wz3VarA3.a();
            oz3Var = this.c;
            if (oz3Var == null) {
                oz3Var = this.o;
                ((lgd) this.a).i(ogdVarL);
                ogdVarL = null;
            }
        }
        this.H0 = (this.G0 || oz3Var != this.o) ? Long.MAX_VALUE : this.C0 + 102400;
        if (z) {
            swb.h(this.A0 == this.o);
            if (oz3Var == this.o) {
                return;
            }
            try {
                b();
            } finally {
            }
        }
        if (ogdVarL != null && (!ogdVarL.o)) {
            this.E0 = ogdVarL;
        }
        this.A0 = oz3Var;
        this.z0 = xz3VarA;
        this.B0 = 0L;
        long jN = oz3Var.N(xz3VarA);
        qe4 qe4Var = new qe4(13);
        if (xz3VarA.g == -1 && jN != -1) {
            this.D0 = jN;
            qe4Var.s(Long.valueOf(this.C0 + jN), "exo_len");
        }
        if (!(this.A0 == this.b)) {
            Uri uri = oz3Var.getUri();
            this.x0 = uri;
            Uri uri2 = xz3Var.a.equals(uri) ^ true ? this.x0 : null;
            if (uri2 == null) {
                ((ArrayList) qe4Var.c).add("exo_redir");
                ((HashMap) qe4Var.b).remove("exo_redir");
            } else {
                qe4Var.s(uri2.toString(), "exo_redir");
            }
        }
        if (this.A0 == this.c) {
            ((lgd) this.a).c(str, qe4Var);
        }
    }

    @Override // defpackage.oz3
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

    @Override // defpackage.oz3
    public final Uri getUri() {
        return this.x0;
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        oz3 oz3Var = this.b;
        if (i2 == 0) {
            return 0;
        }
        if (this.D0 == 0) {
            return -1;
        }
        xz3 xz3Var = this.y0;
        xz3Var.getClass();
        xz3 xz3Var2 = this.z0;
        xz3Var2.getClass();
        try {
            if (this.C0 >= this.H0) {
                c(xz3Var, true);
            }
            oz3 oz3Var2 = this.A0;
            oz3Var2.getClass();
            int i4 = oz3Var2.read(bArr, i, i2);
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
            oz3 oz3Var3 = this.A0;
            if (!(oz3Var3 == oz3Var)) {
                i3 = i4;
                long j3 = xz3Var2.g;
                if (j3 == -1 || this.B0 < j3) {
                    String str = xz3Var.h;
                    int i5 = mze.a;
                    this.D0 = 0L;
                    if (!(oz3Var3 == this.c)) {
                        return i3;
                    }
                    qe4 qe4Var = new qe4(13);
                    qe4Var.s(Long.valueOf(this.C0), "exo_len");
                    ((lgd) this.a).c(str, qe4Var);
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
            c(xz3Var, false);
            return read(bArr, i, i2);
        } catch (Throwable th) {
            if (this.A0 == oz3Var || (th instanceof Cache$CacheException)) {
                this.F0 = true;
            }
            throw th;
        }
    }
}
