package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.devmenu.threadsviewer.ThreadsStateViewerScreen;

/* loaded from: classes.dex */
public final class pie extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ThreadsStateViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pie(Continuation continuation, ThreadsStateViewerScreen threadsStateViewerScreen) {
        super(2, continuation);
        this.Y = threadsStateViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pie pieVar = (pie) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pieVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pie pieVar = new pie(continuation, this.Y);
        pieVar.X = obj;
        return pieVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.o.E((List) this.X);
        return jue.a;
    }
}
