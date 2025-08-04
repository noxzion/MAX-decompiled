package defpackage;

import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class up1 extends l5e implements i26 {
    public final /* synthetic */ List X;
    public final /* synthetic */ nxc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up1(List list, nxc nxcVar, Continuation continuation) {
        super(2, continuation);
        this.X = list;
        this.Y = nxcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        up1 up1Var = (up1) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        up1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new up1(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        for (wg6 wg6Var : this.X) {
            boolean z = wg6Var instanceof sg6;
            nxc nxcVar = this.Y;
            if (z) {
                sg6 sg6Var = (sg6) wg6Var;
                ((luf) ((t97) nxcVar.b).getValue()).a(new j0d(sg6Var.b, sg6Var.d, null, false, md4.REGULAR));
            } else if (wg6Var instanceof ug6) {
                ug6 ug6Var = (ug6) wg6Var;
                ((luf) ((t97) nxcVar.b).getValue()).a(new j0d(ug6Var.b, ug6Var.c, null, false, md4.REGULAR));
            } else if (wg6Var instanceof tg6) {
                nb1 nb1Var = (nb1) ((t97) nxcVar.c).getValue();
                String str = ((tg6) wg6Var).d;
                phd phdVarH = nb1Var.a.n().h(s59.a);
                mb1 mb1Var = new mb1(0, str);
                bw1 bw1Var = new bw1(1);
                Objects.requireNonNull(bw1Var, "observer is null");
                try {
                    pn1 pn1Var = new pn1(bw1Var, 7, mb1Var);
                    bw1Var.d(pn1Var);
                    phdVarH.k(pn1Var);
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            } else if (!(wg6Var instanceof vg6)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return jue.a;
    }
}
