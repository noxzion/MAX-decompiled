package defpackage;

/* loaded from: classes2.dex */
public final class de2 {
    public final eea a;
    public final CharSequence b;

    public de2(eea eeaVar, String str) {
        this.a = eeaVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof de2)) {
            return false;
        }
        de2 de2Var = (de2) obj;
        return hhd.f(this.a, de2Var.a) && hhd.f(this.b, de2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ChatMediaTabsViewState(avatarParams=" + this.a + ", chatName=" + ((Object) this.b) + ")";
    }
}
