package defpackage;

/* loaded from: classes2.dex */
public final class jcb extends ncb {
    public final int a;
    public final o7d b;
    public final boolean c;
    public final int o;

    public jcb(int i, o7d o7dVar, boolean z, int i2) {
        this.a = i;
        this.b = o7dVar;
        this.c = z;
        this.o = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jcb)) {
            return false;
        }
        jcb jcbVar = (jcb) obj;
        return this.a == jcbVar.a && hhd.f(this.b, jcbVar.b) && this.c == jcbVar.c && kjd.p(this.o, jcbVar.o);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + th2.f((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31, this.c);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.o;
    }

    public final String toString() {
        return "InviteActionItem(actionId=" + this.a + ", model=" + this.b + ", isEnabled=" + this.c + ", itemViewType=" + kjd.P(this.o) + ")";
    }
}
