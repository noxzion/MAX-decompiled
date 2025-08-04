package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class rpe {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final uoe b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        int i2 = oze.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
        h = Integer.toString(3, 36);
        i = Integer.toString(4, 36);
    }

    public rpe(uoe uoeVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = uoeVar.a;
        this.a = i2;
        boolean z2 = false;
        oyb.d(i2 == iArr.length && i2 == zArr.length);
        this.b = uoeVar;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final rpe a(String str) {
        return new rpe(this.b.a(str), this.c, this.d, this.e);
    }

    public final uoe b() {
        return this.b;
    }

    public final xu5 c(int i2) {
        return this.b.d[i2];
    }

    public final int d(int i2) {
        return this.d[i2];
    }

    public final int e() {
        return this.b.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rpe.class != obj.getClass()) {
            return false;
        }
        rpe rpeVar = (rpe) obj;
        return this.c == rpeVar.c && this.b.equals(rpeVar.b) && Arrays.equals(this.d, rpeVar.d) && Arrays.equals(this.e, rpeVar.e);
    }

    public final boolean f() {
        for (boolean z : this.e) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(int i2) {
        return this.e[i2];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
