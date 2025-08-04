package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.play.core.install.InstallException;
import java.util.ArrayList;
import java.util.List;
import one.me.android.join.JoinChatWidget;
import one.me.appupdate.forceupdate.ForceUpdateScreen;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.chatscreen.mediabar.partialmediaaccess.PartialMediaAccessWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;
import one.me.inviteactions.invitebyqr.InviteByQrBottomSheet;
import one.me.login.inputphone.InputPhoneScreen;
import one.me.mediapicker.permissions.MediaPickerPermissionWidget;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;
import one.me.notifications.settings.NotificationsSettingsScreen;
import one.me.profile.ProfileScreen;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.gallery.view.NumericCheckButton;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.settings.privacy.ui.ForgotPinCodeDialog;
import one.me.startconversation.chat.PickChatMembers;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.media.attaches.MessageAttachmentsLayout;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.FrgLocalGif;
import ru.ok.messages.media.mediabar.MediaBarPreviewLayout;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class eu5 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eu5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        n6g n6gVarN;
        h56 h56Var;
        rwc rwcVar;
        int i = 2;
        int i2 = 8;
        ru3 ru3Var = ru3.b;
        int iU = 0;
        int i3 = 0;
        z = false;
        boolean z = false;
        z = false;
        boolean z2 = false;
        iU = 0;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                int i4 = ForceUpdateScreen.o;
                ForceUpdateScreen forceUpdateScreen = (ForceUpdateScreen) obj;
                Activity activity = forceUpdateScreen.getActivity();
                if (activity != null) {
                    yp ypVar = (yp) forceUpdateScreen.b;
                    ypVar.getClass();
                    if (!((fb6) ((ezd) y0f.a.getAccessor().c(ezd.class))).a()) {
                        vp.a.getClass();
                        ek8.G(activity, up.b);
                        return;
                    }
                    y3g y3gVar = ypVar.b;
                    String packageName = y3gVar.b.getPackageName();
                    o15 o15Var = y5g.e;
                    y5g y5gVar = y3gVar.a;
                    r6g r6gVar = y5gVar.a;
                    if (r6gVar == null) {
                        Object[] objArr = {-9};
                        if (Log.isLoggable("PlayCore", 6)) {
                            o15.c(o15Var.a, "onError(%d)", objArr);
                        } else {
                            o15Var.getClass();
                        }
                        n6gVarN = gwf.n(new InstallException(-9));
                    } else {
                        o15Var.b("requestUpdateInfo(%s)", packageName);
                        vde vdeVar = new vde();
                        r6gVar.a().post(new d5g(r6gVar, vdeVar, vdeVar, new d5g(y5gVar, vdeVar, packageName, vdeVar)));
                        n6gVarN = vdeVar.a;
                    }
                    xp xpVar = new xp(iU, new wp(activity, iU));
                    n6gVarN.getClass();
                    c27 c27Var = cee.a;
                    n6gVarN.d(c27Var, xpVar);
                    n6gVarN.c(c27Var, new rgc(i, activity));
                    return;
                }
                return;
            case 1:
                int i5 = ForgotPinCodeDialog.C0;
                ForgotPinCodeDialog forgotPinCodeDialog = (ForgotPinCodeDialog) obj;
                forgotPinCodeDialog.getClass();
                k77 k77Var = BottomSheetWidget.B0[0];
                forgotPinCodeDialog.z0.b(forgotPinCodeDialog, Boolean.FALSE);
                bk bkVar = new bk(10, forgotPinCodeDialog);
                vqc vqcVar = (vqc) ((xzc) y8d.a.getAccessor().d(xzc.class).getValue());
                vqcVar.getClass();
                e07.F(forgotPinCodeDialog, vqcVar.q(PmsKey.f112supportaccount, "max.ru/support"), bkVar);
                return;
            case 2:
                ((FrgLocalGif) obj).b();
                return;
            case 3:
                m56 m56Var = (m56) obj;
                int iH = m56Var.h();
                m66 m66Var = m56Var.J0;
                if (m66Var.b.a) {
                    iH--;
                }
                if (iH >= 0 && (h56Var = (h56) o23.Y(iH, (List) m66Var.A0.getValue())) != null) {
                    iU = m66Var.u(h56Var.c, true);
                    h56Var.h = iU;
                }
                NumericCheckButton numericCheckButton = m56Var.K0;
                if (numericCheckButton != null) {
                    numericCheckButton.setNumber(iU);
                    return;
                }
                return;
            case 4:
                k77[] k77VarArr = InputPhoneScreen.I0;
                InputPhoneScreen inputPhoneScreen = (InputPhoneScreen) obj;
                ly6 ly6VarP0 = inputPhoneScreen.p0();
                ly6VarP0.y0.o1(ly6VarP0, ly6.F0[0], (qod) ly6VarP0.b.a(ly6VarP0.a, ((n3a) ((pae) ly6VarP0.o.getValue())).b(), ru3Var, new dy6(inputPhoneScreen.o0().getCode(), inputPhoneScreen.o0().getPhoneWithoutCode(), ly6VarP0, null)));
                AppCompatTextView appCompatTextView = inputPhoneScreen.B0;
                if (appCompatTextView != null && appCompatTextView.getVisibility() == 0) {
                    z2 = true;
                }
                OneMeButton oneMeButtonN0 = inputPhoneScreen.n0();
                oneMeButtonN0.setProgressEnabled(!z2);
                oneMeButtonN0.setClickable(z2);
                return;
            case 5:
                k77[] k77VarArr2 = InviteByPhoneScreen.F0;
                InviteByPhoneScreen inviteByPhoneScreen = (InviteByPhoneScreen) obj;
                r17 r17VarO0 = inviteByPhoneScreen.o0();
                r17VarO0.A0.o1(r17VarO0, r17.F0[0], (qod) r17VarO0.b.a(r17VarO0.a, ((n3a) ((pae) r17VarO0.Y.getValue())).b(), ru3Var, new o17(r17VarO0, inviteByPhoneScreen.n0().getCode(), inviteByPhoneScreen.n0().getPhoneWithoutCode(), null)));
                AppCompatTextView appCompatTextView2 = inviteByPhoneScreen.z0;
                if (appCompatTextView2 != null && appCompatTextView2.getVisibility() == 0) {
                    z = true;
                }
                OneMeButton oneMeButtonM0 = inviteByPhoneScreen.m0();
                oneMeButtonM0.setProgressEnabled(!z);
                oneMeButtonM0.setClickable(z);
                return;
            case 6:
                k77[] k77VarArr3 = InviteByQrBottomSheet.I0;
                InviteByQrBottomSheet inviteByQrBottomSheet = (InviteByQrBottomSheet) obj;
                inviteByQrBottomSheet.getClass();
                k77[] k77VarArr4 = InviteByQrBottomSheet.I0;
                k77 k77Var2 = k77VarArr4[3];
                e3 e3Var = inviteByQrBottomSheet.H0;
                g37 g37Var = (g37) e3Var.T0(inviteByQrBottomSheet, k77Var2);
                if (g37Var == null || !g37Var.isActive()) {
                    e3Var.o1(inviteByQrBottomSheet, k77VarArr4[3], xs7.E(inviteByQrBottomSheet.getViewLifecycleScope(), null, ru3Var, new t17(inviteByQrBottomSheet, null), 1));
                    return;
                }
                return;
            case 7:
                k77[] k77VarArr5 = JoinChatWidget.B0;
                JoinChatWidget joinChatWidget = (JoinChatWidget) obj;
                joinChatWidget.r0(true);
                if (!(joinChatWidget.requireActivity() instanceof efc)) {
                    joinChatWidget.requireActivity().finish();
                    return;
                } else {
                    joinChatWidget.getRouter().C();
                    return;
                }
            case 8:
                ((ga7) obj).L0.setChecked(!r12.isChecked());
                return;
            case 9:
                ((MaterialDatePicker) obj).m1();
                throw null;
            case 10:
                oz7 oz7Var = (oz7) obj;
                nz7 nz7Var = oz7Var.K0;
                if (nz7Var == null || (rwcVar = oz7Var.P0) == null) {
                    return;
                }
                y66 y66Var = (y66) oz7Var.Q0.getHierarchy();
                if (y66Var != null) {
                    pgc pgcVar = y66Var.c;
                }
                int iH2 = oz7Var.h();
                lz7 lz7Var = ((MediaBarPreviewLayout) nz7Var).X0;
                if (lz7Var == null) {
                    return;
                }
                ActLocalMedias actLocalMedias = (ActLocalMedias) lz7Var;
                if (!hhd.f(actLocalMedias.c1.X, "SELECTED_MEDIA_ALBUM")) {
                    return;
                }
                while (true) {
                    ArrayList arrayList = actLocalMedias.Z0;
                    if (i3 >= arrayList.size()) {
                        return;
                    }
                    if (((tk7) arrayList.get(i3)).b == rwcVar.a.b) {
                        actLocalMedias.g1.e(i3, true);
                        actLocalMedias.j1.x(iH2);
                        return;
                    }
                    i3++;
                }
                break;
            case 11:
                k77[] k77VarArr6 = MediaBarWidget.h1;
                taf.o(((MediaBarWidget) obj).t0().o, u46.a);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr7 = MediaPickerPermissionWidget.o;
                MediaPickerPermissionWidget mediaPickerPermissionWidget = (MediaPickerPermissionWidget) obj;
                boolean zB = ((qna) mediaPickerPermissionWidget.c.getValue()).b(qna.l);
                t97 t97Var = mediaPickerPermissionWidget.c;
                if (zB) {
                    ((qna) t97Var.getValue()).f(new jrf(mediaPickerPermissionWidget, 1), qna.m, 157);
                    return;
                } else {
                    ((qna) t97Var.getValue()).f(new jrf(mediaPickerPermissionWidget, 1), qna.n, 162);
                    return;
                }
            case 13:
                sf8 sf8Var = (sf8) obj;
                int i6 = sf8Var.a;
                za6 za6Var = (za6) sf8Var.c;
                za6Var.getClass();
                k77[] k77VarArr8 = ChatMediaViewerScreen.O0;
                ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) za6Var.a;
                chatMediaViewerScreen.getClass();
                int iT = hr1.t(i6);
                if (iT == 1 || iT == 2) {
                    if (chatMediaViewerScreen.z0().a()) {
                        chatMediaViewerScreen.z0().pause();
                        return;
                    } else {
                        chatMediaViewerScreen.z0().play();
                        return;
                    }
                }
                if (iT != 4) {
                    return;
                }
                sf8 sf8Var2 = chatMediaViewerScreen.E0;
                if (sf8Var2 != null) {
                    sf8Var2.b(4);
                }
                ah2 ah2VarB0 = chatMediaViewerScreen.B0();
                k68 k68VarX = ah2VarB0.x();
                if (k68VarX instanceof b68) {
                    taf.o(ah2VarB0.R0, new f05((b68) k68VarX));
                    return;
                } else {
                    if (k68VarX instanceof i68) {
                        i68 i68Var = (i68) k68VarX;
                        ah2VarB0.v(i68Var.a, i68Var.X);
                        return;
                    }
                    return;
                }
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ((MessageAttachmentsLayout) obj).a.L(0);
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                k77[] k77VarArr9 = MessageContextMenuBottomSheet.d1;
                ((MessageContextMenuBottomSheet) obj).r0(true);
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                uq8 uq8Var = (uq8) obj;
                tq8 tq8Var = uq8Var.Y;
                if (tq8Var == null) {
                    return;
                }
                mq8 mq8Var = tq8Var.e;
                if (mq8Var == null || tq8Var.d != null) {
                    i26 i26Var = uq8Var.o;
                    if (i26Var != null) {
                        i26Var.invoke(Long.valueOf(tq8Var.a), Long.valueOf(tq8Var.b));
                        return;
                    }
                    return;
                }
                u16 u16Var = uq8Var.X;
                if (u16Var != null) {
                    u16Var.invoke(mq8Var);
                    return;
                }
                return;
            case LangUtils.HASH_SEED /* 17 */:
                ((bf9) obj).o(new ai0(18));
                return;
            case 18:
                k77[] k77VarArr10 = NotificationsSettingsScreen.z0;
                cr9 cr9VarL0 = ((NotificationsSettingsScreen) obj).l0();
                cr9VarL0.D0.o1(cr9VarL0, cr9.G0[0], xs7.D(cr9VarL0.a, ((n3a) ((pae) cr9VarL0.X.getValue())).b(), ru3Var, new br9(cr9VarL0, null)));
                return;
            case 19:
                ArrayList arrayList2 = new ArrayList();
                f1a f1aVar = (f1a) obj;
                ec9 ec9Var = f1aVar.x0;
                Object[] objArr2 = ec9Var.a;
                int i7 = ec9Var.b;
                for (int i8 = 0; i8 < i7; i8++) {
                    arrayList2.add(f1a.c((c1a) objArr2[i8]));
                }
                ec9 ec9Var2 = f1aVar.y0;
                Object[] objArr3 = ec9Var2.a;
                int i9 = ec9Var2.b;
                for (int i10 = 0; i10 < i9; i10++) {
                    arrayList2.add(f1a.c((c1a) objArr3[i10]));
                }
                rgd rgdVar = new rgd(f1aVar.getContext(), f1aVar.getCustomTheme() != null, arrayList2, new e98(i2, f1aVar));
                Rect rect = f1aVar.z0;
                view.getGlobalVisibleRect(rect);
                rgdVar.showAtLocation(view, 8388661, jjd.o(f1aVar.getContext()) - rect.right, me4.c(8, dh4.c().getDisplayMetrics().density, rect.bottom));
                return;
            case 20:
                ((k40) obj).d(jba.X);
                return;
            case 21:
                PopupWindow popupWindow = (PopupWindow) obj;
                if (popupWindow != null) {
                    popupWindow.showAsDropDown(view);
                    return;
                }
                return;
            case 22:
                PartialMediaAccessWidget partialMediaAccessWidget = (PartialMediaAccessWidget) obj;
                ((qna) partialMediaAccessWidget.a.getValue()).f(new jrf(partialMediaAccessWidget, 1), qna.m, 157);
                return;
            case 23:
                ska skaVar = (ska) obj;
                EditText editText = skaVar.f;
                if (editText == null) {
                    return;
                }
                int selectionEnd = editText.getSelectionEnd();
                EditText editText2 = skaVar.f;
                if (editText2 == null || !(editText2.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    skaVar.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    skaVar.f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    skaVar.f.setSelection(selectionEnd);
                }
                skaVar.q();
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                k77[] k77VarArr11 = PickChatMembers.B0;
                mpd.c.P1().b(":chat/add-icon?ids=".concat(o23.c0((Iterable) ((PickChatMembers) obj).u0().Z.a.getValue(), ",", null, null, null, 62)), null);
                return;
            case 25:
                z0b z0bVar = (z0b) obj;
                t0b t0bVar = z0bVar.a;
                if (t0bVar == null || !t0bVar.j()) {
                    return;
                }
                z0bVar.j(true);
                return;
            case 26:
                k77[] k77VarArr12 = ProfileChangeLinkScreen.z0;
                ProfileChangeLinkScreen profileChangeLinkScreen = (ProfileChangeLinkScreen) obj;
                View view2 = profileChangeLinkScreen.getView();
                if (view2 != null) {
                    view2.clearFocus();
                }
                bm3.p(profileChangeLinkScreen);
                pz1 pz1VarO0 = profileChangeLinkScreen.o0();
                pz1VarO0.x0.o1(pz1VarO0, pz1.y0[0], xs7.E(pz1VarO0.a, null, null, new oz1(pz1VarO0, null), 3));
                return;
            case 27:
                q7b q7bVarN0 = ((ProfileEditAdminPermissionsWidget) ((w6b) ((mr5) obj).Y)).n0();
                q7bVarN0.G0.o1(q7bVarN0, q7b.J0[0], xs7.D(q7bVarN0.a, ((n3a) q7bVarN0.u()).a(), ru3Var, new h7b(q7bVarN0, null)));
                return;
            case 28:
                k77[] k77VarArr13 = ProfileEditAdminPermissionsWidget.B0;
                ((ProfileEditAdminPermissionsWidget) obj).n0().r();
                return;
            default:
                k77[] k77VarArr14 = ProfileScreen.H0;
                ProfileScreen profileScreen = (ProfileScreen) obj;
                hhd.q(profileScreen.getContext(), profileScreen.q0().r());
                return;
        }
    }
}
