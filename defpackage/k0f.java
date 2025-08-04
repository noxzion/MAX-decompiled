package defpackage;

/* loaded from: classes.dex */
public abstract class k0f extends j0f {
    public ela[] a;
    public String b;
    public int c;
    public final int d;

    public k0f() {
        this.a = null;
        this.c = 0;
    }

    public ela[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ela[] elaVarArr) {
        if (!h2g.b(this.a, elaVarArr)) {
            this.a = h2g.g(elaVarArr);
            return;
        }
        ela[] elaVarArr2 = this.a;
        for (int i = 0; i < elaVarArr.length; i++) {
            elaVarArr2[i].a = elaVarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = elaVarArr[i].b;
                if (i2 < fArr.length) {
                    elaVarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public k0f(k0f k0fVar) {
        this.a = null;
        this.c = 0;
        this.b = k0fVar.b;
        this.d = k0fVar.d;
        this.a = h2g.g(k0fVar.a);
    }
}
