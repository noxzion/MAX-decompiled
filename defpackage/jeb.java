package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.profile.ProfileScreen;

/* loaded from: classes2.dex */
public final class jeb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jeb(Continuation continuation, ProfileScreen profileScreen) {
        super(2, continuation);
        this.Y = profileScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jeb jebVar = (jeb) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jebVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jeb jebVar = new jeb(continuation, this.Y);
        jebVar.X = obj;
        return jebVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        k77[] k77VarArr = ProfileScreen.H0;
        f6c adapter = this.Y.p0().getAdapter();
        seb sebVar = adapter instanceof seb ? (seb) adapter : null;
        if (sebVar != null) {
            sebVar.E(list);
        }
        return jue.a;
    }
}
