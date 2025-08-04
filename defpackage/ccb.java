package defpackage;

/* loaded from: classes2.dex */
public final class ccb extends ncb {
    public final p92 a;

    public ccb(p92 p92Var) {
        this.a = p92Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ccb) && hhd.f(this.a, ((ccb) obj).a);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 16384;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 16384;
    }

    public final String toString() {
        return "ChatLinkItem(model=" + this.a + ")";
    }
}
