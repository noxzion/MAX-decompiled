package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.chatscreen.mediabar.permission.MediaBarPermissionWidget;
import one.me.sdk.gallery.MediaGalleryWidget;

/* loaded from: classes.dex */
public final class z08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z08 z08Var = (z08) n((p3b) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        z08 z08Var = new z08(continuation, this.Y);
        z08Var.X = obj;
        return z08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int iOrdinal = ((p3b) this.X).ordinal();
        MediaBarWidget mediaBarWidget = this.Y;
        if (iOrdinal == 0) {
            k77[] k77VarArr = MediaBarWidget.h1;
            ax2 ax2VarX0 = mediaBarWidget.x0();
            if (!hhd.f(ax2VarX0.b(), "media_gallery_widget")) {
                vgc vgcVar = new vgc(new MediaGalleryWidget(mediaBarWidget.a, null, 2, null), null, null, null, false, -1);
                vgcVar.d("media_gallery_widget");
                ax2VarX0.a.R(vgcVar);
            }
            mediaBarWidget.z0().setVisibility(0);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr2 = MediaBarWidget.h1;
            ax2 ax2VarX02 = mediaBarWidget.x0();
            if (!hhd.f(ax2VarX02.b(), "permissions_widget")) {
                vgc vgcVar2 = new vgc(new MediaBarPermissionWidget(), null, null, null, false, -1);
                vgcVar2.d("permissions_widget");
                ax2VarX02.a.R(vgcVar2);
            }
            mediaBarWidget.z0().setVisibility(8);
        }
        return jue.a;
    }
}
