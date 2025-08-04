package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import one.me.calls.ui.bottomsheet.ratecall.CallRateBottomSheet;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;
import one.me.calls.ui.ui.incoming.CallIncomingScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.profile.screens.addadmins.AddChatAdminsScreen;
import one.me.profile.screens.addadmins.fromcontacts.AdminsFromContactsScreen;
import one.me.profile.screens.addmembers.AddChatMembersScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.media.attaches.AudioAttachView;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.photoeditor.ActPhotoEditor;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class c6 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        Object value;
        int i = 5;
        qda qdaVar = qda.a;
        jue jueVar = jue.a;
        final int i2 = 0;
        final int i3 = 1;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                int i4 = ActLocalMedias.w1;
                int intExtra = ((ActLocalMedias) obj).getIntent().getIntExtra("act:local_medias:chat_mode", 0);
                mi2.b.getClass();
                try {
                    return mi2.values()[intExtra];
                } catch (Throwable unused) {
                    return mi2.DEFAULT;
                }
            case 1:
                int i5 = ActPhotoEditor.d1;
                return Boolean.valueOf(((ActPhotoEditor) obj).getIntent().getBooleanExtra("photo_editor:regular_sending", true));
            case 2:
                k77[] k77VarArr = AddChatAdminsScreen.B0;
                o8 o8Var = new o8(i);
                long jL0 = ((AddChatAdminsScreen) obj).l0();
                i6b i6bVar = i6b.a;
                return new lj8(o8Var, new h9(jL0, i6bVar.c(), i6bVar.getAccessor().d(o2b.class), i6bVar.d(), i6bVar.getAccessor().d(s2b.class), 0), 4);
            case 3:
                k77[] k77VarArr2 = AddChatMembersScreen.B0;
                int i6 = e87.a;
                if (e87.b(e87.c)) {
                    bm3.p((AddChatMembersScreen) obj);
                }
                return jueVar;
            case 4:
                k77[] k77VarArr3 = AdminsFromContactsScreen.y0;
                k77 k77Var = AdminsFromContactsScreen.y0[0];
                AdminsFromContactsScreen adminsFromContactsScreen = (AdminsFromContactsScreen) obj;
                long jLongValue = ((Number) adminsFromContactsScreen.a.a(adminsFromContactsScreen)).longValue();
                i6b i6bVar2 = i6b.a;
                return new cc(jLongValue, (qb) i6bVar2.getAccessor().c(qb.class), i6bVar2.c(), i6bVar2.f());
            case 5:
                return ((zd) obj).b.getContentResolver();
            case 6:
                dw4 dw4Var = new dw4();
                dw4Var.setCallback(((zj) obj).x0);
                return dw4Var;
            case 7:
                return ((fp) obj).a();
            case 8:
                y52 y52Var = new y52();
                y52Var.e = Collections.singletonMap(1L, 1L);
                dr drVar = (dr) obj;
                i22 i22VarA = ((p72) drVar.Y.getValue()).a(0L, 0L, y52Var.b(), null, null, null);
                i22VarA.l0((di3) drVar.w0.getValue());
                return i22VarA;
            case 9:
                return ((fw) obj).i.k();
            case 10:
                mw mwVar = (mw) obj;
                return new sze((lh6) mwVar.e, (md4) mwVar.d);
            case 11:
                HashMap map = ((AudioAttachView) obj).z0;
                for (Map.Entry entry : map.entrySet()) {
                    ViewGroup viewGroup = (ViewGroup) entry.getKey();
                    int iIntValue = ((Number) entry.getValue()).intValue();
                    viewGroup.setClipToPadding((iIntValue & 1) != 0);
                    viewGroup.setClipChildren((iIntValue & 2) != 0);
                }
                map.clear();
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return r40.a((r40) obj);
            case 13:
                return new u40((v40) obj);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                lu7 lu7Var = on8.y;
                pda pdaVarR = km4.y0.r((xk0) obj);
                lu7Var.getClass();
                return lu7.g(pdaVarR);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                zz0 zz0Var = (zz0) obj;
                View viewT = ek8.t(zz0Var, uob.call_bottom_control_container);
                return viewT == null ? zz0Var : viewT;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr4 = CallBottomPanelWidget.w0;
                CallBottomPanelWidget callBottomPanelWidget = (CallBottomPanelWidget) obj;
                return new u01(new jrf(callBottomPanelWidget, 1), (aj1) callBottomPanelWidget.c.getValue());
            case LangUtils.HASH_SEED /* 17 */:
                return new e11(paf.a((f11) obj));
            case 18:
                l11 l11Var = (l11) obj;
                return new oc0(gq3.b(l11Var.a, n1a.w), dz9.a, l11Var.a, new o8(16), new o8(17));
            case 19:
                udd.s(((p61) obj).A0, "Didn't updated calls adapter after 5 times, too much computing!", null);
                return jueVar;
            case 20:
                final n61 n61Var = (n61) obj;
                fh3 fh3Var = (fh3) n61Var.a;
                return new oc0(gq3.b(fh3Var.getContext(), bnb.ic_call_24), dz9.a, fh3Var.getContext(), new u16() { // from class: m61
                    @Override // defpackage.u16
                    public final Object invoke(Object obj2) {
                        switch (i2) {
                            case 0:
                                km4.y0.r(n61Var.a);
                                return -1;
                            default:
                                km4.y0.r(n61Var.a);
                                return 0;
                        }
                    }
                }, new u16() { // from class: m61
                    @Override // defpackage.u16
                    public final Object invoke(Object obj2) {
                        switch (i3) {
                            case 0:
                                km4.y0.r(n61Var.a);
                                return -1;
                            default:
                                km4.y0.r(n61Var.a);
                                return 0;
                        }
                    }
                });
            case 21:
                return Boolean.valueOf(((kb5) ((jb5) ((e71) obj).b.getValue())).r());
            case 22:
                mk9 mk9Var = CallIncomingScreen.Z;
                return new jrf((CallIncomingScreen) obj, 1);
            case 23:
                idd iddVar = new idd(((f81) obj).a);
                iddVar.c(true);
                iddVar.b(fdd.b);
                k77[] k77VarArr5 = idd.E0;
                iddVar.A0.o1(iddVar, k77VarArr5[4], new float[]{0.9f, 1.1f, 0.9f});
                iddVar.B0.o1(iddVar, k77VarArr5[5], 8000L);
                iddVar.x0.o1(iddVar, k77VarArr5[1], new float[]{0.0f, 0.0f});
                iddVar.z0.o1(iddVar, k77VarArr5[3], 0L);
                iddVar.a(qdaVar);
                return iddVar;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                oj7 oj7Var = new oj7(h1a.g, -16745729, (Context) ((nu7) obj).a);
                float f = 12;
                oj7Var.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                return oj7Var;
            case 25:
                return Long.valueOf(((lqc) ((f03) ((t97) ((ga1) obj).c.b).getValue())).s());
            case 26:
                return sb1.a((sb1) obj);
            case 27:
                k77[] k77VarArr6 = CallRateBottomSheet.M0;
                k77 k77Var2 = k77VarArr6[0];
                CallRateBottomSheet callRateBottomSheet = (CallRateBottomSheet) obj;
                String str = (String) callRateBottomSheet.C0.a(callRateBottomSheet);
                k77 k77Var3 = k77VarArr6[1];
                boolean zBooleanValue = ((Boolean) callRateBottomSheet.D0.a(callRateBottomSheet)).booleanValue();
                k77 k77Var4 = k77VarArr6[2];
                return new qf1(str, zBooleanValue, (List) callRateBottomSheet.E0.a(callRateBottomSheet));
            case 28:
                return Integer.valueOf(zj1.w((zj1) obj));
            default:
                gl1 gl1Var = ((hl1) obj).K0;
                if (gl1Var != null) {
                    k77[] k77VarArr7 = CallTopPanelWidget.o;
                    grd grdVar = ((doc) ((CallTopPanelWidget) ((lhd) gl1Var).b).m0().c.i).Y;
                    do {
                        value = grdVar.getValue();
                    } while (!grdVar.b(value, eoc.a((eoc) value, null, null, true, 3)));
                }
                return jueVar;
        }
    }
}
