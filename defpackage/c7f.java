package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.videomsg.VideoMessageWidget;

/* loaded from: classes.dex */
public final class c7f extends l5e implements i26 {
    public int X;
    public final /* synthetic */ VideoMessageWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7f(Continuation continuation, VideoMessageWidget videoMessageWidget) {
        super(2, continuation);
        this.Y = videoMessageWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((c7f) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new c7f(continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            VideoMessageWidget videoMessageWidget = this.Y;
            nc7 viewLifecycleOwner = videoMessageWidget.getViewLifecycleOwner();
            ob7 ob7Var = ob7.X;
            b7f b7fVar = new b7f(null, videoMessageWidget);
            this.X = 1;
            Object objH = gt0.H(viewLifecycleOwner.R(), ob7Var, b7fVar, this);
            if (objH != pu3Var) {
                objH = jueVar;
            }
            if (objH == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
