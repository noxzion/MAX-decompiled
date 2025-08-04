package defpackage;

/* loaded from: classes2.dex */
public final class zda implements bea {
    public final jea a;

    public zda(gea geaVar) {
        this.a = geaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zda) && hhd.f(this.a, ((zda) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Icon(icon=" + this.a + ")";
    }
}
