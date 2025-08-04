package defpackage;

import java.util.HashSet;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.workmanager.BacklogWorker;

/* loaded from: classes2.dex */
public final class de0 extends l5e implements i26 {
    public final /* synthetic */ BacklogWorker X;
    public final /* synthetic */ HashSet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de0(BacklogWorker backlogWorker, HashSet hashSet, Continuation continuation) {
        super(2, continuation);
        this.X = backlogWorker;
        this.Y = hashSet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        de0 de0Var = (de0) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        de0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new de0(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.e().g().updateState(0, o23.s0(this.Y));
        return jue.a;
    }
}
