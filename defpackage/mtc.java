package defpackage;

/* loaded from: classes.dex */
public final class mtc implements rse {
    public final ktc a;
    public final ija b = new ija(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public mtc(ktc ktcVar) {
        this.a = ktcVar;
    }

    @Override // defpackage.rse
    public final void a() {
        this.f = true;
    }

    @Override // defpackage.rse
    public final void b(int i, ija ijaVar) {
        boolean z = (i & 1) != 0;
        int iU = z ? ijaVar.b + ijaVar.u() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            ijaVar.G(iU);
            this.d = 0;
        }
        while (ijaVar.a() > 0) {
            int i2 = this.d;
            ija ijaVar2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iU2 = ijaVar.u();
                    ijaVar.G(ijaVar.b - 1);
                    if (iU2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(ijaVar.a(), 3 - this.d);
                ijaVar.e(this.d, ijaVar2.a, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    ijaVar2.G(0);
                    ijaVar2.F(3);
                    ijaVar2.H(1);
                    int iU3 = ijaVar2.u();
                    int iU4 = ijaVar2.u();
                    this.e = (iU3 & 128) != 0;
                    int i4 = (((iU3 & 15) << 8) | iU4) + 3;
                    this.c = i4;
                    byte[] bArr = ijaVar2.a;
                    if (bArr.length < i4) {
                        ijaVar2.b(Math.min(4098, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(ijaVar.a(), this.c - this.d);
                ijaVar.e(this.d, ijaVar2.a, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        ijaVar2.F(i6);
                    } else {
                        if (oze.n(0, i6, -1, ijaVar2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        ijaVar2.F(this.c - 4);
                    }
                    ijaVar2.G(0);
                    this.a.f(ijaVar2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.rse
    public final void e(cke ckeVar, i75 i75Var, pse pseVar) {
        this.a.e(ckeVar, i75Var, pseVar);
        this.f = true;
    }
}
