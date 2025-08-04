package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.gallery.MediaGalleryWidget;

/* loaded from: classes2.dex */
public final class i58 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ MediaGalleryWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i58(MediaGalleryWidget mediaGalleryWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = mediaGalleryWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        i58 i58Var = (i58) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        i58Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        i58 i58Var = new i58(this.Y, continuation);
        i58Var.X = ((Boolean) obj).booleanValue();
        return i58Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        k77[] k77VarArr = MediaGalleryWidget.Z;
        this.Y.l0().setRefreshingNext(z);
        return jue.a;
    }
}
