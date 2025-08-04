package defpackage;

import one.me.dialogs.share.media.ChatMediaDownloadBottomSheet;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.webapp.rootscreen.WebAppRootScreen;

/* loaded from: classes.dex */
public final class lb2 extends x9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ BaseBottomSheetWidget d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb2(BaseBottomSheetWidget baseBottomSheetWidget, int i) {
        super(baseBottomSheetWidget, 1);
        this.c = i;
        this.d = baseBottomSheetWidget;
    }

    @Override // defpackage.x9, defpackage.t0b
    public int a() {
        switch (this.c) {
            case 1:
                k77[] k77VarArr = WebAppRootScreen.K0;
                if (((WebAppRootScreen) this.d).A0()) {
                    return 0;
                }
                return c();
            default:
                return super.a();
        }
    }

    @Override // defpackage.t0b
    public int b() {
        switch (this.c) {
            case 1:
                return 2;
            default:
                return super.b();
        }
    }

    @Override // defpackage.x9, defpackage.t0b
    public int c() {
        switch (this.c) {
            case 1:
                k77[] k77VarArr = WebAppRootScreen.K0;
                if (!((WebAppRootScreen) this.d).A0()) {
                    break;
                }
                break;
        }
        return super.c();
    }

    @Override // defpackage.x9, defpackage.t0b
    public void k() {
        switch (this.c) {
            case 0:
                k77[] k77VarArr = ChatMediaDownloadBottomSheet.I0;
                ChatMediaDownloadBottomSheet chatMediaDownloadBottomSheet = (ChatMediaDownloadBottomSheet) this.d;
                ez3.N(new ck5(wx3.e(((zb2) chatMediaDownloadBottomSheet.C0.getValue()).z0, chatMediaDownloadBottomSheet.getViewLifecycleOwner().R(), ob7.X), new kb2(null, chatMediaDownloadBottomSheet), 5), chatMediaDownloadBottomSheet.getViewLifecycleScope());
                break;
            default:
                super.k();
                break;
        }
    }

    @Override // defpackage.x9, defpackage.t0b
    public boolean n(float f, float f2) {
        switch (this.c) {
            case 1:
                k77[] k77VarArr = WebAppRootScreen.K0;
                WebAppRootScreen webAppRootScreen = (WebAppRootScreen) this.d;
                return !webAppRootScreen.A0() && webAppRootScreen.z0().b;
            default:
                return super.n(f, f2);
        }
    }
}
