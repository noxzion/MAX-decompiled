package defpackage;

/* loaded from: classes2.dex */
public final class ab3 extends t81 {
    public final String b;
    public final y2b c;

    public ab3(String str, y2b y2bVar) {
        super(3);
        this.b = str;
        this.c = y2bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab3)) {
            return false;
        }
        ab3 ab3Var = (ab3) obj;
        return hhd.f(this.b, ab3Var.b) && hhd.f(this.c, ab3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "NameInputScreen(token=" + this.b + ", presetAvatars=" + this.c + ")";
    }
}
