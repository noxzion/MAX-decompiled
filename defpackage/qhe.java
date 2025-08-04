package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class qhe {
    public final phe a;
    public final ohe b;
    public final List c;

    public qhe(phe pheVar, ohe oheVar, List list) {
        this.a = pheVar;
        this.b = oheVar;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qhe)) {
            return false;
        }
        qhe qheVar = (qhe) obj;
        if (!hhd.f(this.a, qheVar.a) || !hhd.f(this.b, qheVar.b)) {
            return false;
        }
        qheVar.getClass();
        return hhd.f(null, null) && hhd.f(this.c, qheVar.c);
    }

    public final int hashCode() {
        phe pheVar = this.a;
        int iHashCode = (pheVar == null ? 0 : pheVar.a.hashCode()) * 31;
        ohe oheVar = this.b;
        return this.c.hashCode() + ((((iHashCode + (oheVar == null ? 0 : oheVar.hashCode())) * 31) + 0) * 31);
    }

    public final String toString() {
        return "ThemeBackgroundDrawModel(pattern=" + this.a + ", gradient=" + this.b + ", blur=" + ((Object) null) + ", colorEllipse=" + this.c + ")";
    }
}
