package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class bka {
    public final qja a;
    public final Map b;
    public final Map c;
    public final le1 d;
    public final le1 e;
    public final Map f;
    public final Map g;
    public final boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ bka(qja qjaVar) {
        iw4 iw4Var = iw4.a;
        this(qjaVar, iw4Var, iw4Var, null, null, iw4Var, iw4Var, false);
    }

    public final le1 a() {
        Object next;
        le1 id;
        Map map = this.f;
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((qja) next).a.m()) {
                break;
            }
        }
        qja qjaVar = (qja) next;
        return (qjaVar == null || (id = qjaVar.a.getId()) == null) ? (le1) o23.W(map.keySet()) : id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bka)) {
            return false;
        }
        bka bkaVar = (bka) obj;
        return hhd.f(this.a, bkaVar.a) && hhd.f(this.b, bkaVar.b) && hhd.f(this.c, bkaVar.c) && hhd.f(this.d, bkaVar.d) && hhd.f(this.e, bkaVar.e) && hhd.f(this.f, bkaVar.f) && hhd.f(this.g, bkaVar.g) && this.h == bkaVar.h;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        le1 le1Var = this.d;
        int iHashCode2 = (iHashCode + (le1Var == null ? 0 : le1Var.hashCode())) * 31;
        le1 le1Var2 = this.e;
        return Boolean.hashCode(this.h) + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode2 + (le1Var2 != null ? le1Var2.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ParticipantsState(me=" + this.a + ", usersInCall=" + this.b + ", participants=" + this.c + ", primarySpeaker=" + this.d + ", opponentSpeaker=" + this.e + ", screenShareSpeakers=" + this.f + ", raisedHands=" + this.g + ", hasAnyEnabledCamera=" + this.h + ")";
    }

    public bka(qja qjaVar, Map map, Map map2, le1 le1Var, le1 le1Var2, Map map3, Map map4, boolean z) {
        this.a = qjaVar;
        this.b = map;
        this.c = map2;
        this.d = le1Var;
        this.e = le1Var2;
        this.f = map3;
        this.g = map4;
        this.h = z;
    }
}
