package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;

/* loaded from: classes2.dex */
public final class v5b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileChangeLinkScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5b(Continuation continuation, ProfileChangeLinkScreen profileChangeLinkScreen) {
        super(2, continuation);
        this.Y = profileChangeLinkScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        v5b v5bVar = (v5b) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        v5bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v5b v5bVar = new v5b(continuation, this.Y);
        v5bVar.X = obj;
        return v5bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.Y.E((List) this.X);
        return jue.a;
    }
}
