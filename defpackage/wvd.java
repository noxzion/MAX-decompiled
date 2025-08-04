package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wvd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ cwd Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wvd(cwd cwdVar, Continuation continuation) {
        super(2, continuation);
        this.Y = cwdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wvd wvdVar = (wvd) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wvdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wvd wvdVar = new wvd(this.Y, continuation);
        wvdVar.X = obj;
        return wvdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        cwd cwdVar = this.Y;
        List list2 = (List) cwdVar.z0.updateAndGet(new at5(list, 2, cwdVar));
        String str = ((xvd) cwdVar.A0.get()).a;
        if (str == null || str.length() == 0) {
            cwdVar.Z.m(null, new xrc(2, list2));
        }
        return jue.a;
    }
}
