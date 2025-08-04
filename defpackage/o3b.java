package defpackage;

/* loaded from: classes.dex */
public final class o3b {
    public static final o3b e = new o3b(null, null, w55.b, k11.g);
    public final String a;
    public final ete b;
    public final b65 c;
    public final k11 d;

    public o3b(String str, ete eteVar, b65 b65Var, k11 k11Var) {
        this.a = str;
        this.b = eteVar;
        this.c = b65Var;
        this.d = k11Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3b)) {
            return false;
        }
        o3b o3bVar = (o3b) obj;
        return hhd.f(this.a, o3bVar.a) && hhd.f(this.b, o3bVar.b) && hhd.f(this.c, o3bVar.c) && hhd.f(this.d, o3bVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ete eteVar = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (eteVar != null ? eteVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "PreviousCallState(callId=" + this.a + ", recallTarget=" + this.b + ", state=" + this.c + ", chatInfo=" + this.d + ")";
    }
}
