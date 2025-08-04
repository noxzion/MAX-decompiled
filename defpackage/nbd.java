package defpackage;

import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class nbd implements pf4 {
    public static final t97 h = ez3.O(3, new vfc(23));
    public final t97 a;
    public final t97 b;
    public final ContextScope c;
    public int d;
    public boolean e;
    public qod f;
    public final t0c g;

    public nbd(t97 t97Var, t97 t97Var2) {
        this.a = t97Var2;
        this.b = t97Var;
        long jNanoTime = System.nanoTime();
        this.c = n1g.a(((n3a) ((pae) t97Var2.getValue())).a());
        this.g = new t0c(hrd.a(Collections.singletonList(new z14(jNanoTime, new hge(mtb.oneme_settings_send_logs), phc.c, null, null, 24))));
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.g;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        qod qodVar = this.f;
        if (qodVar == null || !qodVar.isActive()) {
            this.f = xs7.E(this.c, ((n3a) ((pae) this.a.getValue())).b(), null, new mbd(this, null), 2);
            return;
        }
        hba hbaVar = (hba) ff4.a.getAccessor().c(hba.class);
        hbaVar.i("Логи уже скачиваются");
        if (this.e) {
            List list = (List) h.getValue();
            int i = this.d;
            if (i > 3) {
                i = 3;
            }
            hbaVar.b((CharSequence) list.get(i));
        }
        hbaVar.j();
        this.d++;
    }
}
