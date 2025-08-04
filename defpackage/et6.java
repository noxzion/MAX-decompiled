package defpackage;

/* loaded from: classes.dex */
public final class et6 implements tjb {
    public static final et6 d;
    public int a;
    public boolean b;
    public boolean c;

    static {
        et6 et6Var = new et6();
        et6Var.a = Integer.MAX_VALUE;
        et6Var.b = true;
        et6Var.c = true;
        d = et6Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof et6)) {
            return false;
        }
        et6 et6Var = (et6) obj;
        return this.a == et6Var.a && this.b == et6Var.b && this.c == et6Var.c;
    }

    public final int hashCode() {
        return ((this.b ? 4194304 : 0) ^ this.a) ^ (this.c ? 8388608 : 0);
    }
}
