package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ds8 implements Serializable {
    public final long a;
    public final ym8 b;
    public final String c;
    public final List o;

    public ds8(String str, ArrayList arrayList, long j, ym8 ym8Var) {
        this.c = str;
        this.o = arrayList;
        this.a = j;
        this.b = ym8Var;
    }

    public final String toString() {
        return "{, feedback='" + r1g.v(this.c) + "', highlights=" + ete.p(this.o) + ", chatId='" + this.a + "', message=" + this.b + "}";
    }
}
