package defpackage;

import android.content.Context;
import one.me.calls.ui.ui.pip.PipScreen;
import one.me.chats.picker.PickerChatController;
import one.me.chats.picker.PickerChatsTabWidget;
import one.me.chats.picker.chats.PickerChatsListWidget2;
import one.me.chats.picker.chats.PickerChatsTabWidget2;
import one.me.chats.picker.contacts.PickerContactsListWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.notifications.settings.screens.other.OtherNotificationsSettingsScreen;
import one.me.pinbars.PinBarsWidget;
import one.me.startconversation.channel.PickSubscribersScreen;
import one.me.startconversation.chat.PickChatMembers;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class qga implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ qga(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = OtherNotificationsSettingsScreen.Y;
                return new uga();
            case 1:
                k77[] k77VarArr2 = PickChatMembers.B0;
                return mnc.CREATE_CHAT_MEMBERS_PICKER;
            case 2:
                k77[] k77VarArr3 = PickSubscribersScreen.D0;
                return ipd.a.b();
            case 3:
                k77[] k77VarArr4 = PickerChatController.F0;
                return new u68(null, 15);
            case 4:
                k77[] k77VarArr5 = PickerChatController.F0;
                return Boolean.FALSE;
            case 5:
                return new bhd(false);
            case 6:
                return new bhd(true);
            case 7:
                k77[] k77VarArr6 = PickerChatsListWidget2.G0;
                return Boolean.FALSE;
            case 8:
                k77[] k77VarArr7 = PickerChatsListWidget2.G0;
                tp2 tp2Var = tp2.a;
                return new mta(tp2Var.getAccessor().d(f03.class), tp2Var.getAccessor().d(q2b.class), tp2Var.getAccessor().d(o2b.class));
            case 9:
                k77[] k77VarArr8 = PickerChatsTabWidget.z0;
                t97 t97Var = mqc.a;
                nqc nqcVar = nqc.a;
                return new bta((c5a) tp2.a.getAccessor().c(c5a.class), nqcVar.s(), (g5a) nqcVar.getAccessor().c(g5a.class));
            case 10:
                k77[] k77VarArr9 = PickerChatsTabWidget2.C0;
                t97 t97Var2 = mqc.a;
                nqc nqcVar2 = nqc.a;
                return new ata((c5a) tp2.a.getAccessor().c(c5a.class), nqcVar2.s(), (g5a) nqcVar2.getAccessor().c(g5a.class));
            case 11:
                k77[] k77VarArr10 = PickerContactsListWidget.C0;
                tp2 tp2Var2 = tp2.a;
                return new wta((ok3) tp2Var2.getAccessor().c(ok3.class), tp2Var2.getAccessor().d(pae.class), tp2Var2.getAccessor().d(gsc.class));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr11 = PickerContactsListWidget.C0;
                return new xf0(zf0.a.getAccessor().d(kp3.class), true, null, 46);
            case 13:
                tp2 tp2Var3 = tp2.a;
                r7e r7eVarD = tp2Var3.getAccessor().d(ip.class);
                r7e r7eVarD2 = tp2Var3.getAccessor().d(dhe.class);
                r7e r7eVarD3 = tp2Var3.getAccessor().d(f03.class);
                r7e r7eVarD4 = tp2Var3.getAccessor().d(pae.class);
                r7e r7eVarD5 = tp2Var3.getAccessor().d(Context.class);
                r7e r7eVarD6 = tp2Var3.getAccessor().d(rp8.class);
                tp2Var3.getAccessor().d(bv2.class);
                return new ny(r7eVarD, r7eVarD2, r7eVarD3, r7eVarD4, r7eVarD5, r7eVarD6, tp2Var3.getAccessor().d(zf3.class), tp2Var3.getAccessor().d(w6a.class));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                int i = PinBarsWidget.x0;
                return new rua(null, null, 1);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                int i2 = hva.R0;
                return jueVar;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                int i3 = e87.a;
                return Boolean.valueOf(e87.b(e87.c));
            case LangUtils.HASH_SEED /* 17 */:
                return new f5f(z11.a.getAccessor().d(so1.class));
            case 18:
                k77[] k77VarArr12 = PipScreen.o;
                return oed.a;
            case 19:
                return PmsKey.keys_delegate$lambda$1();
            case 20:
                int i4 = z0b.A0;
                return jueVar;
            case 21:
                return new gu0(i6b.a.d());
            case 22:
                i6b i6bVar = i6b.a;
                return new ntc(i6bVar.getAccessor().d(w6a.class), i6bVar.getAccessor().d(loa.class), i6bVar.d(), i6bVar.getAccessor().d(xzc.class));
            case 23:
                return new kc3(j8a.y, new hge(l8a.W), 3, false);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new c1a(j8a.G0, Integer.valueOf(l8a.p), (Integer) null, Integer.valueOf(phc.c), (Integer) null, 52);
            case 25:
                return new c1a(j8a.N0, Integer.valueOf(l8a.w), Integer.valueOf(j9a.J), Integer.valueOf(phc.D), Integer.valueOf(j9a.F), 32);
            case 26:
                return new c1a(j8a.M0, Integer.valueOf(l8a.v), Integer.valueOf(j9a.J), Integer.valueOf(phc.D), Integer.valueOf(j9a.F), 32);
            case 27:
                return new pq3(j8a.r0, new hge(l8a.V1), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F));
            case 28:
                lg7 lg7VarC = hwf.c();
                lg7VarC.add(new pq3(j8a.Z0, new hge(l8a.C2), Integer.valueOf(phc.A1), (Integer) null, 20));
                lg7VarC.add(new pq3(j8a.Y0, new hge(l8a.B2), Integer.valueOf(phc.n2), (Integer) null, 20));
                lg7VarC.add(new pq3(j8a.a1, new hge(l8a.D2), Integer.valueOf(phc.z1), (Integer) null, 20));
                lg7VarC.add(new pq3(j8a.X0, new hge(l8a.A2), Integer.valueOf(phc.r), (Integer) null, 20));
                return hwf.a(lg7VarC);
            default:
                return new c1a(j8a.I0, Integer.valueOf(l8a.r), (Integer) null, Integer.valueOf(phc.C0), (Integer) null, 52);
        }
    }
}
