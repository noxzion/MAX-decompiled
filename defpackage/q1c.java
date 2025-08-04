package defpackage;

/* loaded from: classes.dex */
public final class q1c extends d8 {
    public final CharSequence f;

    public q1c(String str) {
        super(16);
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q1c) && hhd.f(this.f, ((q1c) obj).f);
    }

    @Override // defpackage.d8
    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // defpackage.d8
    public final String toString() {
        return "Name(name=" + ((Object) this.f) + ")";
    }
}
