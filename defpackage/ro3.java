package defpackage;

/* loaded from: classes.dex */
public final class ro3 {
    public final mm3 a;

    public ro3(mm3 mm3Var) {
        this.a = mm3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ro3) && hhd.f(this.a, ((ro3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnResult(contactsResult=" + this.a + ")";
    }
}
