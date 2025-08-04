package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import one.me.chats.list.ChatsListWidget;
import one.me.contactlist.ContactListWidget;
import one.me.notifications.settings.screens.chat.ChatNotificationsSettingsScreen;
import one.me.profile.screens.members.ChatAdminsScreen;
import one.me.profile.screens.members.ChatMembersScreen;
import one.me.profile.screens.members.compact.ChatMembersCompactWidget;
import one.me.settings.privacy.ui.ChangeDisabledDialog;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.ConversationFactory;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.events.MultiEventListener;
import ru.ok.android.externcalls.sdk.factory.JoinAnonByLinkParams;
import ru.ok.android.externcalls.sdk.id.ExternalIdsResolver;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes.dex */
public final /* synthetic */ class zx1 implements kf7, iba, of3, r3e, otc, vr5, i83, gk3, bid, h2e, rl, ParticipantsUpdater.MeChanger, ExternalIdsResolver.ExtraResolver, mh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zx1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.iba
    public void J(jba jbaVar) {
        cj8 cj8Var = cj8.a;
        jba jbaVar2 = jba.X;
        Object obj = this.b;
        switch (this.a) {
            case 3:
                k77[] k77VarArr = ChatAdminsScreen.A0;
                ChatAdminsScreen chatAdminsScreen = (ChatAdminsScreen) obj;
                if (jbaVar != jbaVar2) {
                    chatAdminsScreen.l0().r();
                    break;
                } else {
                    taf.o(chatAdminsScreen.n0().Y, cj8Var);
                    y22 y22VarL0 = chatAdminsScreen.l0();
                    ArrayList arrayList = y22VarL0.z0;
                    int size = arrayList.size();
                    arrayList.clear();
                    taf.o(y22VarL0.A0, new rcb(new jge(l8a.r2, cs.g0(new Object[]{Integer.valueOf(size)}))));
                    break;
                }
            case 10:
                k77[] k77VarArr2 = ChatMembersCompactWidget.Z;
                ChatMembersCompactWidget chatMembersCompactWidget = (ChatMembersCompactWidget) obj;
                if (jbaVar != jbaVar2) {
                    chatMembersCompactWidget.m0().w();
                    break;
                } else {
                    taf.o(chatMembersCompactWidget.n0().Y, cj8Var);
                    chatMembersCompactWidget.m0().v();
                    break;
                }
            case 11:
                k77[] k77VarArr3 = ChatMembersScreen.y0;
                ChatMembersScreen chatMembersScreen = (ChatMembersScreen) obj;
                if (jbaVar != jbaVar2) {
                    chatMembersScreen.m0().w();
                    break;
                } else {
                    taf.o(chatMembersScreen.n0().Y, cj8Var);
                    chatMembersScreen.m0().v();
                    break;
                }
            default:
                if (si3.$EnumSwitchMapping$0[jbaVar.ordinal()] == 1) {
                    hj3 hj3Var = (hj3) obj;
                    xs7.E(hj3Var.a, ((n3a) hj3Var.q()).b().plus(sk9.a), null, new ri3(hj3Var, null), 2);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.h2e
    public List a() {
        return (List) ((jp3) this.b).d.getValue();
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        hi3 hi3Var;
        int i = 0;
        ii3 ii3Var = null;
        Object obj2 = this.b;
        switch (this.a) {
            case 4:
                y52 y52Var = (y52) obj;
                qf3[] qf3VarArr = (qf3[]) obj2;
                int length = qf3VarArr.length;
                while (i < length) {
                    qf3 qf3Var = qf3VarArr[i];
                    if (qf3Var != null) {
                        qf3Var.accept(y52Var);
                    }
                    i++;
                }
                break;
            case 5:
                y52 y52Var2 = (y52) obj;
                m62 m62Var = (m62) obj2;
                y52Var2.c = m62Var;
                if (m62Var == m62.o || m62Var == m62.b) {
                    y52Var2.x = 0L;
                    break;
                }
                break;
            case 7:
                y52 y52Var3 = (y52) obj;
                f62 f62Var = y52Var3.p;
                if (f62Var == null) {
                    f62Var = f62.h;
                }
                y52Var3.p = fu7.i((tn2) obj2, f62Var);
                break;
            case 8:
                xm8 xm8Var = (xm8) obj;
                bd2 bd2Var = (bd2) obj2;
                bd2Var.getClass();
                udd.q("bd2", "onMessageUpdated: messageId = " + xm8Var.a.b);
                while (true) {
                    ArrayList arrayList = bd2Var.d;
                    if (i >= arrayList.size()) {
                        break;
                    } else if (((xm8) arrayList.get(i)).a.b == xm8Var.a.b) {
                        arrayList.set(i, xm8Var);
                        for (ad2 ad2Var : bd2Var.o) {
                            if (ad2Var != null) {
                                ((ActAttachesView) ad2Var).m0(xm8Var);
                            }
                        }
                        break;
                    } else {
                        i++;
                    }
                }
            case 13:
                i22 i22Var = (i22) obj;
                gp2 gp2Var = (gp2) obj2;
                taf.n(gp2Var, ((n3a) ((pae) gp2Var.Z.getValue())).b(), null, new fp2(gp2Var, i22Var, null), 2);
                taf.o(gp2Var.E0, new no2(i22Var.a));
                ((tt0) gp2Var.z0.getValue()).c(new cqc());
                tt6 tt6Var = (tt6) gp2Var.y0.getValue();
                if (tt6Var != null) {
                    tt6Var.f(Collections.singleton(new st6(qt6.Z, 1)), mnc.CHAT);
                    break;
                }
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((gi3) obj).i = (li3) obj2;
                break;
            case LangUtils.HASH_SEED /* 17 */:
                gi3 gi3Var = (gi3) obj;
                nu7 nu7Var = am7.c;
                ioa ioaVar = (ioa) obj2;
                if (r1g.p(ioaVar.y0)) {
                    gi3Var.d = "";
                } else {
                    gi3Var.d = ioaVar.y0;
                }
                List list = gi3Var.f;
                Iterator it = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hi3Var = hi3.b;
                    if (zHasNext) {
                        ii3 ii3Var2 = (ii3) it.next();
                        if (ii3Var2.c == hi3Var) {
                            ii3Var = ii3Var2;
                        }
                    }
                }
                if (ii3Var != null) {
                    list.remove(ii3Var);
                }
                String str = ioaVar.w0;
                if (!r1g.p(str)) {
                    String str2 = ioaVar.x0;
                    list.add(new ii3(str, hi3Var, str2 != null ? str2 : ""));
                }
                gi3Var.f = list;
                break;
            case 22:
                ((oo3) obj2).b();
                break;
            default:
                Throwable th = (Throwable) obj;
                udd.r("oo3", th.getMessage());
                ((r4a) ((g15) obj2)).c(new HandledException(th), true);
                break;
        }
    }

    @Override // defpackage.kf7
    public void b(View view, String str) {
        int i = ChangeDisabledDialog.C0;
        ChangeDisabledDialog changeDisabledDialog = (ChangeDisabledDialog) this.b;
        e07.F(changeDisabledDialog, str, new bk(5, changeDisabledDialog));
    }

    @Override // defpackage.gk3
    public boolean c(int i) {
        CharSequence charSequenceM0;
        ContactListWidget contactListWidget = (ContactListWidget) this.b;
        t93 t93Var = contactListWidget.y0;
        int iJ = t93Var.j();
        cpf cpfVar = contactListWidget.Z;
        if (i != iJ - cpfVar.j() || ((charSequenceM0 = contactListWidget.m0()) != null && charSequenceM0.length() != 0)) {
            if (i != t93Var.j() - (cpfVar.j() + contactListWidget.X.j())) {
                return false;
            }
        }
        return true;
    }

    public void d(rr5 rr5Var) {
        ChatsListWidget chatsListWidget = (ChatsListWidget) this.b;
        k77[] k77VarArr = ChatsListWidget.O0;
        fu2 fu2VarO0 = chatsListWidget.o0();
        fu2VarO0.getClass();
        String name = fu2.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.Y, name, "onFolderWidgetClicked " + rr5Var, null);
        }
        qr5 qr5Var = rr5Var.Y;
        if (qr5Var instanceof pr5) {
            String str = ((pr5) qr5Var).a;
            ef7 ef7Var = (ef7) fu2VarO0.G0.getValue();
            ef7Var.getClass();
            ez3.N(ez3.J(new ck5(ef7Var.e(Uri.parse(str)), new ft2(fu2VarO0, null), 5), ((n3a) fu2VarO0.Y).b()), fu2VarO0.a);
            return;
        }
        if (qr5Var instanceof or5) {
            or5 or5Var = (or5) qr5Var;
            taf.o(fu2VarO0.Q0, zu2.c2(zu2.c, or5Var.a, bff.X, or5Var.b, 0, 8));
        } else if (qr5Var != null) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // defpackage.mh7
    public void e(Object obj, vi5 vi5Var) {
        n35 n35Var = (n35) obj;
        SparseArray sparseArray = ((f44) this.b).X;
        SparseBooleanArray sparseBooleanArray = vi5Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int iA = vi5Var.a(i);
            fd fdVar = (fd) sparseArray.get(iA);
            fdVar.getClass();
            sparseArray2.append(iA, fdVar);
        }
        n35Var.getClass();
    }

    @Override // defpackage.r3e
    public Object get() {
        ((Runnable) this.b).run();
        return null;
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return this.b;
    }

    @Override // defpackage.otc
    public int i(int i) {
        g7d g7dVar = ((ChatNotificationsSettingsScreen) this.b).c;
        e7d e7dVar = (e7d) ((pg7) g7dVar.C(i));
        if (e7dVar.u() == 0) {
            return 4;
        }
        if (i != g7dVar.j() - 1) {
            e7d e7dVar2 = (e7d) ((pg7) g7dVar.C(i - 1));
            e7d e7dVar3 = (e7d) ((pg7) g7dVar.C(i + 1));
            if (e7dVar.u() != e7dVar2.u()) {
                return 1;
            }
            if (e7dVar.u() == e7dVar3.u()) {
                return 2;
            }
        }
        return 3;
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        ihdVar.a(Collator.getInstance(((j2b) ((g2b) this.b)).a.u()));
    }

    @Override // defpackage.rl
    public ql n() {
        return ConversationFactory.lambda$joinAnonByLink$14((JoinAnonByLinkParams) this.b);
    }

    @Override // ru.ok.android.externcalls.sdk.id.ExternalIdsResolver.ExtraResolver
    public ParticipantId onExternalByInternalResolution(ConversationParticipant conversationParticipant) {
        return ((MultiEventListener) this.b).onExternalByInternalResolution(conversationParticipant);
    }

    @Override // ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater.MeChanger
    public void updateMyExternalId(ParticipantId participantId) {
        ((ConversationParticipant) this.b).setExternalId(participantId);
    }

    public /* synthetic */ zx1(f44 f44Var, u2 u2Var) {
        this.a = 29;
        this.b = f44Var;
    }
}
