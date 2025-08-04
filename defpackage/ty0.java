package defpackage;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import one.me.calls.ui.ui.settings.CallAdminSettingsScreen;
import one.me.folders.picker.FolderMemberPickerScreen;
import one.me.profile.ProfileScreen;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;

/* loaded from: classes.dex */
public final class ty0 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ty0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = 4;
        jue jueVar = jue.a;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                ((CallAdminSettingsScreen) obj2).getRouter().C();
                break;
            case 1:
                ConstraintLayout constraintLayout = (ConstraintLayout) obj;
                k77[] k77VarArr = ChatTitleIconScreen.D0;
                ChatTitleIconScreen chatTitleIconScreen = (ChatTitleIconScreen) obj2;
                chatTitleIconScreen.getClass();
                k77[] k77VarArr2 = ChatTitleIconScreen.D0;
                int i2 = 3;
                k77 k77Var = k77VarArr2[3];
                nl0 nl0Var = chatTitleIconScreen.y0;
                constraintLayout.addView((TextView) nl0Var.getValue());
                constraintLayout.addView(ChatTitleIconScreen.m0(chatTitleIconScreen));
                constraintLayout.addView(chatTitleIconScreen.n0());
                if (chatTitleIconScreen.p0() == kpd.o) {
                    constraintLayout.addView(ChatTitleIconScreen.l0(chatTitleIconScreen));
                }
                constraintLayout.addView(chatTitleIconScreen.o0());
                bf3 bf3VarP = a06.p(constraintLayout);
                k77 k77Var2 = k77VarArr2[3];
                int id = ((TextView) nl0Var.getValue()).getId();
                k77 k77Var3 = k77VarArr2[2];
                bf3VarP.d(id, 3, ((nea) chatTitleIconScreen.x0.getValue()).getId(), 4);
                hr1.q(16, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, i2, id, i));
                bf3VarP.d(id, 6, 0, 6);
                bf3VarP.d(id, 7, 0, 7);
                int id2 = ChatTitleIconScreen.m0(chatTitleIconScreen).getId();
                k77 k77Var4 = k77VarArr2[3];
                bf3VarP.d(id2, 3, ((TextView) nl0Var.getValue()).getId(), 4);
                float f = 24;
                hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, i2, id2, i));
                bf3VarP.d(id2, 6, 0, 6);
                bf3VarP.d(id2, 7, 0, 7);
                int id3 = chatTitleIconScreen.n0().getId();
                bf3VarP.d(id3, 3, ChatTitleIconScreen.m0(chatTitleIconScreen).getId(), 4);
                hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, i2, id3, i));
                bf3VarP.d(id3, 6, 0, 6);
                bf3VarP.d(id3, 7, 0, 7);
                int id4 = ChatTitleIconScreen.l0(chatTitleIconScreen).getId();
                bf3VarP.d(id4, 3, chatTitleIconScreen.n0().getId(), 4);
                float f2 = 8;
                hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, i2, id4, i));
                bf3VarP.d(id4, 6, 0, 6);
                bf3VarP.d(id4, 7, 0, 7);
                View viewL0 = ChatTitleIconScreen.l0(chatTitleIconScreen).getVisibility() == 0 ? ChatTitleIconScreen.l0(chatTitleIconScreen) : chatTitleIconScreen.n0();
                int id5 = chatTitleIconScreen.o0().getId();
                bf3VarP.d(id5, 3, viewL0.getId(), 4);
                hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, i2, id5, i));
                bf3VarP.d(id5, 6, 0, 6);
                bf3VarP.d(id5, 7, 0, 7);
                bf3VarP.d(id5, 4, 0, 4);
                bf3VarP.g(id5).d.x = 1.0f;
                bf3VarP.a(constraintLayout);
                break;
            case 2:
                lk3 lk3Var = (lk3) obj;
                ((fu2) obj2).T0.f(lk3Var.a, lk3Var.A0);
                break;
            case 3:
                break;
            case 4:
                k77[] k77VarArr3 = FolderMemberPickerScreen.C0;
                FolderMemberPickerScreen folderMemberPickerScreen = (FolderMemberPickerScreen) obj2;
                wq5 wq5Var = (wq5) folderMemberPickerScreen.u0().c;
                k77 k77Var5 = FolderMemberPickerScreen.C0[0];
                String str = (String) folderMemberPickerScreen.A0.a(folderMemberPickerScreen);
                if (!wq5Var.g) {
                    wq5Var.g = true;
                    ou3 ou3Var = wq5Var.f;
                    if (ou3Var != null) {
                        xs7.D(ou3Var, sk9.a.plus(((n3a) ((pae) wq5Var.c.getValue())).b()), ru3.c, new vq5(wq5Var, str, null));
                        break;
                    }
                }
                break;
            case 5:
                if (((Boolean) obj).booleanValue()) {
                    y7a y7aVar = (y7a) obj2;
                    EditText editText = y7aVar.A0;
                    editText.requestFocus();
                    editText.post(new hg9(y7aVar, i, editText));
                    y7aVar.setOnWindowFocusChanged(null);
                    break;
                }
                break;
            case 6:
                try {
                    ((y0c) obj2).d();
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case 7:
                ((xra) obj2).q().h = null;
                break;
            case 8:
                k77[] k77VarArr4 = ksa.K0;
                ((ksa) obj2).r().h = null;
                break;
            case 9:
                ((yv1) obj2).resumeWith(jueVar);
                break;
            case 10:
                k77[] k77VarArr5 = ProfileScreen.H0;
                fgb fgbVarQ0 = ((ProfileScreen) obj2).q0();
                t81 t81VarE = fgbVarQ0.T0.e();
                if (t81VarE != null) {
                    taf.o(fgbVarQ0.F0, t81VarE);
                    break;
                }
                break;
            default:
                ((xi4) obj2).f();
                break;
        }
        return jueVar;
        return jueVar;
    }
}
