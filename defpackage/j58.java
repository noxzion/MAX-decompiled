package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.gallery.MediaGalleryWidget;

/* loaded from: classes2.dex */
public final class j58 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaGalleryWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j58(MediaGalleryWidget mediaGalleryWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = mediaGalleryWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j58 j58Var = (j58) n((x46) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j58Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j58 j58Var = new j58(this.Y, continuation);
        j58Var.X = obj;
        return j58Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        x46 x46Var = (x46) this.X;
        boolean z = x46Var instanceof u46;
        MediaGalleryWidget mediaGalleryWidget = this.Y;
        if (z) {
            k77[] k77VarArr = MediaGalleryWidget.Z;
            mediaGalleryWidget.l0().x0(0);
            m66.r(mediaGalleryWidget.n0(), true, 2);
        } else if (x46Var instanceof w46) {
            k77[] k77VarArr2 = MediaGalleryWidget.Z;
            m66 m66VarN0 = mediaGalleryWidget.n0();
            qwc qwcVar = ((w46) x46Var).a;
            m66VarN0.getClass();
            m66VarN0.u(qwcVar.a, true);
        } else {
            if (!(x46Var instanceof v46)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr3 = MediaGalleryWidget.Z;
            m66 m66VarN02 = mediaGalleryWidget.n0();
            o46 o46Var = ((v46) x46Var).a;
            m66VarN02.getClass();
            udd.q("m66", "selectAlbum " + o46Var);
            ((bd) m66VarN02.N0.getValue()).f("MEDIA_SEND_ALBUM_CHANGED");
            grd grdVar = m66VarN02.F0;
            o46 o46Var2 = (o46) grdVar.getValue();
            if (!hhd.f(o46Var2, o46Var)) {
                try {
                    g37 g37Var = m66VarN02.L0;
                    if (g37Var != null) {
                        g37Var.cancel(null);
                    }
                    qod qodVar = m66VarN02.M0;
                    if (qodVar != null) {
                        qodVar.cancel((CancellationException) null);
                    }
                } catch (Throwable unused) {
                }
                m66VarN02.D0.m(null, Boolean.FALSE);
                grdVar.m(null, o46Var);
                m66VarN02.A0.m(null, hw4.a);
                m66VarN02.M0 = taf.n(m66VarN02, m66VarN02.o, null, new h66(o46Var2, m66VarN02, o46Var, null), 2);
            }
        }
        return jue.a;
    }
}
