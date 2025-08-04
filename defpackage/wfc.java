package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.text.Editable;
import android.view.View;
import one.me.devmenu.server.ServerHostBottomSheet;
import one.me.login.inputphone.InputPhoneScreen;
import one.me.login.welcome.WelcomeScreen;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;
import one.me.settings.SettingsAvatarBottomSheet;
import one.me.stickerssettings.stickersscreen.StickersScreen;
import one.me.webapp.rootscreen.WebAppRootScreen;
import org.apache.http.protocol.HTTP;
import ru.ok.messages.settings.FrgBaseSettings;
import ru.ok.messages.stickers.widgets.StickerView;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class wfc implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wfc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                agc agcVar = ((dgc) obj).P0;
                if (agcVar != null) {
                    agcVar.b();
                    break;
                }
                break;
            case 1:
                ewc ewcVar = (ewc) obj;
                p46 p46Var = ewcVar.M0;
                if (p46Var != null) {
                    sic sicVar = ewcVar.J0;
                    sicVar.getClass();
                    k77[] k77VarArr = SelectAlbumWidget.Y;
                    qvc qvcVarN0 = ((SelectAlbumWidget) sicVar.b).n0();
                    grd grdVar = qvcVarN0.Y;
                    o46 o46Var = p46Var.a;
                    grdVar.setValue(o46Var);
                    taf.o(qvcVarN0.o, new gvc(o46Var));
                    taf.o(qvcVarN0.X, new dvc());
                    break;
                }
                break;
            case 2:
                k77[] k77VarArr2 = ServerHostBottomSheet.K0;
                ServerHostBottomSheet serverHostBottomSheet = (ServerHostBottomSheet) obj;
                serverHostBottomSheet.getClass();
                CharSequence text = ((mda) serverHostBottomSheet.I0.T0(serverHostBottomSheet, ServerHostBottomSheet.K0[3])).getText();
                if (!(text == null || text.length() == 0)) {
                    kk6 kk6Var = (kk6) serverHostBottomSheet.C0.getValue();
                    String string = text.toString();
                    SharedPreferences.Editor editorEdit = kk6Var.Y.edit();
                    editorEdit.putString("Custom", string);
                    editorEdit.apply();
                    kk6Var.s(string);
                    break;
                }
                break;
            case 3:
                g4d g4dVar = (g4d) obj;
                FrgBaseSettings frgBaseSettings = g4dVar.R0;
                if (frgBaseSettings != null) {
                    frgBaseSettings.u1(g4dVar.Q0.a);
                    break;
                }
                break;
            case 4:
                k77[] k77VarArr3 = SettingsAvatarBottomSheet.G0;
                k77 k77Var = k77VarArr3[4];
                SettingsAvatarBottomSheet settingsAvatarBottomSheet = (SettingsAvatarBottomSheet) obj;
                jr jrVar = settingsAvatarBottomSheet.F0;
                if (!((Boolean) jrVar.a(settingsAvatarBottomSheet)).booleanValue()) {
                    k77 k77Var2 = k77VarArr3[4];
                    jrVar.b(settingsAvatarBottomSheet, Boolean.TRUE);
                    settingsAvatarBottomSheet.getTargetController();
                }
                settingsAvatarBottomSheet.r0(true);
                break;
            case 5:
                Editable text2 = ((rdd) obj).L0.getText();
                if (text2 != null) {
                    text2.clear();
                    break;
                }
                break;
            case 6:
                int i = StickerView.B0;
                ((StickerView) obj).getClass();
                break;
            case 7:
                k77[] k77VarArr4 = StickersScreen.z0;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                StickersScreen stickersScreen = (StickersScreen) obj;
                wxd wxdVar = (wxd) stickersScreen.n0().D0.a.getValue();
                intent.putExtra("android.intent.extra.TEXT", wxdVar != null ? wxdVar.c : null);
                intent.setType(HTTP.PLAIN_TEXT_TYPE);
                vgc vgcVar = (vgc) o23.f0(stickersScreen.getRouter().e());
                vwd.c.Z1(intent, vgcVar != null ? vgcVar.b : null);
                break;
            case 8:
                k77[] k77VarArr5 = SuggestionsWidget.F0;
                ((SuggestionsWidget) obj).B0();
                break;
            case 9:
                ((gea) ((jea) obj)).b.invoke(view);
                break;
            case 10:
                ((hea) obj).e.invoke(view);
                break;
            case 11:
                ((jme) obj).dismiss();
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                m3f m3fVar = (m3f) obj;
                rz rzVar = m3fVar.Y;
                Long l = m3fVar.Z;
                if (rzVar != null && l != null) {
                    long jLongValue = l.longValue();
                    i26 i26Var = m3fVar.o;
                    if (i26Var != null) {
                        i26Var.invoke(rzVar, Long.valueOf(jLongValue));
                        break;
                    }
                }
                break;
            case 13:
                k77[] k77VarArr6 = WebAppRootScreen.K0;
                kmf kmfVarY0 = ((WebAppRootScreen) obj).y0();
                kmfVarY0.getClass();
                kmfVarY0.F0.o1(kmfVarY0, kmf.V0[0], taf.n(kmfVarY0, null, ru3.b, new cmf(kmfVarY0, null), 1));
                break;
            default:
                sz6 sz6Var = (sz6) ((WelcomeScreen) obj).X.getValue();
                sz6Var.getClass();
                sz6Var.a(n06.f(new InputPhoneScreen(), null, null), "InputPhoneScreen");
                break;
        }
    }

    public /* synthetic */ wfc(SettingsAvatarBottomSheet settingsAvatarBottomSheet, int i) {
        this.a = 4;
        this.b = settingsAvatarBottomSheet;
    }
}
