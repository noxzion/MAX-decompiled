package defpackage;

import android.database.Cursor;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatController;
import one.me.chats.picker.PickerChatsListWidget;
import one.me.chats.picker.chats.PickerChatsListWidget2;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.mediapicker.MediaPickerScreen;
import one.me.members.list.MembersListWidget;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;
import one.me.messages.settings.MessagesSettingsScreen;
import one.me.pinbars.PinBarsWidget;
import one.me.profile.screens.invite.ProfileInviteScreen;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.arch.Widget;
import one.me.startconversation.chat.PickChatMembers;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class e98 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e98(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) throws Throwable {
        boolean z;
        boolean z2;
        xxa xxaVar;
        tt6 tt6Var;
        yr8 yr8Var;
        yyb yybVar;
        pec pecVar;
        int iO;
        int iO2;
        int iO3;
        int iO4;
        int iO5;
        int iO6;
        int iO7;
        int iO8;
        int iO9;
        int iO10;
        int iO11;
        int iO12;
        int iO13;
        String string;
        int i;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        String string2;
        int i4;
        String string3;
        int i5;
        int i6;
        byte[] blob;
        int i7;
        Long lValueOf;
        int i8;
        Boolean boolValueOf;
        int i9 = 20;
        jue jueVar = jue.a;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MediaPickerScreen.F0;
                ((MediaPickerScreen) obj2).getRouter().C();
                return jueVar;
            case 1:
                return Boolean.valueOf(((qi8) ((si8) obj2)).a.contains(Long.valueOf(((ei8) obj).a)));
            case 2:
                return Boolean.valueOf(((Collection) obj2).contains(Long.valueOf(((ei8) obj).a)));
            case 3:
                MembersListWidget membersListWidget = (MembersListWidget) obj2;
                int iIntValue = ((Integer) obj).intValue() - membersListWidget.y0.j();
                cpf cpfVar = membersListWidget.x0;
                if (cpfVar.j() < iIntValue || iIntValue < 0) {
                    return null;
                }
                return (ei8) ((pg7) cpfVar.C(iIntValue));
            case 4:
                tf3 tf3Var = (tf3) obj;
                l7c l7cVar = (l7c) obj2;
                return ((cl8) l7cVar.a).y(new bh2(fu7.t(tf3Var), fu7.m(((o2b) ((cl8) l7cVar.a).C0.getValue()).b(tf3Var.n())), 0L));
            case 5:
                return ((cl8) obj2).y((bh2) obj);
            case 6:
                k77[] k77VarArr2 = MessagesSettingsScreen.Y;
                ((MessagesSettingsScreen) obj2).getRouter().C();
                return jueVar;
            case 7:
                iw6 iw6Var = (iw6) obj;
                qhb qhbVar = (qhb) ((h49) obj2).g.getValue();
                qhbVar.getClass();
                return qhbVar.a(iw6Var.d, iw6Var.q);
            case 8:
                int iIntValue2 = ((Integer) obj).intValue();
                d1a d1aVar = ((f1a) obj2).a;
                if (d1aVar != null) {
                    d1aVar.c(iIntValue2);
                }
                return jueVar;
            case 9:
                of3 of3Var = (of3) obj2;
                Float f = (Float) obj;
                float fFloatValue = f.floatValue();
                try {
                    of3Var.accept(f);
                } catch (Throwable th) {
                    udd.s("o6a", "Progress consumer has failed to accept the progress (" + fFloatValue + ") of media transform", th);
                }
                return jueVar;
            case 10:
                ((y7a) obj2).A0.setText(String.valueOf((CharSequence) obj));
                return Boolean.TRUE;
            case 11:
                return Boolean.valueOf(((View) obj).getId() != ((pea) obj2).getId());
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr3 = PickChatMembers.B0;
                ex9 onBackPressedDispatcher = ((PickChatMembers) obj2).getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                }
                return jueVar;
            case 13:
                mpd mpdVar = (mpd) obj;
                mpdVar.a2();
                mpdVar.R1(mpdVar.Z1(((bqa) ((cqa) obj2)).a));
                return jueVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr4 = PickerChatController.F0;
                ex9 onBackPressedDispatcher2 = ((PickerChatController) obj2).getOnBackPressedDispatcher();
                if (onBackPressedDispatcher2 != null) {
                    onBackPressedDispatcher2.d();
                }
                return jueVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                int iIntValue3 = ((Integer) obj).intValue();
                PickerChatsListWidget pickerChatsListWidget = (PickerChatsListWidget) obj2;
                f6c f6cVar = (f6c) o23.V(pickerChatsListWidget.x0.D());
                gra graVar = pickerChatsListWidget.y0;
                if (f6cVar != graVar) {
                    graVar = pickerChatsListWidget.z0;
                }
                return Boolean.valueOf((graVar.j() <= iIntValue3 || iIntValue3 < 0) ? false : ((Set) ((xra) pickerChatsListWidget.a.getValue()).A0.a.getValue()).contains(Long.valueOf(((ira) ((pg7) graVar.C(iIntValue3))).a)));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                int iIntValue4 = ((Integer) obj).intValue();
                PickerChatsListWidget2 pickerChatsListWidget2 = (PickerChatsListWidget2) obj2;
                f6c f6cVar2 = (f6c) o23.V(pickerChatsListWidget2.A0.D());
                gra graVar2 = pickerChatsListWidget2.B0;
                if (f6cVar2 != graVar2) {
                    graVar2 = pickerChatsListWidget2.C0;
                }
                return Boolean.valueOf((graVar2.j() <= iIntValue4 || iIntValue4 < 0) ? false : ((Set) pickerChatsListWidget2.n0().Z.a.getValue()).contains(Long.valueOf(((ira) ((pg7) graVar2.C(iIntValue4))).w0.a)));
            case LangUtils.HASH_SEED /* 17 */:
                int iIntValue5 = ((Integer) obj).intValue();
                k77[] k77VarArr5 = PickerMembersListWidget.B0;
                PickerMembersListWidget pickerMembersListWidget = (PickerMembersListWidget) obj2;
                CharSequence charSequence = (CharSequence) pickerMembersListWidget.n0().y0.a.getValue();
                if (charSequence == null || charSequence.length() == 0) {
                    z = true;
                    z2 = true;
                } else {
                    z2 = false;
                    z = true;
                }
                if (!(z ^ z2)) {
                    gra graVar3 = pickerMembersListWidget.Y;
                    if (iIntValue5 < graVar3.j()) {
                        return ((ira) ((pg7) graVar3.C(iIntValue5))).c;
                    }
                }
                return null;
            case 18:
                x49 x49Var = (x49) obj;
                int i10 = PinBarsWidget.x0;
                PinBarsWidget pinBarsWidget = (PinBarsWidget) obj2;
                View view = pinBarsWidget.getView();
                if (view != null) {
                    lp.K(view, ie6.CONFIRM);
                }
                sua suaVarL0 = pinBarsWidget.l0();
                int iOrdinal = x49Var.ordinal();
                if (iOrdinal == 0) {
                    xxaVar = xxa.c;
                } else if (iOrdinal == 1) {
                    xxaVar = xxa.o;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    xxaVar = xxa.X;
                }
                rya ryaVar = suaVarL0.A0;
                ryaVar.getClass();
                pz4 pz4Var = xxa.Z;
                float f2 = ((xxa) pz4Var.get((xxaVar.ordinal() + 1) % pz4Var.getSize())).a;
                nb9 nb9Var = (nb9) ryaVar.b;
                nb9Var.getClass();
                xs7.E(nb9Var.h, null, null, new kb9(nb9Var, f2, null), 3);
                return jueVar;
            case 19:
                ((hva) obj2).Q0.invoke();
                return jueVar;
            case 20:
                rya ryaVar2 = (rya) obj2;
                ((nb9) ryaVar2.b).s(ryaVar2.g);
                return jueVar;
            case 21:
                int iIntValue6 = ((Integer) obj).intValue();
                StringBuilder sb = new StringBuilder();
                wza wzaVar = (wza) obj2;
                sb.append(wzaVar.e[iIntValue6]);
                sb.append(": ");
                sb.append(wzaVar.i(iIntValue6).a());
                return sb.toString();
            case 22:
                k77[] k77VarArr6 = ProfileChangeLinkScreen.z0;
                ex9 onBackPressedDispatcher3 = ((ProfileChangeLinkScreen) obj2).getOnBackPressedDispatcher();
                if (onBackPressedDispatcher3 != null) {
                    onBackPressedDispatcher3.d();
                }
                return jueVar;
            case 23:
                s8b s8bVar = (s8b) obj;
                s8bVar.P1().b(":chat-list", null);
                s8bVar.P1().b(us8.i(((b6b) ((g6b) obj2)).b, ":start-conversation/add-subscribers?id="), null);
                return jueVar;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                LinearLayout linearLayout = (LinearLayout) obj;
                k77[] k77VarArr7 = ProfileInviteScreen.Y;
                nea neaVar = new nea(linearLayout.getContext(), 6);
                neaVar.setLayoutParams(new re3(-1, -2));
                neaVar.setTitle(l8a.o);
                neaVar.setForm(fea.a);
                neaVar.setTextShimmerEnabled(false);
                neaVar.setLeftActions(new vda(new qq9(i9)));
                linearLayout.addView(neaVar);
                RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
                recyclerView.setLayoutParams(new re3(-1, -1));
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager());
                recyclerView.setClipToPadding(false);
                recyclerView.setClipChildren(false);
                recyclerView.setPaddingRelative(recyclerView.getPaddingStart(), a24.X(16 * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingEnd(), recyclerView.getPaddingBottom());
                ProfileInviteScreen profileInviteScreen = (ProfileInviteScreen) obj2;
                recyclerView.setAdapter(profileInviteScreen.o);
                recyclerView.setItemAnimator(null);
                ub9 ub9Var = gz6.a;
                ub9 ub9Var2 = new ub9(1);
                ub9Var2.g(4);
                recyclerView.j(new qtc(km4.y0.r(recyclerView), new w48(profileInviteScreen, i9, ub9Var2), null, 12));
                float f3 = 12;
                recyclerView.j(new ku7(zy6.a(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(24 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density)), zy6.a(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), 0), zy6.a(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), 0), 1));
                linearLayout.addView(recyclerView);
                return jueVar;
            case 25:
                return Integer.valueOf(((ow6) obj2).a);
            case 26:
                fzb fzbVar = (fzb) obj;
                qzb qzbVar = ((rzb) obj2).b;
                if (qzbVar != null) {
                    MessageContextMenuBottomSheet messageContextMenuBottomSheet = (MessageContextMenuBottomSheet) qzbVar;
                    MessageModel messageModelB0 = messageContextMenuBottomSheet.B0();
                    ((k0c) messageContextMenuBottomSheet.U0.getValue()).q().l(new d0c(fzbVar.b, messageModelB0 != null ? messageModelB0.a : 0L, messageModelB0 != null ? messageModelB0.b : 0L, messageModelB0 != null ? messageModelB0.E0 : null));
                    messageContextMenuBottomSheet.r0(true);
                    if (!hhd.f((messageModelB0 == null || (yr8Var = messageModelB0.E0) == null || (yybVar = yr8Var.c) == null) ? null : yybVar.b, fzbVar.b) && (tt6Var = (tt6) xv8.a.getAccessor().e()) != null) {
                        tt6Var.f(Collections.singleton(new st6(qt6.X, 1)), mnc.CHAT);
                    }
                }
                return jueVar;
            case 27:
                udc udcVar = (udc) obj2;
                udcVar.getClass();
                return udc.c(udcVar, (Continuation) obj);
            case 28:
                List<Long> list = (List) obj;
                cw8 cw8VarD = ((nec) obj2).d();
                cw8VarD.getClass();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("SELECT * FROM messages WHERE id in (");
                int size = list.size();
                a06.e(sb2, size);
                sb2.append(") AND inserted_from_msg_link = 0 AND status <> ");
                sb2.append("?");
                int i11 = size + 1;
                pec pecVarA = pec.a(i11, sb2.toString());
                int i12 = 1;
                for (Long l : list) {
                    if (l == null) {
                        pecVarA.W(i12);
                    } else {
                        pecVarA.j(i12, l.longValue());
                    }
                    i12++;
                }
                cw8VarD.a().getClass();
                pecVarA.j(i11, 10);
                aec aecVar = cw8VarD.a;
                aecVar.b();
                Cursor cursorO = aecVar.o(pecVarA, null);
                try {
                    iO = gp0.o(cursorO, "id");
                    iO2 = gp0.o(cursorO, "server_id");
                    iO3 = gp0.o(cursorO, "time");
                    iO4 = gp0.o(cursorO, "update_time");
                    iO5 = gp0.o(cursorO, "sender");
                    iO6 = gp0.o(cursorO, "cid");
                    iO7 = gp0.o(cursorO, "text");
                    iO8 = gp0.o(cursorO, "delivery_status");
                    iO9 = gp0.o(cursorO, "status");
                    iO10 = gp0.o(cursorO, "time_local");
                    iO11 = gp0.o(cursorO, "error");
                    iO12 = gp0.o(cursorO, "localized_error");
                    iO13 = gp0.o(cursorO, "attaches");
                    pecVar = pecVarA;
                } catch (Throwable th2) {
                    th = th2;
                    pecVar = pecVarA;
                }
                try {
                    int iO14 = gp0.o(cursorO, "media_type");
                    int iO15 = gp0.o(cursorO, "detect_share");
                    int iO16 = gp0.o(cursorO, "msg_link_type");
                    int iO17 = gp0.o(cursorO, "msg_link_id");
                    int iO18 = gp0.o(cursorO, "inserted_from_msg_link");
                    int iO19 = gp0.o(cursorO, "msg_link_chat_id");
                    int iO20 = gp0.o(cursorO, "msg_link_chat_name");
                    int iO21 = gp0.o(cursorO, "msg_link_chat_link");
                    int iO22 = gp0.o(cursorO, "msg_link_out_chat_id");
                    int iO23 = gp0.o(cursorO, "msg_link_out_msg_id");
                    int iO24 = gp0.o(cursorO, "type");
                    int iO25 = gp0.o(cursorO, "chat_id");
                    int iO26 = gp0.o(cursorO, "ttl");
                    int iO27 = gp0.o(cursorO, "channel_views");
                    int iO28 = gp0.o(cursorO, "channel_forwards");
                    int iO29 = gp0.o(cursorO, "view_time");
                    int iO30 = gp0.o(cursorO, "zoom");
                    int iO31 = gp0.o(cursorO, "options");
                    int iO32 = gp0.o(cursorO, "live_until");
                    int iO33 = gp0.o(cursorO, "elements");
                    int iO34 = gp0.o(cursorO, "reactions");
                    int iO35 = gp0.o(cursorO, "delayed_attrs_time_to_fire");
                    int iO36 = gp0.o(cursorO, "delayed_attrs_notify_sender");
                    int i13 = iO13;
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        long j = cursorO.getLong(iO);
                        long j2 = cursorO.getLong(iO2);
                        long j3 = cursorO.getLong(iO3);
                        long j4 = cursorO.getLong(iO4);
                        long j5 = cursorO.getLong(iO5);
                        long j6 = cursorO.getLong(iO6);
                        String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                        int i14 = cursorO.getInt(iO8);
                        cw8VarD.a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT = s59.t(i14);
                        int i15 = cursorO.getInt(iO9);
                        cw8VarD.a().getClass();
                        ls8 ls8VarB = p29.b(i15);
                        long j7 = cursorO.getLong(iO10);
                        String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                        if (cursorO.isNull(iO12)) {
                            i = i13;
                            string = null;
                        } else {
                            string = cursorO.getString(iO12);
                            i = i13;
                        }
                        byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                        cw8VarD.a().getClass();
                        jj7 jj7VarB = fu7.b(blob2);
                        int i16 = iO;
                        int i17 = iO14;
                        int i18 = cursorO.getInt(i17);
                        iO14 = i17;
                        int i19 = iO15;
                        if (cursorO.getInt(i19) != 0) {
                            iO15 = i19;
                            i2 = iO16;
                            z3 = true;
                        } else {
                            iO15 = i19;
                            i2 = iO16;
                            z3 = false;
                        }
                        int i20 = cursorO.getInt(i2);
                        iO16 = i2;
                        int i21 = iO17;
                        long j8 = cursorO.getLong(i21);
                        iO17 = i21;
                        int i22 = iO18;
                        if (cursorO.getInt(i22) != 0) {
                            iO18 = i22;
                            i3 = iO19;
                            z4 = true;
                        } else {
                            iO18 = i22;
                            i3 = iO19;
                            z4 = false;
                        }
                        long j9 = cursorO.getLong(i3);
                        iO19 = i3;
                        int i23 = iO20;
                        if (cursorO.isNull(i23)) {
                            iO20 = i23;
                            i4 = iO21;
                            string2 = null;
                        } else {
                            string2 = cursorO.getString(i23);
                            iO20 = i23;
                            i4 = iO21;
                        }
                        if (cursorO.isNull(i4)) {
                            iO21 = i4;
                            i5 = iO22;
                            string3 = null;
                        } else {
                            string3 = cursorO.getString(i4);
                            iO21 = i4;
                            i5 = iO22;
                        }
                        long j10 = cursorO.getLong(i5);
                        iO22 = i5;
                        int i24 = iO23;
                        long j11 = cursorO.getLong(i24);
                        iO23 = i24;
                        int i25 = iO24;
                        int i26 = cursorO.getInt(i25);
                        cw8VarD.a().getClass();
                        int iA = us8.a(i26);
                        iO24 = i25;
                        int i27 = iO25;
                        long j12 = cursorO.getLong(i27);
                        iO25 = i27;
                        int i28 = iO26;
                        int i29 = cursorO.getInt(i28);
                        iO26 = i28;
                        int i30 = iO27;
                        int i31 = cursorO.getInt(i30);
                        iO27 = i30;
                        int i32 = iO28;
                        int i33 = cursorO.getInt(i32);
                        iO28 = i32;
                        int i34 = iO29;
                        long j13 = cursorO.getLong(i34);
                        iO29 = i34;
                        int i35 = iO30;
                        int i36 = cursorO.getInt(i35);
                        iO30 = i35;
                        int i37 = iO31;
                        int i38 = cursorO.getInt(i37);
                        iO31 = i37;
                        int i39 = iO32;
                        long j14 = cursorO.getLong(i39);
                        iO32 = i39;
                        int i40 = iO33;
                        byte[] blob3 = cursorO.isNull(i40) ? null : cursorO.getBlob(i40);
                        cw8VarD.a().getClass();
                        List listA = p29.a(blob3);
                        iO33 = i40;
                        int i41 = iO34;
                        if (cursorO.isNull(i41)) {
                            i6 = i41;
                            i7 = iO12;
                            blob = null;
                        } else {
                            i6 = i41;
                            blob = cursorO.getBlob(i41);
                            i7 = iO12;
                        }
                        yr8 yr8VarC = cw8VarD.a().c(blob);
                        int i42 = iO35;
                        if (cursorO.isNull(i42)) {
                            i8 = iO36;
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorO.getLong(i42));
                            i8 = iO36;
                        }
                        Integer numValueOf = cursorO.isNull(i8) ? null : Integer.valueOf(cursorO.getInt(i8));
                        if (numValueOf == null) {
                            iO35 = i42;
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                            iO35 = i42;
                        }
                        arrayList.add(new jp8(j, j2, j3, j4, j5, j6, string4, bp8VarT, ls8VarB, j7, string5, string, jj7VarB, i18, z3, i20, j8, z4, j9, string2, string3, j10, j11, iA, j12, i29, i31, i33, j13, i36, i38, j14, listA, yr8VarC, lValueOf, boolValueOf));
                        iO36 = i8;
                        iO12 = i7;
                        iO = i16;
                        iO34 = i6;
                        i13 = i;
                    }
                    cursorO.close();
                    pecVar.m();
                    return arrayList;
                } catch (Throwable th3) {
                    th = th3;
                    cursorO.close();
                    pecVar.m();
                    throw th;
                }
            default:
                ((xi4) obj2).f();
                return jueVar;
        }
    }

    public /* synthetic */ e98(Widget widget, Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
