package defpackage;

/* loaded from: classes.dex */
public final class bg2 {
    public final mge a;

    public bg2(mge mgeVar) {
        this.a = mgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bg2) && hhd.f(this.a, ((bg2) obj).a);
    }

    public final int hashCode() {
        mge mgeVar = this.a;
        if (mgeVar == null) {
            return 0;
        }
        return mgeVar.hashCode();
    }

    public final String toString() {
        return me4.k(new StringBuilder("ToolbarState(title="), this.a, ")");
    }
}
