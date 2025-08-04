package defpackage;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class nr2 implements or2 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Map e;
    public final u16 f;
    public final Comparator g;

    public nr2(Set set, Set set2, Set set3, Set set4, Map map) {
        hd1 hd1Var = lk9.c;
        yz yzVar = t52.I;
        this.a = set;
        this.b = set2;
        this.c = set3;
        this.d = set4;
        this.e = map;
        this.f = hd1Var;
        this.g = yzVar;
    }

    @Override // defpackage.or2
    public final Comparator a() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr2)) {
            return false;
        }
        nr2 nr2Var = (nr2) obj;
        return hhd.f(this.a, nr2Var.a) && hhd.f(this.b, nr2Var.b) && hhd.f(this.c, nr2Var.c) && hhd.f(this.d, nr2Var.d) && hhd.f(this.e, nr2Var.e) && hhd.f(this.f, nr2Var.f) && hhd.f(this.g, nr2Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Filter(includedChats=" + this.a + ", includedFilters=" + this.b + ", excludedChats=" + this.c + ", excludedFilters=" + this.d + ", subjects=" + this.e + ", filterPredicate=" + this.f + ", comparator=" + this.g + ")";
    }
}
