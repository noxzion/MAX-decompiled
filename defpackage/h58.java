package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.gallery.MediaGalleryWidget;

/* loaded from: classes2.dex */
public final class h58 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaGalleryWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h58(MediaGalleryWidget mediaGalleryWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = mediaGalleryWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        h58 h58Var = (h58) n((t46) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        h58Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        h58 h58Var = new h58(this.Y, continuation);
        h58Var.X = obj;
        return h58Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        t46 t46Var = (t46) this.X;
        if (!(t46Var instanceof r46)) {
            if (!(t46Var instanceof s46)) {
                throw new NoWhenBranchMatchedException();
            }
            MediaGalleryWidget mediaGalleryWidget = this.Y;
            ((qna) mediaGalleryWidget.a.getValue()).g(new jrf(mediaGalleryWidget, 1));
        }
        return jue.a;
    }
}
