package defpackage;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class yib implements Serializable {
    public final j22 a;
    public final List b;
    public final gn3 c;

    public yib(j22 j22Var, zy zyVar, gn3 gn3Var) {
        this.a = j22Var;
        this.b = zyVar;
        this.c = gn3Var;
    }

    public final String toString() {
        return "{chat=" + this.a + ", highlights=" + ete.p(this.b) + ", contactSearchResult=" + this.c + "}";
    }
}
