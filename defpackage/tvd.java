package defpackage;

import java.util.concurrent.CancellationException;
import one.me.stickerssearch.StickersSearchScreen;

/* loaded from: classes2.dex */
public final class tvd implements oaa {
    public final /* synthetic */ StickersSearchScreen a;

    public tvd(StickersSearchScreen stickersSearchScreen) {
        this.a = stickersSearchScreen;
    }

    @Override // defpackage.oaa
    public final void I(CharSequence charSequence) {
        k77[] k77VarArr = StickersSearchScreen.y0;
        cwd cwdVarM0 = this.a.m0();
        if (hhd.f(charSequence, ((xvd) cwdVarM0.A0.get()).a)) {
            return;
        }
        qod qodVar = cwdVarM0.C0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        grd grdVar = cwdVarM0.Z;
        grdVar.m(null, new xrc(1, ((xrc) grdVar.getValue()).b));
        cwdVarM0.y0.setValue(charSequence != null ? charSequence.toString() : null);
    }

    @Override // defpackage.oaa
    public final void p() {
        this.a.getRouter().C();
    }
}
