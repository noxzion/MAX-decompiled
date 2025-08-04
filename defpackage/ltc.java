package defpackage;

/* loaded from: classes.dex */
public final class ltc implements qse {
    public final jtc a;
    public final yze b = new yze(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public ltc(jtc jtcVar) {
        this.a = jtcVar;
    }

    @Override // defpackage.qse
    public final void a() {
        this.f = true;
    }

    @Override // defpackage.qse
    public final void b(bke bkeVar, h75 h75Var, pse pseVar) {
        this.a.b(bkeVar, h75Var, pseVar);
        this.f = true;
    }

    @Override // defpackage.qse
    public final void c(int i, yze yzeVar) {
        boolean z = (i & 1) != 0;
        int iV = z ? yzeVar.b + yzeVar.v() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            yzeVar.H(iV);
            this.d = 0;
        }
        while (yzeVar.c() > 0) {
            int i2 = this.d;
            yze yzeVar2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iV2 = yzeVar.v();
                    yzeVar.H(yzeVar.b - 1);
                    if (iV2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(yzeVar.c(), 3 - this.d);
                yzeVar.g(this.d, yzeVar2.a, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    yzeVar2.H(0);
                    yzeVar2.G(3);
                    yzeVar2.I(1);
                    int iV3 = yzeVar2.v();
                    int iV4 = yzeVar2.v();
                    this.e = (iV3 & 128) != 0;
                    int i4 = (((iV3 & 15) << 8) | iV4) + 3;
                    this.c = i4;
                    byte[] bArr = yzeVar2.a;
                    if (bArr.length < i4) {
                        yzeVar2.d(Math.min(4098, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(yzeVar.c(), this.c - this.d);
                yzeVar.g(this.d, yzeVar2.a, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (this.e) {
                        byte[] bArr2 = yzeVar2.a;
                        int i7 = mze.a;
                        int i8 = -1;
                        for (int i9 = 0; i9 < i6; i9++) {
                            i8 = mze.m[((i8 >>> 24) ^ (bArr2[i9] & 255)) & 255] ^ (i8 << 8);
                        }
                        if (i8 != 0) {
                            this.f = true;
                            return;
                        }
                        yzeVar2.G(this.c - 4);
                    } else {
                        yzeVar2.G(i6);
                    }
                    yzeVar2.H(0);
                    this.a.g(yzeVar2);
                    this.d = 0;
                }
            }
        }
    }
}
