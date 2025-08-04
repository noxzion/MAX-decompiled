package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class as {
    public final or d;
    public nld a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public as(jg8 jg8Var) {
        this.d = new or(this, jg8Var);
    }

    public final void a(id7 id7Var, int i) {
        this.d.j(id7Var.j(i), 1.0f);
        this.d.j(id7Var.j(i), -1.0f);
    }

    public final void b(nld nldVar, nld nldVar2, nld nldVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.j(nldVar, 1.0f);
            this.d.j(nldVar2, -1.0f);
            this.d.j(nldVar3, -1.0f);
        } else {
            this.d.j(nldVar, -1.0f);
            this.d.j(nldVar2, 1.0f);
            this.d.j(nldVar3, 1.0f);
        }
    }

    public final void c(nld nldVar, nld nldVar2, nld nldVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.j(nldVar, 1.0f);
            this.d.j(nldVar2, -1.0f);
            this.d.j(nldVar3, 1.0f);
        } else {
            this.d.j(nldVar, -1.0f);
            this.d.j(nldVar2, 1.0f);
            this.d.j(nldVar3, -1.0f);
        }
    }

    public nld d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.f() == 0;
    }

    public final nld f(boolean[] zArr, nld nldVar) {
        int i;
        int iF = this.d.f();
        nld nldVar2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iF; i2++) {
            float fH = this.d.h(i2);
            if (fH < 0.0f) {
                nld nldVarG = this.d.g(i2);
                if ((zArr == null || !zArr[nldVarG.b]) && nldVarG != nldVar && (((i = nldVarG.A0) == 3 || i == 4) && fH < f)) {
                    f = fH;
                    nldVar2 = nldVarG;
                }
            }
        }
        return nldVar2;
    }

    public final void g(nld nldVar) {
        nld nldVar2 = this.a;
        if (nldVar2 != null) {
            this.d.j(nldVar2, -1.0f);
            this.a.c = -1;
            this.a = null;
        }
        float fK = this.d.k(nldVar, true) * (-1.0f);
        this.a = nldVar;
        if (fK == 1.0f) {
            return;
        }
        this.b /= fK;
        this.d.d(fK);
    }

    public final void h(id7 id7Var, nld nldVar, boolean z) {
        if (nldVar == null || !nldVar.Y) {
            return;
        }
        float fE = this.d.e(nldVar);
        this.b = (nldVar.X * fE) + this.b;
        this.d.k(nldVar, z);
        if (z) {
            nldVar.b(this);
        }
        if (this.d.f() == 0) {
            this.e = true;
            id7Var.a = true;
        }
    }

    public void i(id7 id7Var, as asVar, boolean z) {
        float fL = this.d.l(asVar, z);
        this.b = (asVar.b * fL) + this.b;
        if (z) {
            asVar.a.b(this);
        }
        if (this.a == null || this.d.f() != 0) {
            return;
        }
        this.e = true;
        id7Var.a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            nld r0 = r10.a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            nld r1 = r10.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = defpackage.hr1.g(r0, r1)
            float r1 = r10.b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L35
            java.lang.StringBuilder r0 = defpackage.hr1.l(r0)
            float r1 = r10.b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r3
            goto L36
        L35:
            r1 = r4
        L36:
            or r5 = r10.d
            int r5 = r5.f()
        L3c:
            if (r4 >= r5) goto L9c
            or r6 = r10.d
            nld r6 = r6.g(r4)
            if (r6 != 0) goto L47
            goto L99
        L47:
            or r7 = r10.d
            float r7 = r7.h(r4)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = defpackage.hr1.g(r0, r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = defpackage.hr1.g(r0, r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = defpackage.hr1.g(r0, r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = defpackage.hr1.g(r0, r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r3
        L99:
            int r4 = r4 + 1
            goto L3c
        L9c:
            if (r1 != 0) goto La4
            java.lang.String r10 = "0.0"
            java.lang.String r0 = defpackage.hr1.g(r0, r10)
        La4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as.toString():java.lang.String");
    }
}
