package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.photo.GifViewerWidget;

/* loaded from: classes.dex */
public final class f96 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ GifViewerWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f96(Continuation continuation, GifViewerWidget gifViewerWidget) {
        super(2, continuation);
        this.Y = gifViewerWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        f96 f96Var = (f96) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        f96Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        f96 f96Var = new f96(continuation, this.Y);
        f96Var.X = obj;
        return f96Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        j05 j05Var = (j05) this.X;
        k77[] k77VarArr = GifViewerWidget.y0;
        GifViewerWidget gifViewerWidget = this.Y;
        gifViewerWidget.getClass();
        if (j05Var instanceof d05) {
            d05 d05Var = (d05) j05Var;
            if (hhd.f(d05Var.a.x(), gifViewerWidget.l0()) && d05Var.a.j() == gifViewerWidget.m0()) {
                k68 k68VarY = gifViewerWidget.q0().y(gifViewerWidget.m0(), gifViewerWidget.l0());
                b68 b68Var = k68VarY instanceof b68 ? (b68) k68VarY : null;
                if (b68Var != null) {
                    if (gifViewerWidget.n0().getFailure()) {
                        gifViewerWidget.q0().A(gifViewerWidget.m0(), gifViewerWidget.l0());
                        gifViewerWidget.n0().r(b68Var.o, gifViewerWidget.n0().getFailure());
                    } else {
                        gifViewerWidget.q0().B(gifViewerWidget.m0(), gifViewerWidget.l0());
                    }
                }
            }
        } else if (j05Var instanceof e05) {
            e05 e05Var = (e05) j05Var;
            if (hhd.f(e05Var.a.x(), gifViewerWidget.l0()) && e05Var.a.j() == gifViewerWidget.m0()) {
                gifViewerWidget.w0 = null;
                k7f k7fVarO0 = gifViewerWidget.o0();
                if (k7fVarO0 != null) {
                    k7fVarO0.K0(false);
                    k7fVarO0.pause();
                    k7fVarO0.L0(null);
                    k7fVarO0.M0();
                }
                gifViewerWidget.p0().b();
            }
        } else if (j05Var instanceof f05) {
            f05 f05Var = (f05) j05Var;
            if (hhd.f(f05Var.a.Y, gifViewerWidget.l0())) {
                b68 b68Var2 = f05Var.a;
                if (b68Var2.a == gifViewerWidget.m0()) {
                    gifViewerWidget.n0().r(b68Var2.o, true);
                }
            }
        }
        return jue.a;
    }
}
