package defpackage;

/* loaded from: classes2.dex */
public final class kwc {
    public final jwc a;
    public final fxa b;

    public kwc(jwc jwcVar, fxa fxaVar) {
        this.a = jwcVar;
        this.b = fxaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kwc)) {
            return false;
        }
        kwc kwcVar = (kwc) obj;
        return hhd.f(this.a, kwcVar.a) && hhd.f(this.b, kwcVar.b);
    }

    public final int hashCode() {
        jwc jwcVar = this.a;
        return this.b.hashCode() + ((jwcVar == null ? 0 : jwcVar.hashCode()) * 31);
    }

    public final String toString() {
        return "SelectedAvatarInfo(avatar=" + this.a + ", placeholder=" + this.b + ")";
    }
}
