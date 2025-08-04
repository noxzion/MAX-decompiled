package defpackage;

import kotlin.NoWhenBranchMatchedException;
import one.me.chatscreen.videomsg.VideoMessageWidget;
import one.me.sdk.arch.Widget;
import one.me.settings.privacy.ui.SettingMediaScreen;
import one.me.settings.privacy.ui.SettingsPrivacyScreen;
import one.me.settings.privacy.ui.blacklist.SettingsBlacklistScreen;
import one.me.settings.privacy.ui.onboarding.SafeModeOnboardingScreen;
import one.me.sharedata.ShareDataPickerScreen;
import one.me.stickerspreview.StickerPreviewScreen;
import one.me.stickerssettings.stickersscreen.StickersScreen;
import one.me.stickersshowcase.StickersShowcaseScreen;
import one.me.webapp.settings.WebAppSettingsScreen;
import one.me.webapp.settings.WebAppsSettingScreen;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class ljc implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ljc() {
        this.a = 9;
        this.b = jm3.b;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        long j;
        jue jueVar = jue.a;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                int i = SafeModeOnboardingScreen.c;
                ex9 onBackPressedDispatcher = ((SafeModeOnboardingScreen) obj2).getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                }
                return jueVar;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                StringBuilder sb = new StringBuilder();
                uyc uycVar = (uyc) obj2;
                sb.append(uycVar.f[iIntValue]);
                sb.append(": ");
                sb.append(uycVar.g[iIntValue].a());
                return sb.toString();
            case 2:
                k77[] k77VarArr = SettingMediaScreen.Y;
                ((SettingMediaScreen) obj2).getRouter().C();
                return jueVar;
            case 3:
                k77[] k77VarArr2 = SettingsBlacklistScreen.Z;
                ((SettingsBlacklistScreen) obj2).getRouter().C();
                return jueVar;
            case 4:
                k77[] k77VarArr3 = SettingsPrivacyScreen.Z;
                ((SettingsPrivacyScreen) obj2).getRouter().C();
                return jueVar;
            case 5:
                k77[] k77VarArr4 = ShareDataPickerScreen.H0;
                ex9 onBackPressedDispatcher2 = ((ShareDataPickerScreen) obj2).getOnBackPressedDispatcher();
                if (onBackPressedDispatcher2 != null) {
                    onBackPressedDispatcher2.d();
                }
                return jueVar;
            case 6:
                k77[] k77VarArr5 = StickerPreviewScreen.E0;
                ((StickerPreviewScreen) obj2).getRouter().C();
                return jueVar;
            case 7:
                k77[] k77VarArr6 = StickersScreen.z0;
                ((StickersScreen) obj2).getRouter().C();
                return jueVar;
            case 8:
                k77[] k77VarArr7 = StickersShowcaseScreen.z0;
                ((StickersShowcaseScreen) obj2).getRouter().C();
                return jueVar;
            case 9:
                return Boolean.valueOf(((km3) obj).b == ((jm3) obj2));
            case 10:
                if (!((bh2) obj).a.y0.contains(tj3.BOT)) {
                    ((kd8) obj2).getClass();
                }
                return true;
            case 11:
                ym8 ym8Var = (ym8) obj;
                int i2 = rze.$EnumSwitchMapping$0[((sze) obj2).b.ordinal()];
                if (i2 == 1) {
                    j = ym8Var.b;
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    nd4 nd4Var = ym8Var.H0;
                    j = nd4Var != null ? nd4Var.a : 0L;
                }
                return Long.valueOf(j);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                j3b j3bVar = (j3b) obj;
                k77[] k77VarArr8 = VideoMessageWidget.y0;
                ((r6f) ((VideoMessageWidget) obj2).m0()).F0.m(null, Boolean.valueOf(j3bVar == j3b.b));
                return jueVar;
            case 13:
                k77[] k77VarArr9 = WebAppSettingsScreen.w0;
                ((WebAppSettingsScreen) obj2).getRouter().C();
                return jueVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr10 = WebAppsSettingScreen.X;
                ((WebAppsSettingScreen) obj2).getRouter().C();
                return jueVar;
            default:
                return Widget.binding$lambda$8((s16) obj2, obj);
        }
    }

    public /* synthetic */ ljc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
