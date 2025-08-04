package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.photo.PhotoViewerWidget;

/* loaded from: classes.dex */
public final class upa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PhotoViewerWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public upa(Continuation continuation, PhotoViewerWidget photoViewerWidget) {
        super(2, continuation);
        this.Y = photoViewerWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        upa upaVar = (upa) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        upaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        upa upaVar = new upa(continuation, this.Y);
        upaVar.X = obj;
        return upaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        j05 j05Var = (j05) this.X;
        k77[] k77VarArr = PhotoViewerWidget.X;
        PhotoViewerWidget photoViewerWidget = this.Y;
        photoViewerWidget.getClass();
        if (j05Var instanceof d05) {
            d05 d05Var = (d05) j05Var;
            if (hhd.f(d05Var.a.x(), photoViewerWidget.l0()) && d05Var.a.j() == photoViewerWidget.m0()) {
                k68 k68VarY = photoViewerWidget.o0().y(photoViewerWidget.m0(), photoViewerWidget.l0());
                b68 b68Var = k68VarY instanceof b68 ? (b68) k68VarY : null;
                if (b68Var != null) {
                    if (photoViewerWidget.n0().getFailure()) {
                        photoViewerWidget.o0().A(photoViewerWidget.m0(), photoViewerWidget.l0());
                        photoViewerWidget.n0().r(b68Var.o, photoViewerWidget.n0().getFailure());
                    } else {
                        photoViewerWidget.o0().B(photoViewerWidget.m0(), photoViewerWidget.l0());
                    }
                }
            }
        } else if (j05Var instanceof f05) {
            f05 f05Var = (f05) j05Var;
            if (hhd.f(f05Var.a.Y, photoViewerWidget.l0())) {
                b68 b68Var2 = f05Var.a;
                if (b68Var2.a == photoViewerWidget.m0()) {
                    photoViewerWidget.n0().r(b68Var2.o, true);
                }
            }
        }
        return jue.a;
    }
}
