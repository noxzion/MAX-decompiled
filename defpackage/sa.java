package defpackage;

import java.util.function.UnaryOperator;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* loaded from: classes.dex */
public final class sa extends taf {
    public final t0c X;
    public final m54 b;
    public final t97 c;
    public final grd o;

    public sa(t97 t97Var, m54 m54Var) {
        this.b = m54Var;
        this.c = t97Var;
        grd grdVarA = hrd.a(qa.c);
        this.o = grdVarA;
        this.X = new t0c(grdVarA);
        ez3.N(new ck5(((py0) ((vx0) t97Var.getValue())).w0, new ra(this, null), 5), this.a);
    }

    public final void q(final boolean z) {
        final py0 py0Var = (py0) ((vx0) this.c.getValue());
        fn6 fn6Var = udd.e;
        if (fn6Var != null) {
            py0Var.getClass();
            if (fn6Var.c()) {
                fn6Var.d(tn7.X, "CallAdminSettingsController", us8.k("Update users from waiting room for all with apply state=", z), null);
            }
        }
        py0Var.Y.updateAndGet(new UnaryOperator() { // from class: ay0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                boolean z2;
                bs bsVar = (bs) obj;
                bsVar.getClass();
                ur urVar = new ur(bsVar);
                while (true) {
                    boolean zHasNext = urVar.hasNext();
                    z2 = z;
                    if (!zHasNext) {
                        break;
                    }
                    ParticipantId participantIdC = xja.c(((Number) urVar.next()).longValue());
                    py0 py0Var2 = py0Var;
                    if (z2) {
                        Conversation conversationA = py0Var2.d().a();
                        if (conversationA != null) {
                            conversationA.promoteParticipant(participantIdC, true);
                        }
                    } else {
                        Conversation conversationA2 = py0Var2.d().a();
                        if (conversationA2 != null) {
                            conversationA2.removeParticipant(participantIdC);
                        }
                    }
                }
                return z2 ? bsVar : new bs(0);
            }
        });
        if (z) {
            return;
        }
        py0Var.j();
    }
}
