package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class z58 {
    public static final z58 f = new x58().a();
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        int i2 = oze.a;
        g = Integer.toString(0, 36);
        h = Integer.toString(1, 36);
        i = Integer.toString(2, 36);
        j = Integer.toString(3, 36);
        k = Integer.toString(4, 36);
    }

    public z58(x58 x58Var) {
        long j2 = x58Var.a;
        long j3 = x58Var.b;
        long j4 = x58Var.c;
        float f2 = x58Var.d;
        float f3 = x58Var.e;
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }

    public static z58 b(Bundle bundle) {
        x58 x58Var = new x58();
        z58 z58Var = f;
        x58Var.a = bundle.getLong(g, z58Var.a);
        x58Var.b = bundle.getLong(h, z58Var.b);
        x58Var.c = bundle.getLong(i, z58Var.c);
        x58Var.d = bundle.getFloat(j, z58Var.d);
        x58Var.e = bundle.getFloat(k, z58Var.e);
        return new z58(x58Var);
    }

    public final x58 a() {
        x58 x58Var = new x58();
        x58Var.a = this.a;
        x58Var.b = this.b;
        x58Var.c = this.c;
        x58Var.d = this.d;
        x58Var.e = this.e;
        return x58Var;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        z58 z58Var = f;
        long j2 = z58Var.a;
        long j3 = this.a;
        if (j3 != j2) {
            bundle.putLong(g, j3);
        }
        long j4 = z58Var.b;
        long j5 = this.b;
        if (j5 != j4) {
            bundle.putLong(h, j5);
        }
        long j6 = z58Var.c;
        long j7 = this.c;
        if (j7 != j6) {
            bundle.putLong(i, j7);
        }
        float f2 = z58Var.d;
        float f3 = this.d;
        if (f3 != f2) {
            bundle.putFloat(j, f3);
        }
        float f4 = z58Var.e;
        float f5 = this.e;
        if (f5 != f4) {
            bundle.putFloat(k, f5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z58)) {
            return false;
        }
        z58 z58Var = (z58) obj;
        return this.a == z58Var.a && this.b == z58Var.b && this.c == z58Var.c && this.d == z58Var.d && this.e == z58Var.e;
    }

    public final int hashCode() {
        long j2 = this.a;
        long j3 = this.b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.c;
        int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
        float f2 = this.d;
        int iFloatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.e;
        return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }
}
