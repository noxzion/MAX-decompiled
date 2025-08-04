package defpackage;

/* loaded from: classes2.dex */
public final class g53 implements h53 {
    public final i22 a;
    public final CharSequence b;
    public final CharSequence c;
    public final long d;

    static {
        g53.class.hashCode();
    }

    public g53(i22 i22Var, CharSequence charSequence, String str) {
        this.a = i22Var;
        this.b = charSequence;
        this.c = str;
        this.d = i22Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g53)) {
            return false;
        }
        g53 g53Var = (g53) obj;
        return this.d == g53Var.d && hhd.f(this.b, g53Var.b) && hhd.f(this.c, g53Var.c);
    }

    @Override // defpackage.h53
    public final long getId() {
        return this.d;
    }

    public final int hashCode() {
        return this.c.hashCode() + me4.f(this.b, sxe.m(g53.class.getName().hashCode() * 31, 31, this.d), 31);
    }
}
