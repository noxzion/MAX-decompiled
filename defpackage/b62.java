package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class b62 {
    public static final b62 f = new b62(null, 0, 0, 0, Collections.emptyList());
    public static final b62 g = new b62(null, 0, 0, 0, Collections.emptyList());
    public final h62 a;
    public final int b;
    public final long c;
    public final long d;
    public final List e;

    public b62(h62 h62Var, int i, long j, long j2, List list) {
        this.a = h62Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = list;
    }

    public final a62 a() {
        a62 a62Var = new a62();
        a62Var.o = this.a;
        a62Var.a = this.b;
        a62Var.b = this.c;
        a62Var.c = this.d;
        a62Var.X = this.e;
        return a62Var;
    }
}
