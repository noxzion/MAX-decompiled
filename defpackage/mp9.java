package defpackage;

/* loaded from: classes2.dex */
public final class mp9 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public mp9(int i, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = i != 0;
    }

    public static mp9 a(mp9 mp9Var, int i, boolean z, boolean z2, boolean z3, int i2) {
        if ((i2 & 1) != 0) {
            i = mp9Var.a;
        }
        if ((i2 & 2) != 0) {
            z = mp9Var.b;
        }
        if ((i2 & 4) != 0) {
            z2 = mp9Var.c;
        }
        if ((i2 & 8) != 0) {
            z3 = mp9Var.d;
        }
        mp9Var.getClass();
        return new mp9(i, z, z2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp9)) {
            return false;
        }
        mp9 mp9Var = (mp9) obj;
        return this.a == mp9Var.a && this.b == mp9Var.b && this.c == mp9Var.c && this.d == mp9Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + th2.f(th2.f(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "NotificationStackModel(hasCounterValue=" + this.a + ", hasReaction=" + this.b + ", hasMention=" + this.c + ", isMuted=" + this.d + ")";
    }
}
