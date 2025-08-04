package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f07 extends hcc {
    public int b;
    public final /* synthetic */ i26 c;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f07(i26 i26Var, Object obj, Continuation continuation) {
        super(continuation);
        this.c = i26Var;
        this.o = obj;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.b = 2;
            wx3.H(obj);
            return obj;
        }
        this.b = 1;
        wx3.H(obj);
        i26 i26Var = this.c;
        ete.g(2, i26Var);
        return i26Var.invoke(this.o, this);
    }
}
