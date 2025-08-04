package defpackage;

import android.view.View;
import one.me.stickerspreview.set.StickerSetBottomSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class ztd implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ StickerSetBottomSheet b;

    public /* synthetic */ ztd(StickerSetBottomSheet stickerSetBottomSheet, int i) {
        this.a = i;
        this.b = stickerSetBottomSheet;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        sgc router;
        StickerSetBottomSheet stickerSetBottomSheet = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = StickerSetBottomSheet.E0;
                rr3 parentController = stickerSetBottomSheet.getParentController();
                if (parentController != null && (router = parentController.getRouter()) != null) {
                    router.C();
                    break;
                }
                break;
            default:
                k77[] k77VarArr2 = StickerSetBottomSheet.E0;
                ttd ttdVar = (ttd) stickerSetBottomSheet.w0.getValue();
                hud hudVar = (hud) ttdVar.G0.a.getValue();
                if (hudVar != null) {
                    ttdVar.K0.o1(ttdVar, ttd.L0[3], xs7.D(ttdVar.a, ((n3a) ttdVar.c).b(), ru3.b, new std(hudVar, ttdVar, null)));
                    break;
                }
                break;
        }
    }
}
