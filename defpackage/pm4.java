package defpackage;

/* loaded from: classes2.dex */
public final class pm4 {
    public final em4 a;
    public final em4 b;

    public pm4(em4 em4Var, em4 em4Var2) {
        this.a = em4Var;
        this.b = em4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm4)) {
            return false;
        }
        pm4 pm4Var = (pm4) obj;
        return hhd.f(this.a, pm4Var.a) && hhd.f(this.b, pm4Var.b);
    }

    public final int hashCode() {
        em4 em4Var = this.a;
        int iHashCode = (em4Var == null ? 0 : em4Var.hashCode()) * 31;
        em4 em4Var2 = this.b;
        return iHashCode + (em4Var2 != null ? em4Var2.hashCode() : 0);
    }

    public final String toString() {
        return "DraftsNews(chats=" + this.a + ", users=" + this.b + ")";
    }
}
