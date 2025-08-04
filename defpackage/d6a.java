package defpackage;

import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public final class d6a {
    public final Collection a;
    public final t97 b;
    public final s16 c;
    public final s16 d;

    public d6a(List list, t97 t97Var, jq2 jq2Var, jq2 jq2Var2) {
        this.a = list;
        this.b = t97Var;
        this.c = jq2Var;
        this.d = jq2Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6a)) {
            return false;
        }
        d6a d6aVar = (d6a) obj;
        return hhd.f(this.a, d6aVar.a) && hhd.f(this.b, d6aVar.b) && hhd.f(this.c, d6aVar.c) && hhd.f(this.d, d6aVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + th2.f(th2.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, true), 31, false)) * 31);
    }

    public final String toString() {
        return "Config(targets=" + this.a + ", fileSystem=" + this.b + ", isBuildObfuscated=true, isBuildDebugOrBeta=false, debugModeProvider=" + this.c + ", dispatcherProvider=" + this.d + ")";
    }
}
