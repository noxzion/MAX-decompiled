package defpackage;

/* loaded from: classes.dex */
public final class b89 implements ys4 {
    public final ija a;
    public final c89 b;
    public final String c;
    public final int d;
    public bpe e;
    public String f;
    public int g = 0;
    public int h;
    public boolean i;
    public boolean j;
    public long k;
    public int l;
    public long m;

    public b89(String str, int i) {
        ija ijaVar = new ija(4);
        this.a = ijaVar;
        ijaVar.a[0] = -1;
        this.b = new c89(1);
        this.m = -9223372036854775807L;
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.ys4
    public final void a() {
        this.g = 0;
        this.h = 0;
        this.j = false;
        this.m = -9223372036854775807L;
    }

    @Override // defpackage.ys4
    public final void f(ija ijaVar) {
        oyb.l(this.e);
        while (ijaVar.a() > 0) {
            int i = this.g;
            ija ijaVar2 = this.a;
            if (i == 0) {
                byte[] bArr = ijaVar.a;
                int i2 = ijaVar.b;
                int i3 = ijaVar.c;
                while (true) {
                    if (i2 >= i3) {
                        ijaVar.G(i3);
                        break;
                    }
                    byte b = bArr[i2];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.j && (b & 224) == 224;
                    this.j = z;
                    if (z2) {
                        ijaVar.G(i2 + 1);
                        this.j = false;
                        ijaVar2.a[1] = bArr[i2];
                        this.h = 2;
                        this.g = 1;
                        break;
                    }
                    i2++;
                }
            } else if (i == 1) {
                int iMin = Math.min(ijaVar.a(), 4 - this.h);
                ijaVar.e(this.h, ijaVar2.a, iMin);
                int i4 = this.h + iMin;
                this.h = i4;
                if (i4 >= 4) {
                    ijaVar2.G(0);
                    int iG = ijaVar2.g();
                    c89 c89Var = this.b;
                    if (c89Var.a(iG)) {
                        this.l = c89Var.d;
                        if (!this.i) {
                            this.k = (c89Var.h * 1000000) / c89Var.e;
                            uu5 uu5Var = new uu5();
                            uu5Var.a = this.f;
                            uu5Var.m = c49.l(c89Var.c);
                            uu5Var.n = 4096;
                            uu5Var.A = c89Var.f;
                            uu5Var.B = c89Var.e;
                            uu5Var.d = this.c;
                            uu5Var.f = this.d;
                            this.e.e(new xu5(uu5Var));
                            this.i = true;
                        }
                        ijaVar2.G(0);
                        this.e.b(ijaVar2, 4, 0);
                        this.g = 2;
                    } else {
                        this.h = 0;
                        this.g = 1;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(ijaVar.a(), this.l - this.h);
                this.e.b(ijaVar, iMin2, 0);
                int i5 = this.h + iMin2;
                this.h = i5;
                if (i5 >= this.l) {
                    oyb.k(this.m != -9223372036854775807L);
                    this.e.a(this.m, 1, this.l, 0, null);
                    this.m += this.k;
                    this.h = 0;
                    this.g = 0;
                }
            }
        }
    }

    @Override // defpackage.ys4
    public final void h(int i, long j) {
        this.m = j;
    }

    @Override // defpackage.ys4
    public final void j(boolean z) {
    }

    @Override // defpackage.ys4
    public final void k(i75 i75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.f = pseVar.f;
        pseVar.b();
        this.e = i75Var.mo130B(pseVar.e, 1);
    }
}
