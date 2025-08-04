package defpackage;

import java.util.Collections;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class ef6 implements pf4 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final ContextScope e;
    public qod f;
    public final t0c g;

    public ef6(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var3;
        this.c = t97Var2;
        this.d = t97Var4;
        long jNanoTime = System.nanoTime();
        this.e = n1g.a(((n3a) ((pae) t97Var3.getValue())).a());
        this.g = new t0c(hrd.a(Collections.singletonList(new z14(jNanoTime, new hge(mtb.oneme_settings_dump_heap), phc.c, null, null, 24))));
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.g;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        qod qodVar = this.f;
        if (qodVar == null || !qodVar.isActive()) {
            this.f = xs7.E(this.e, ((n3a) ((pae) this.b.getValue())).b(), null, new df6(this, null), 2);
        } else {
            hba hbaVar = (hba) this.d.getValue();
            hbaVar.i("Дамп памяти уже происходит, нужно немного подождать");
            hbaVar.j();
        }
    }
}
