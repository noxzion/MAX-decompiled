package defpackage;

import java.io.InputStream;

/* loaded from: classes.dex */
public final class tz3 extends InputStream {
    public final Object X;
    public final Object Y;
    public final /* synthetic */ int a;
    public final byte[] b;
    public boolean c;
    public boolean o;

    public tz3(oz3 oz3Var, xz3 xz3Var) {
        this.a = 0;
        this.c = false;
        this.o = false;
        this.X = oz3Var;
        this.Y = xz3Var;
        this.b = new byte[1];
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.a) {
            case 0:
                if (!this.o) {
                    ((oz3) this.X).close();
                    this.o = true;
                    break;
                }
                break;
            default:
                if (!this.o) {
                    ((qz3) this.X).close();
                    this.o = true;
                    break;
                }
                break;
        }
    }

    public final void m() {
        switch (this.a) {
            case 0:
                if (!this.c) {
                    ((oz3) this.X).N((xz3) this.Y);
                    this.c = true;
                    break;
                }
                break;
            default:
                if (!this.c) {
                    ((qz3) this.X).G((yz3) this.Y);
                    this.c = true;
                    break;
                }
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.a) {
            case 0:
                byte[] bArr = this.b;
                if (read(bArr, 0, bArr.length) == -1) {
                    return -1;
                }
                return bArr[0] & 255;
            default:
                byte[] bArr2 = this.b;
                if (read(bArr2, 0, bArr2.length) == -1) {
                    return -1;
                }
                return bArr2[0] & 255;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        switch (this.a) {
        }
        return read(bArr, 0, bArr.length);
    }

    public tz3(qz3 qz3Var, yz3 yz3Var) {
        this.a = 1;
        this.c = false;
        this.o = false;
        this.X = qz3Var;
        this.Y = yz3Var;
        this.b = new byte[1];
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        switch (this.a) {
            case 0:
                swb.h(!this.o);
                m();
                int i3 = ((oz3) this.X).read(bArr, i, i2);
                if (i3 == -1) {
                    break;
                }
                break;
            default:
                oyb.k(!this.o);
                m();
                int i4 = ((qz3) this.X).read(bArr, i, i2);
                if (i4 == -1) {
                    break;
                }
                break;
        }
        return -1;
    }
}
