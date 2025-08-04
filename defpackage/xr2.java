package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.search.ChatsListSearchScreen;

/* loaded from: classes.dex */
public final class xr2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ChatsListSearchScreen Y;
    public final /* synthetic */ cs8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr2(ChatsListSearchScreen chatsListSearchScreen, cs8 cs8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = chatsListSearchScreen;
        this.Z = cs8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xr2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xr2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        cs8 cs8Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = ChatsListSearchScreen.N0;
            bt2 bt2VarM0 = this.Y.m0();
            long j = cs8Var.Y.a;
            this.X = 1;
            obj = xs7.U(((n3a) bt2VarM0.Z).b(), new ns2(bt2VarM0, j, cs8Var.X, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        Long l = (Long) obj;
        if (l != null) {
            zu2.b2(zu2.c, cs8Var.Y.a, "local", new Long(l.longValue()), null, cs8Var.b, null, 104);
        }
        return jue.a;
    }
}
