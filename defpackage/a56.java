package defpackage;

/* loaded from: classes2.dex */
public final class a56 implements e56 {
    public final int a;
    public final String b;
    public final yk7 c;

    public a56(int i, String str, yk7 yk7Var) {
        this.a = i;
        this.b = str;
        this.c = yk7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a56)) {
            return false;
        }
        a56 a56Var = (a56) obj;
        return this.a == a56Var.a && hhd.f(this.b, a56Var.b) && hhd.f(this.c, a56Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + me4.d(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "OpenFullScreenMedia(uiPosition=" + this.a + ", albumId=" + this.b + ", item=" + this.c + ")";
    }
}
