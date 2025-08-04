package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class uve {
    public final long a;
    public final String b;
    public final List c;
    public final ls8 d;

    public uve(long j, String str, List list, ls8 ls8Var) {
        this.a = j;
        this.b = str;
        this.c = list;
        this.d = ls8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uve)) {
            return false;
        }
        uve uveVar = (uve) obj;
        return this.a == uveVar.a && hhd.f(this.b, uveVar.b) && hhd.f(this.c, uveVar.c) && this.d == uveVar.d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return this.d.hashCode() + c3d.f(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "UpdateTextEntity(id=" + this.a + ", text=" + this.b + ", elements=" + this.c + ", status=" + this.d + ")";
    }
}
