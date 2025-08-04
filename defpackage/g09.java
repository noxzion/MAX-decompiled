package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class g09 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ AtomicInteger Z;
    public final /* synthetic */ MessagesListWidget w0;
    public final /* synthetic */ l7c x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g09(Continuation continuation, AtomicInteger atomicInteger, MessagesListWidget messagesListWidget, l7c l7cVar) {
        super(2, continuation);
        this.Z = atomicInteger;
        this.w0 = messagesListWidget;
        this.x0 = l7cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g09) n(obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g09 g09Var = new g09(continuation, this.Z, this.w0, this.x0);
        g09Var.Y = obj;
        return g09Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jpc jpcVar;
        jpc jpcVar2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        MessagesListWidget messagesListWidget = this.w0;
        if (i == 0) {
            wx3.H(obj);
            jpcVar = (jpc) this.Y;
            int iIncrementAndGet = this.Z.incrementAndGet();
            k77[] k77VarArr = MessagesListWidget.b1;
            int iW = messagesListWidget.n0().w();
            l7c l7cVar = this.x0;
            if (iW == 0) {
                l7cVar.a = z3d.a();
                messagesListWidget.n0().t1(new h09(this.w0, this.Z, iIncrementAndGet, jpcVar, this.x0));
                return jue.a;
            }
            z63 z63Var = (z63) l7cVar.a;
            if (z63Var != null) {
                this.Y = jpcVar;
                this.X = 1;
                if (((a73) z63Var).awaitInternal(this) == pu3Var) {
                    return pu3Var;
                }
                jpcVar2 = jpcVar;
            }
            MessagesListWidget.l0(messagesListWidget, jpcVar);
            return jue.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jpcVar2 = (jpc) this.Y;
        wx3.H(obj);
        jpcVar = jpcVar2;
        MessagesListWidget.l0(messagesListWidget, jpcVar);
        return jue.a;
    }
}
