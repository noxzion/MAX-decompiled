package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class v3b extends as {
    public nld[] f;
    public nld[] g;
    public int h;
    public mn i;

    @Override // defpackage.as
    public final nld d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            nld[] nldVarArr = this.f;
            nld nldVar = nldVarArr[i2];
            if (!zArr[nldVar.b]) {
                mn mnVar = this.i;
                mnVar.b = nldVar;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((nld) mnVar.b).w0[i3];
                        if (f <= 0.0f) {
                            if (f < 0.0f) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    nld nldVar2 = nldVarArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = nldVar2.w0[i3];
                            float f3 = ((nld) mnVar.b).w0[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 < f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.as
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.as
    public final void i(id7 id7Var, as asVar, boolean z) {
        nld nldVar = asVar.a;
        if (nldVar == null) {
            return;
        }
        or orVar = asVar.d;
        int iF = orVar.f();
        for (int i = 0; i < iF; i++) {
            nld nldVarG = orVar.g(i);
            float fH = orVar.h(i);
            mn mnVar = this.i;
            mnVar.b = nldVarG;
            boolean z2 = nldVarG.a;
            float[] fArr = nldVar.w0;
            if (z2) {
                boolean z3 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((nld) mnVar.b).w0;
                    float f = (fArr[i2] * fH) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        ((nld) mnVar.b).w0[i2] = 0.0f;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    ((v3b) mnVar.c).k((nld) mnVar.b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != 0.0f) {
                        float f3 = f2 * fH;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        ((nld) mnVar.b).w0[i3] = f3;
                    } else {
                        ((nld) mnVar.b).w0[i3] = 0.0f;
                    }
                }
                j(nldVarG);
            }
            this.b = (asVar.b * fH) + this.b;
        }
        k(nldVar);
    }

    public final void j(nld nldVar) {
        int i;
        int i2 = this.h + 1;
        nld[] nldVarArr = this.f;
        if (i2 > nldVarArr.length) {
            nld[] nldVarArr2 = (nld[]) Arrays.copyOf(nldVarArr, nldVarArr.length * 2);
            this.f = nldVarArr2;
            this.g = (nld[]) Arrays.copyOf(nldVarArr2, nldVarArr2.length * 2);
        }
        nld[] nldVarArr3 = this.f;
        int i3 = this.h;
        nldVarArr3[i3] = nldVar;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && nldVarArr3[i3].b > nldVar.b) {
            int i5 = 0;
            while (true) {
                i = this.h;
                if (i5 >= i) {
                    break;
                }
                this.g[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(this.g, 0, i, new gu6(10));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        nldVar.a = true;
        nldVar.a(this);
    }

    public final void k(nld nldVar) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == nldVar) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        nldVar.a = false;
                        return;
                    } else {
                        nld[] nldVarArr = this.f;
                        int i3 = i + 1;
                        nldVarArr[i] = nldVarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.as
    public final String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            nld nldVar = this.f[i];
            mn mnVar = this.i;
            mnVar.b = nldVar;
            str = str + mnVar + " ";
        }
        return str;
    }
}
