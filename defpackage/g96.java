package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.photo.GifViewerWidget;

/* loaded from: classes.dex */
public final class g96 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ GifViewerWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g96(Continuation continuation, GifViewerWidget gifViewerWidget) {
        super(2, continuation);
        this.Y = gifViewerWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        g96 g96Var = (g96) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g96Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g96 g96Var = new g96(continuation, this.Y);
        g96Var.X = obj;
        return g96Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        v2f v2fVar;
        wx3.H(obj);
        cg2 cg2Var = (cg2) this.X;
        GifViewerWidget gifViewerWidget = this.Y;
        String str = gifViewerWidget.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            boolean z = cg2Var.b != null;
            fn6Var.d(tn7Var, str, i0e.E("Media viewer. Video page state changed, \n                        |hasContent:" + z + ", \n                        |item:" + cg2Var.a + ", curMsgId:" + gifViewerWidget.m0() + ", \n                        |curAttachId:" + gifViewerWidget.l0() + "\n                        |"), null);
        }
        k68 k68Var = cg2Var.a;
        if (k68Var != null && k68Var.j() == gifViewerWidget.m0() && hhd.f(cg2Var.a.x(), gifViewerWidget.l0()) && (v2fVar = cg2Var.b) != null) {
            gifViewerWidget.w0 = v2fVar;
            k7f k7fVarO0 = gifViewerWidget.o0();
            if (k7fVarO0 != null) {
                k7fVarO0.g(0.0f);
            }
            k7f k7fVarO02 = gifViewerWidget.o0();
            if (k7fVarO02 != null) {
                k7fVarO02.K0(true);
            }
            k7f k7fVarO03 = gifViewerWidget.o0();
            if (k7fVarO03 != null) {
                k7fVarO03.H0(cg2Var.b);
            }
            ydc ydcVar = gifViewerWidget.Z;
            if (ydcVar != null) {
                ydcVar.p();
            }
            gifViewerWidget.p0().a(gifViewerWidget.x0);
        }
        return jue.a;
    }
}
