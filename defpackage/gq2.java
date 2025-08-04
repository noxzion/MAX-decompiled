package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public final class gq2 implements og6 {
    public static final List f = Collections.singletonList(new fq2());
    public final r7e b;
    public final r7e c;
    public final yz d = new yz(13);
    public final yz e = new yz(14);

    public gq2(r7e r7eVar, t97 t97Var) {
        this.b = new r7e(new qo1(r7eVar, t97Var, this, 1));
        this.c = new r7e(new qo1(r7eVar, t97Var, this, 2));
    }

    @Override // defpackage.og6
    public final boolean a() {
        return false;
    }

    @Override // defpackage.og6
    public final Comparator c() {
        return this.d;
    }

    @Override // defpackage.og6
    public final Comparator e() {
        return this.e;
    }

    @Override // defpackage.og6
    public final long g() {
        return ((Number) this.b.getValue()).longValue();
    }

    @Override // defpackage.og6
    public final long h() {
        return ((Number) this.c.getValue()).longValue();
    }

    @Override // defpackage.og6
    public final List i() {
        return f;
    }
}
