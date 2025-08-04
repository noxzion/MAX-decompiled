package defpackage;

/* loaded from: classes.dex */
public final class fse {
    public final byte[] a;
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public fse(int i) {
        switch (i) {
            case 1:
                this.a = new byte[10];
                break;
            default:
                this.a = new byte[10];
                break;
        }
    }

    public void a(ape apeVar, yoe yoeVar) {
        if (this.c > 0) {
            apeVar.b(this.d, this.e, this.f, this.g, yoeVar);
            this.c = 0;
        }
    }

    public void b(bpe bpeVar, zoe zoeVar) {
        if (this.c > 0) {
            bpeVar.a(this.d, this.e, this.f, this.g, zoeVar);
            this.c = 0;
        }
    }

    public void c(ape apeVar, long j, int i, int i2, int i3, yoe yoeVar) {
        if (!(this.g <= i2 + i3)) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        }
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(apeVar, yoeVar);
            }
        }
    }

    public void d(bpe bpeVar, long j, int i, int i2, int i3, zoe zoeVar) {
        oyb.j("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                b(bpeVar, zoeVar);
            }
        }
    }

    public void e(f75 f75Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        int i = 0;
        f75Var.m(0, bArr, 10);
        f75Var.y();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[(b & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }

    public void f(g75 g75Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        int i = 0;
        g75Var.m(0, bArr, 10);
        g75Var.y();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[(b & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }
}
