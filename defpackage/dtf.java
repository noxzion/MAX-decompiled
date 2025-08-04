package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;

/* loaded from: classes.dex */
public final class dtf {
    public final UUID a;
    public final ctf b;
    public final zy3 c;
    public final HashSet d;
    public final zy3 e;
    public final int f;
    public final int g;

    public dtf(UUID uuid, ctf ctfVar, zy3 zy3Var, ArrayList arrayList, zy3 zy3Var2, int i, int i2) {
        this.a = uuid;
        this.b = ctfVar;
        this.c = zy3Var;
        this.d = new HashSet(arrayList);
        this.e = zy3Var2;
        this.f = i;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dtf.class != obj.getClass()) {
            return false;
        }
        dtf dtfVar = (dtf) obj;
        if (this.f == dtfVar.f && this.g == dtfVar.g && this.a.equals(dtfVar.a) && this.b == dtfVar.b && this.c.equals(dtfVar.c) && this.d.equals(dtfVar.d)) {
            return this.e.equals(dtfVar.e);
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f) * 31) + this.g;
    }

    public final String toString() {
        return "WorkInfo{mId='" + this.a + "', mState=" + this.b + ", mOutputData=" + this.c + ", mTags=" + this.d + ", mProgress=" + this.e + '}';
    }
}
