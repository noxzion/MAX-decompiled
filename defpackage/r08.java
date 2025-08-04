package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class r08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        r08 r08Var = (r08) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        r08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        r08 r08Var = new r08(continuation, this.Y);
        r08Var.X = obj;
        return r08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String string;
        wx3.H(obj);
        ivc ivcVar = (ivc) this.X;
        boolean z = ivcVar instanceof hvc;
        MediaBarWidget mediaBarWidget = this.Y;
        if (z) {
            k77[] k77VarArr = MediaBarWidget.h1;
            mediaBarWidget.y0().setVisibility(8);
        } else if (ivcVar instanceof fvc) {
            mediaBarWidget.K0 = ((fvc) ivcVar).a;
            MediaBarWidget.n0(mediaBarWidget);
            mediaBarWidget.z0().setDropdownRotationProgress(r4.a / 512.0f);
        } else if (ivcVar instanceof gvc) {
            k77[] k77VarArr2 = MediaBarWidget.h1;
            f56 f56VarT0 = mediaBarWidget.t0();
            gvc gvcVar = (gvc) ivcVar;
            o46 o46Var = gvcVar.a;
            f56VarT0.getClass();
            taf.o(f56VarT0.o, new v46(o46Var));
            o3 o3VarC = gvcVar.a.a.c();
            if (o3VarC instanceof d46) {
                string = mediaBarWidget.getContext().getString(((d46) o3VarC).a);
            } else {
                if (!(o3VarC instanceof e46)) {
                    throw new NoWhenBranchMatchedException();
                }
                string = ((e46) o3VarC).a;
            }
            mediaBarWidget.z0().setTitle(string);
        }
        return jue.a;
    }
}
