package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public class q02 extends p02 {
    public final Object X;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q02(Object obj, hu3 hu3Var, int i, int i2, int i3) {
        super(hu3Var, i, i2);
        this.o = i3;
        this.X = obj;
    }

    @Override // defpackage.p02
    public Object h(d5b d5bVar, Continuation continuation) {
        switch (this.o) {
            case 0:
                Object objInvoke = ((i26) this.X).invoke(d5bVar, continuation);
                if (objInvoke != pu3.a) {
                    break;
                }
                break;
            default:
                ayc aycVar = new ayc(d5bVar);
                Iterator it = ((Iterable) this.X).iterator();
                while (it.hasNext()) {
                    xs7.E(d5bVar, null, null, new c12((pj5) it.next(), aycVar, null), 3);
                }
                break;
        }
        return jue.a;
    }

    @Override // defpackage.p02
    public p02 j(hu3 hu3Var, int i, int i2) {
        switch (this.o) {
            case 0:
                return new q02((i26) this.X, hu3Var, i, i2, 0);
            default:
                return new q02((Iterable) this.X, hu3Var, i, i2, 1);
        }
    }

    @Override // defpackage.p02
    public n1c l(ou3 ou3Var) {
        switch (this.o) {
            case 1:
                o02 o02Var = new o02(this, null);
                ru3 ru3Var = ru3.a;
                a5b a5bVar = new a5b(xie.x(ou3Var, this.a), xs7.a(this.b, 1, 4));
                a5bVar.start(ru3Var, a5bVar, o02Var);
                return a5bVar;
            default:
                return super.l(ou3Var);
        }
    }

    @Override // defpackage.p02
    public String toString() {
        switch (this.o) {
            case 0:
                return "block[" + ((i26) this.X) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }
}
