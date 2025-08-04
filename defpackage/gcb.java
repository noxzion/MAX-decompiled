package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public abstract class gcb extends mcb {
    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        if (equals(dcb.a)) {
            return pg7Var instanceof dcb;
        }
        if (this instanceof ecb) {
            return pg7Var instanceof ecb;
        }
        if (this instanceof fcb) {
            return (pg7Var instanceof fcb) && ((fcb) this).a.a == ((fcb) pg7Var).a.a;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (equals(dcb.a)) {
            return pg7Var instanceof dcb;
        }
        if (this instanceof ecb) {
            return pg7Var instanceof ecb;
        }
        if (this instanceof fcb) {
            return (pg7Var instanceof fcb) && hhd.f(((fcb) this).a, ((fcb) pg7Var).a);
        }
        throw new NoWhenBranchMatchedException();
    }
}
