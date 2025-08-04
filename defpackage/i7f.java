package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class i7f {
    public final f7f a;
    public volatile long b = -1;

    public i7f(f7f f7fVar) {
        this.a = f7fVar;
    }

    @a1e
    public final void onEvent(u89 u89Var) {
        Object next;
        o10 o10Var;
        if (u89Var.a != this.b) {
            return;
        }
        this.a.l().f(this);
        i22 i22VarY = this.a.m().y(this.a.X);
        if (i22VarY == null) {
            this.a.l().c(new jh0(this.a.a, new uae("attachment.token.expired", "chat deleted", null)));
            return;
        }
        vo8 vo8VarJ = this.a.p().j(i22VarY.a, this.a.Y);
        if (vo8VarJ == null || vo8VarJ.z0 == ls8.DELETED) {
            this.a.l().c(new jh0(this.a.a, new uae("attachment.token.expired", "message deleted", null)));
            return;
        }
        if (vo8VarJ.D0 == null) {
            this.a.l().c(new jh0(this.a.a, new uae("attachment.token.expired", "attaches not found", null)));
        }
        long j = this.a.o;
        jj7 jj7Var = vo8VarJ.D0;
        if (jj7Var == null) {
            o10Var = null;
        } else {
            Iterator it = ((List) jj7Var.a).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((o10) next).d.a == j) {
                        break;
                    }
                }
            }
            o10Var = (o10) next;
        }
        if (o10Var == null) {
            this.a.l().c(new jh0(this.a.a, new uae("attachment.token.expired", "video deleted", null)));
            return;
        }
        n10 n10Var = o10Var.d;
        f7f f7fVar = this.a;
        f7f f7fVar2 = new f7f(f7fVar.a, f7fVar.o, f7fVar.X, f7fVar.Y, vo8VarJ.b, f7fVar.w0, f7fVar.x0, f7fVar.y0, n10Var.m, true);
        pl plVar = this.a.c;
        qbe qbeVar = (qbe) (plVar != null ? plVar : null).O.getValue();
        qbeVar.getClass();
        ((ybe) qbeVar).b(f7fVar2, f7fVar2, false);
    }

    @a1e
    public final void onEvent(t89 t89Var) {
        if (t89Var.a != this.b) {
            return;
        }
        this.a.l().f(this);
        this.a.l().c(new jh0(this.a.a, t89Var.b));
    }
}
