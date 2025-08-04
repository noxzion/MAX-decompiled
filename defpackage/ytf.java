package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ytf {
    public final String a;
    public final ctf b;
    public final zy3 c;
    public final int d;
    public final int e;
    public final List f;
    public final List g;

    public ytf(String str, ctf ctfVar, zy3 zy3Var, int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        this.a = str;
        this.b = ctfVar;
        this.c = zy3Var;
        this.d = i;
        this.e = i2;
        this.f = arrayList;
        this.g = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ytf)) {
            return false;
        }
        ytf ytfVar = (ytf) obj;
        return hhd.f(this.a, ytfVar.a) && this.b == ytfVar.b && hhd.f(this.c, ytfVar.c) && this.d == ytfVar.d && this.e == ytfVar.e && hhd.f(this.f, ytfVar.f) && hhd.f(this.g, ytfVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + c3d.f(this.f, c3d.d(this.e, c3d.d(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "WorkInfoPojo(id=" + this.a + ", state=" + this.b + ", output=" + this.c + ", runAttemptCount=" + this.d + ", generation=" + this.e + ", tags=" + this.f + ", progress=" + this.g + ')';
    }
}
