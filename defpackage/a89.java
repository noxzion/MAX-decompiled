package defpackage;

/* loaded from: classes.dex */
public final class a89 implements xs4 {
    public final yze a;
    public final c89 b;
    public final String c;
    public ape d;
    public String e;
    public int f = 0;
    public int g;
    public boolean h;
    public boolean i;
    public long j;
    public int k;
    public long l;

    public a89(String str) {
        yze yzeVar = new yze(4);
        this.a = yzeVar;
        yzeVar.a[0] = -1;
        this.b = new c89(0);
        this.l = -9223372036854775807L;
        this.c = str;
    }

    @Override // defpackage.xs4
    public final void a() {
        this.f = 0;
        this.g = 0;
        this.i = false;
        this.l = -9223372036854775807L;
    }

    @Override // defpackage.xs4
    public final void g(yze yzeVar) {
        swb.i(this.d);
        while (yzeVar.c() > 0) {
            int i = this.f;
            yze yzeVar2 = this.a;
            if (i == 0) {
                byte[] bArr = yzeVar.a;
                int i2 = yzeVar.b;
                int i3 = yzeVar.c;
                while (true) {
                    if (i2 >= i3) {
                        yzeVar.H(i3);
                        break;
                    }
                    byte b = bArr[i2];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.i && (b & 224) == 224;
                    this.i = z;
                    if (z2) {
                        yzeVar.H(i2 + 1);
                        this.i = false;
                        yzeVar2.a[1] = bArr[i2];
                        this.g = 2;
                        this.f = 1;
                        break;
                    }
                    i2++;
                }
            } else if (i == 1) {
                int iMin = Math.min(yzeVar.c(), 4 - this.g);
                yzeVar.g(this.g, yzeVar2.a, iMin);
                int i4 = this.g + iMin;
                this.g = i4;
                if (i4 >= 4) {
                    yzeVar2.H(0);
                    int iH = yzeVar2.h();
                    c89 c89Var = this.b;
                    if (c89Var.a(iH)) {
                        this.k = c89Var.d;
                        if (!this.h) {
                            int i5 = c89Var.e;
                            this.j = (c89Var.h * 1000000) / i5;
                            tu5 tu5Var = new tu5();
                            tu5Var.a = this.e;
                            tu5Var.k = c89Var.c;
                            tu5Var.l = 4096;
                            tu5Var.x = c89Var.f;
                            tu5Var.y = i5;
                            tu5Var.c = this.c;
                            this.d.d(new vu5(tu5Var));
                            this.h = true;
                        }
                        yzeVar2.H(0);
                        this.d.c(4, yzeVar2);
                        this.f = 2;
                    } else {
                        this.g = 0;
                        this.f = 1;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(yzeVar.c(), this.k - this.g);
                this.d.c(iMin2, yzeVar);
                int i6 = this.g + iMin2;
                this.g = i6;
                int i7 = this.k;
                if (i6 >= i7) {
                    long j = this.l;
                    if (j != -9223372036854775807L) {
                        this.d.b(j, 1, i7, 0, null);
                        this.l += this.j;
                    }
                    this.g = 0;
                    this.f = 0;
                }
            }
        }
    }

    @Override // defpackage.xs4
    public final void h(int i, long j) {
        if (j != -9223372036854775807L) {
            this.l = j;
        }
    }

    @Override // defpackage.xs4
    public final void i() {
    }

    @Override // defpackage.xs4
    public final void l(h75 h75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.e = pseVar.f;
        pseVar.b();
        this.d = h75Var.B(pseVar.e, 1);
    }
}
