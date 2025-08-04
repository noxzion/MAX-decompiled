package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.sdk.gallery.MediaGalleryWidget;

/* loaded from: classes2.dex */
public final class g58 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaGalleryWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g58(MediaGalleryWidget mediaGalleryWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = mediaGalleryWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        g58 g58Var = (g58) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g58Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g58 g58Var = new g58(this.Y, continuation);
        g58Var.X = obj;
        return g58Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        list.size();
        k77[] k77VarArr = MediaGalleryWidget.Z;
        MediaGalleryWidget mediaGalleryWidget = this.Y;
        mediaGalleryWidget.l0().setVisibility(list.isEmpty() ^ true ? 0 : 8);
        ((c46) mediaGalleryWidget.o.getValue()).E(list);
        mediaGalleryWidget.m0().X.m(null, Integer.valueOf(list.size()));
        return jue.a;
    }
}
