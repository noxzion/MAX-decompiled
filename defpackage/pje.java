package defpackage;

/* loaded from: classes.dex */
public final class pje implements lt0 {
    public long X;
    public boolean Y;
    public v8 Z = v8.Y;
    public Object a;
    public Object b;
    public int c;
    public long o;

    public final long a(int i, int i2) {
        t8 t8VarA = this.Z.a(i);
        if (t8VarA.b != -1) {
            return t8VarA.X[i2];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        int i;
        t8 t8VarA;
        int i2;
        v8 v8Var = this.Z;
        long j2 = this.o;
        v8Var.getClass();
        if (j == Long.MIN_VALUE) {
            return -1;
        }
        if (j2 != -9223372036854775807L && j >= j2) {
            return -1;
        }
        int i3 = v8Var.o;
        while (true) {
            i = v8Var.a;
            if (i3 >= i || ((v8Var.a(i3).a == Long.MIN_VALUE || v8Var.a(i3).a > j) && ((i2 = (t8VarA = v8Var.a(i3)).b) == -1 || t8VarA.a(-1) < i2))) {
                break;
            }
            i3++;
        }
        if (i3 < i) {
            return i3;
        }
        return -1;
    }

    public final int c(long j) {
        v8 v8Var = this.Z;
        long j2 = this.o;
        int i = v8Var.a - 1;
        while (i >= 0 && j != Long.MIN_VALUE) {
            long j3 = v8Var.a(i).a;
            if (j3 != Long.MIN_VALUE) {
                if (j >= j3) {
                    break;
                }
                i--;
            } else {
                if (j2 != -9223372036854775807L && j >= j2) {
                    break;
                }
                i--;
            }
        }
        if (i >= 0) {
            t8 t8VarA = v8Var.a(i);
            int i2 = t8VarA.b;
            if (i2 == -1) {
                return i;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = t8VarA.o[i3];
                if (i4 == 0 || i4 == 1) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final int d(int i, int i2) {
        t8 t8VarA = this.Z.a(i);
        if (t8VarA.b != -1) {
            return t8VarA.o[i2];
        }
        return 0;
    }

    public final int e(int i) {
        return this.Z.a(i).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !pje.class.equals(obj.getClass())) {
            return false;
        }
        pje pjeVar = (pje) obj;
        return mze.a(this.a, pjeVar.a) && mze.a(this.b, pjeVar.b) && this.c == pjeVar.c && this.o == pjeVar.o && this.X == pjeVar.X && this.Y == pjeVar.Y && mze.a(this.Z, pjeVar.Z);
    }

    public final long f() {
        return this.X;
    }

    public final boolean g(int i) {
        return this.Z.a(i).Z;
    }

    public final void h(Object obj, Object obj2, int i, long j, long j2, v8 v8Var, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = i;
        this.o = j;
        this.X = j2;
        this.Z = v8Var;
        this.Y = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.o;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.X;
        return this.Z.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.Y ? 1 : 0)) * 31);
    }
}
