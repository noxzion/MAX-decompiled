package defpackage;

/* loaded from: classes.dex */
public final class ih7 {
    public final Object a;
    public final String b;

    public ih7(ta6 ta6Var, String str) {
        this.a = ta6Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih7)) {
            return false;
        }
        ih7 ih7Var = (ih7) obj;
        return this.a == ih7Var.a && this.b.equals(ih7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (System.identityHashCode(this.a) * 31);
    }
}
