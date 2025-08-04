package defpackage;

/* loaded from: classes.dex */
public final class l91 extends r91 {
    public final ize a;

    public l91(ize izeVar) {
        this.a = izeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l91) && this.a == ((l91) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ButtonAction(state=" + this.a + ")";
    }
}
