package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.search.SearchMessageBottomWidget;

/* loaded from: classes.dex */
public final class drc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SearchMessageBottomWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public drc(SearchMessageBottomWidget searchMessageBottomWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = searchMessageBottomWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        drc drcVar = (drc) n((a34) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        drcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        drc drcVar = new drc(this.Y, continuation);
        drcVar.X = obj;
        return drcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        orc.c.R1((a34) this.X);
        return jue.a;
    }
}
