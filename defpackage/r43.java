package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class r43 {
    public final tt0 a;
    public final pae b;
    public final hcd c = icd.b(0, 0, 0, 7);
    public final t97 d;
    public final ContextScope e;

    public r43(tt0 tt0Var, pae paeVar, t97 t97Var) {
        this.a = tt0Var;
        this.b = paeVar;
        this.d = t97Var;
        this.e = n1g.a(((n3a) paeVar).a());
        tt0Var.d(this);
    }

    public final void a(m43 m43Var) {
        xs7.E(this.e, null, null, new n43(this, m43Var, null), 3);
    }

    @a1e
    public final void onAddChatEvent(m9 m9Var) {
        a(new k43(m9Var.b));
    }

    @a1e
    public final void onChatMembersUpdateEvent(vh2 vh2Var) {
        int iT = hr1.t(vh2Var.X);
        long j = vh2Var.o;
        if (iT == 0) {
            a(new k43(j));
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            a(new l43(j));
        }
    }

    @a1e
    public final void onIncomingMessageEvent(gv6 gv6Var) {
        if (gv6Var.Y) {
            xs7.E(this.e, null, null, new q43(this, gv6Var, null), 3);
        }
    }

    @a1e
    public final void onLeaveChatEvent(ea7 ea7Var) {
        a(new l43(ea7Var.b));
    }

    @a1e
    public final void onRemoveChatEvent(w8c w8cVar) {
        a(new l43(w8cVar.b));
    }
}
