package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g07 extends er3 {
    public final /* synthetic */ i26 X;
    public final /* synthetic */ Object Y;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g07(Continuation continuation, hu3 hu3Var, i26 i26Var, Object obj) {
        super(hu3Var, continuation);
        this.X = i26Var;
        this.Y = obj;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = this.o;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.o = 2;
            wx3.H(obj);
            return obj;
        }
        this.o = 1;
        wx3.H(obj);
        i26 i26Var = this.X;
        ete.g(2, i26Var);
        return i26Var.invoke(this.Y, this);
    }
}
