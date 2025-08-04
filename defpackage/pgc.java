package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class pgc {
    public int a = 2;
    public boolean b = false;
    public float[] c = null;
    public int d = 0;
    public float e = 0.0f;
    public int f = 0;
    public float g = 0.0f;
    public boolean h = false;

    public static pgc a(float f, float f2, float f3, float f4) {
        pgc pgcVar = new pgc();
        pgcVar.c(f, f2, f3, f4);
        return pgcVar;
    }

    public static pgc b(float[] fArr) {
        pgc pgcVar = new pgc();
        fArr.getClass();
        ez3.k("radii should have exactly 8 values", fArr.length == 8);
        if (pgcVar.c == null) {
            pgcVar.c = new float[8];
        }
        System.arraycopy(fArr, 0, pgcVar.c, 0, 8);
        return pgcVar;
    }

    public final void c(float f, float f2, float f3, float f4) {
        if (this.c == null) {
            this.c = new float[8];
        }
        float[] fArr = this.c;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pgc.class != obj.getClass()) {
            return false;
        }
        pgc pgcVar = (pgc) obj;
        if (this.b == pgcVar.b && this.d == pgcVar.d && Float.compare(pgcVar.e, this.e) == 0 && this.f == pgcVar.f && Float.compare(pgcVar.g, this.g) == 0 && this.a == pgcVar.a && this.h == pgcVar.h) {
            return Arrays.equals(this.c, pgcVar.c);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int iT = (((i != 0 ? hr1.t(i) : 0) * 31) + (this.b ? 1 : 0)) * 31;
        float[] fArr = this.c;
        int iHashCode = (((iT + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.d) * 31;
        float f = this.e;
        int iFloatToIntBits = (((iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f) * 31;
        float f2 = this.g;
        return ((iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 961) + (this.h ? 1 : 0);
    }
}
