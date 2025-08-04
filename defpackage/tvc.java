package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;

/* loaded from: classes2.dex */
public final class tvc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SelectAlbumWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tvc(Continuation continuation, SelectAlbumWidget selectAlbumWidget) {
        super(2, continuation);
        this.Y = selectAlbumWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tvc tvcVar = (tvc) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tvcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tvc tvcVar = new tvc(continuation, this.Y);
        tvcVar.X = obj;
        return tvcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dvc dvcVar = (dvc) this.X;
        if (!(dvcVar instanceof dvc)) {
            throw new NoWhenBranchMatchedException();
        }
        k77[] k77VarArr = SelectAlbumWidget.Y;
        this.Y.m0().j(dvcVar.a);
        return jue.a;
    }
}
