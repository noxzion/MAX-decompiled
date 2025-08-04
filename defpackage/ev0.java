package defpackage;

import com.google.android.exoplayer2.upstream.cache.Cache$CacheException;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class ev0 {
    public final /* synthetic */ int a = 1;
    public final long b;
    public final int c;
    public long d;
    public File e;
    public OutputStream f;
    public long g;
    public long h;
    public final Object i;
    public Object j;
    public BufferedOutputStream k;

    public ev0(bv0 bv0Var) {
        bv0Var.getClass();
        this.i = bv0Var;
        this.b = 5242880L;
        this.c = 20480;
    }

    public final void a() throws IOException {
        switch (this.a) {
            case 0:
                OutputStream outputStream = this.f;
                if (outputStream == null) {
                    return;
                }
                try {
                    outputStream.flush();
                    mze.h(this.f);
                    this.f = null;
                    File file = this.e;
                    this.e = null;
                    long j = this.g;
                    lgd lgdVar = (lgd) ((bv0) this.i);
                    synchronized (lgdVar) {
                        if (file.exists()) {
                            if (j == 0) {
                                file.delete();
                                return;
                            }
                            ogd ogdVarB = ogd.b(file, j, lgdVar.c);
                            ogdVarB.getClass();
                            cw0 cw0VarD = lgdVar.c.d(ogdVarB.a);
                            cw0VarD.getClass();
                            swb.h(cw0VarD.b(ogdVarB.b, ogdVarB.c));
                            long jA = yp3.a(cw0VarD.e);
                            if (jA != -1) {
                                swb.h(ogdVarB.b + ogdVarB.c <= jA);
                            }
                            lgdVar.getClass();
                            lgdVar.b(ogdVarB);
                            try {
                                lgdVar.c.j();
                                lgdVar.notifyAll();
                                return;
                            } catch (IOException e) {
                                throw new Cache$CacheException(e);
                            }
                        }
                        return;
                    }
                } catch (Throwable th) {
                    mze.h(this.f);
                    this.f = null;
                    File file2 = this.e;
                    this.e = null;
                    file2.delete();
                    throw th;
                }
            default:
                OutputStream outputStream2 = this.f;
                if (outputStream2 == null) {
                    return;
                }
                try {
                    outputStream2.flush();
                    oze.h(this.f);
                    this.f = null;
                    File file3 = this.e;
                    this.e = null;
                    long j2 = this.g;
                    mgd mgdVar = (mgd) ((av0) this.i);
                    synchronized (mgdVar) {
                        if (file3.exists()) {
                            if (j2 == 0) {
                                file3.delete();
                                return;
                            }
                            pgd pgdVarB = pgd.b(file3, j2, -9223372036854775807L, mgdVar.c);
                            pgdVarB.getClass();
                            dw0 dw0VarF = mgdVar.c.f(pgdVarB.a);
                            dw0VarF.getClass();
                            oyb.k(dw0VarF.c(pgdVarB.b, pgdVarB.c));
                            long jA2 = zp3.a(dw0VarF.e);
                            if (jA2 != -1) {
                                oyb.k(pgdVarB.b + pgdVarB.c <= jA2);
                            }
                            if (mgdVar.d == null) {
                                mgdVar.b(pgdVarB);
                                mgdVar.c.o();
                                mgdVar.notifyAll();
                                return;
                            }
                            try {
                                mgdVar.d.D(pgdVarB.c, file3.getName(), pgdVarB.Y);
                                mgdVar.b(pgdVarB);
                                try {
                                    mgdVar.c.o();
                                    mgdVar.notifyAll();
                                    return;
                                } catch (IOException e2) {
                                    throw new androidx.media3.datasource.cache.Cache$CacheException(e2);
                                }
                            } catch (IOException e3) {
                                throw new androidx.media3.datasource.cache.Cache$CacheException(e3);
                            }
                        }
                        return;
                    }
                } catch (Throwable th2) {
                    oze.h(this.f);
                    this.f = null;
                    File file4 = this.e;
                    this.e = null;
                    file4.delete();
                    throw th2;
                }
        }
    }

    public void b(xz3 xz3Var) {
        File fileC;
        long j = xz3Var.g;
        long jMin = j == -1 ? -1L : Math.min(j - this.h, this.d);
        bv0 bv0Var = (bv0) this.i;
        String str = xz3Var.h;
        int i = mze.a;
        long j2 = xz3Var.f + this.h;
        lgd lgdVar = (lgd) bv0Var;
        synchronized (lgdVar) {
            try {
                lgdVar.d();
                cw0 cw0VarD = lgdVar.c.d(str);
                cw0VarD.getClass();
                swb.h(cw0VarD.b(j2, jMin));
                if (!lgdVar.a.exists()) {
                    lgd.e(lgdVar.a);
                    lgdVar.k();
                }
                ba7 ba7Var = lgdVar.b;
                if (jMin != -1) {
                    ba7Var.a(lgdVar, jMin);
                } else {
                    ba7Var.getClass();
                }
                File file = new File(lgdVar.a, Integer.toString(lgdVar.e.nextInt(10)));
                if (!file.exists()) {
                    lgd.e(file);
                }
                fileC = ogd.c(file, cw0VarD.a, j2, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.e);
        if (this.c > 0) {
            vcc vccVar = (vcc) this.k;
            if (vccVar == null) {
                this.k = new vcc(fileOutputStream, this.c, 0);
            } else {
                vccVar.a(fileOutputStream);
            }
            this.f = (vcc) this.k;
        } else {
            this.f = fileOutputStream;
        }
        this.g = 0L;
    }

    public void c(yz3 yz3Var) {
        File fileC;
        long j = yz3Var.g;
        long jMin = j != -1 ? Math.min(j - this.h, this.d) : -1L;
        av0 av0Var = (av0) this.i;
        String str = yz3Var.h;
        int i = oze.a;
        long j2 = yz3Var.f + this.h;
        mgd mgdVar = (mgd) av0Var;
        synchronized (mgdVar) {
            try {
                mgdVar.d();
                dw0 dw0VarF = mgdVar.c.f(str);
                dw0VarF.getClass();
                oyb.k(dw0VarF.c(j2, jMin));
                if (!mgdVar.a.exists()) {
                    mgd.e(mgdVar.a);
                    mgdVar.n();
                }
                mgdVar.b.c(mgdVar, str, j2, jMin);
                File file = new File(mgdVar.a, Integer.toString(mgdVar.f.nextInt(10)));
                if (!file.exists()) {
                    mgd.e(file);
                }
                fileC = pgd.c(file, dw0VarF.a, j2, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.e);
        if (this.c > 0) {
            vcc vccVar = (vcc) this.k;
            if (vccVar == null) {
                this.k = new vcc(fileOutputStream, this.c, 1);
            } else {
                vccVar.a(fileOutputStream);
            }
            this.f = (vcc) this.k;
        } else {
            this.f = fileOutputStream;
        }
        this.g = 0L;
    }

    public ev0(av0 av0Var) {
        av0Var.getClass();
        this.i = av0Var;
        this.b = 5242880L;
        this.c = 20480;
    }
}
