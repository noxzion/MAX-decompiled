package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.devmenu.server.ServerHostBottomSheet;

/* loaded from: classes.dex */
public final class pzc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ServerHostBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pzc(Continuation continuation, ServerHostBottomSheet serverHostBottomSheet) {
        super(2, continuation);
        this.Y = serverHostBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pzc pzcVar = (pzc) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pzcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pzc pzcVar = new pzc(continuation, this.Y);
        pzcVar.X = obj;
        return pzcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.E0.E((List) this.X);
        return jue.a;
    }
}
