package defpackage;

import java.util.zip.Deflater;

/* loaded from: classes.dex */
public final class gd4 implements fjd {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public final Object c;
    public final Object o;

    public gd4(wr0 wr0Var, Deflater deflater) {
        this.c = new u0c(wr0Var);
        this.o = deflater;
    }

    @Override // defpackage.fjd
    public final void N(wr0 wr0Var, long j) {
        Object obj = this.o;
        switch (this.a) {
            case 0:
                oyb.i(wr0Var.b, 0L, j);
                while (j > 0) {
                    kuc kucVar = wr0Var.a;
                    int iMin = (int) Math.min(j, kucVar.c - kucVar.b);
                    ((Deflater) obj).setInput(kucVar.a, kucVar.b, iMin);
                    a(false);
                    long j2 = iMin;
                    wr0Var.b -= j2;
                    int i = kucVar.b + iMin;
                    kucVar.b = i;
                    if (i == kucVar.c) {
                        wr0Var.a = kucVar.a();
                        bvc.a(kucVar);
                    }
                    j -= j2;
                }
                return;
            default:
                if (!(!this.b)) {
                    throw new IllegalStateException("closed".toString());
                }
                long j3 = wr0Var.b;
                byte[] bArr = nze.a;
                if (j < 0 || 0 > j3 || j3 < j) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                ((zs0) ((b9) obj).Z).N(wr0Var, j);
                return;
        }
    }

    public void a(boolean z) {
        kuc kucVarR0;
        int iDeflate;
        zs0 zs0Var = (zs0) this.c;
        wr0 buffer = zs0Var.getBuffer();
        while (true) {
            kucVarR0 = buffer.r0(1);
            Deflater deflater = (Deflater) this.o;
            byte[] bArr = kucVarR0.a;
            if (z) {
                int i = kucVarR0.c;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                int i2 = kucVarR0.c;
                iDeflate = deflater.deflate(bArr, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                kucVarR0.c += iDeflate;
                buffer.b += iDeflate;
                zs0Var.E();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (kucVarR0.b == kucVarR0.c) {
            buffer.a = kucVarR0.a();
            bvc.a(kucVarR0);
        }
    }

    @Override // defpackage.fjd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.a) {
            case 0:
                Deflater deflater = (Deflater) this.o;
                if (this.b) {
                    return;
                }
                try {
                    deflater.finish();
                    a(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    deflater.end();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((zs0) this.c).close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.b = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                if (this.b) {
                    return;
                }
                this.b = true;
                b9 b9Var = (b9) this.o;
                b9Var.getClass();
                bx5 bx5Var = (bx5) this.c;
                xje xjeVar = bx5Var.e;
                bx5Var.e = xje.d;
                xjeVar.a();
                xjeVar.b();
                b9Var.b = 3;
                return;
        }
    }

    @Override // defpackage.fjd, java.io.Flushable
    public final void flush() {
        switch (this.a) {
            case 0:
                a(true);
                ((zs0) this.c).flush();
                break;
            default:
                if (!this.b) {
                    ((zs0) ((b9) this.o).Z).flush();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.fjd
    public final xje p() {
        switch (this.a) {
            case 0:
                return ((zs0) this.c).p();
            default:
                return (bx5) this.c;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "DeflaterSink(" + ((zs0) this.c) + ')';
            default:
                return super.toString();
        }
    }

    public gd4(b9 b9Var) {
        this.o = b9Var;
        this.c = new bx5(((zs0) b9Var.Z).p());
    }
}
