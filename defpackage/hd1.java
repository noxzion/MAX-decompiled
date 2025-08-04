package defpackage;

import android.widget.EditText;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.chats.tab.ChatsTabWidget;
import one.me.chatscreen.ChatScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.notifications.settings.screens.chat.ChatNotificationsSettingsScreen;
import one.me.profile.screens.changeowner.ChangeOwnerScreen;
import one.me.profile.screens.media.ChatMediaTabWidget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class hd1 implements u16 {
    public final /* synthetic */ int a;

    public /* synthetic */ hd1(int i) {
        this.a = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                return Long.valueOf(Long.MAX_VALUE - ((ad1) obj).Z);
            case 1:
                k77[] k77VarArr = CallOpponentsListWidget.L0;
                ((EditText) obj).getText().clear();
                return jueVar;
            case 2:
                return Integer.valueOf(((pda) obj).getIcon().e);
            case 3:
                ((pda) obj).getIcon();
                return new a1f(-1, -16745729);
            case 4:
                ((Long) obj).getClass();
                k77[] k77VarArr2 = ChangeOwnerScreen.y0;
                return hw4.a;
            case 5:
                return Integer.valueOf(((pda) obj).getIcon().i);
            case 6:
                ((pda) obj).getIcon();
                return new a1f(-1, -16745729);
            case 7:
                return ((ym8) obj).a(true, false);
            case 8:
                return Integer.valueOf(((pda) obj).getText().g);
            case 9:
                return Integer.valueOf(((pda) obj).getText().g);
            case 10:
                return new a1f(0, ((pda) obj).getIcon().a.c);
            case 11:
                return Integer.valueOf(((pda) obj).getText().g);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return Integer.valueOf(((pda) obj).getIcon().i);
            case 13:
                return Integer.valueOf(((pda) obj).getText().g);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return Integer.valueOf(((pda) obj).getText().f);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                k77[] k77VarArr3 = ChatMediaTabWidget.A0;
                kdb.c.f2();
                return jueVar;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                y52 y52Var = (y52) obj;
                b62 b62Var = y52Var.r;
                if (b62Var == null) {
                    b62Var = b62.g;
                }
                a62 a62VarA = b62Var.a();
                a62VarA.c = 0L;
                y52Var.r = a62VarA.a();
                return jueVar;
            case LangUtils.HASH_SEED /* 17 */:
                hr8 hr8Var = (hr8) obj;
                return "p_id=" + hr8Var.a + ",m_id=" + hr8Var.e + ",sender=" + hr8Var.g;
            case 18:
                hr8 hr8Var2 = (hr8) obj;
                return new or9(hr8Var2.c, hr8Var2.e, hr8Var2.i, ep4.DO_NOT_DISTURB_MODE);
            case 19:
                k77[] k77VarArr4 = ChatNotificationsSettingsScreen.Y;
                lp9.c.P1().d();
                return jueVar;
            case 20:
                pda pdaVar = (pda) obj;
                k77[] k77VarArr5 = ChatScreen.n1;
                pdaVar.a().o().c.getClass();
                return new a1f(-1, pdaVar.a().o().c.a);
            case 21:
                return h2g.s((String) obj);
            case 22:
                return Boolean.valueOf(((pi2) obj).F0 == 0);
            case 23:
                i22 i22Var = (i22) obj;
                o62 o62Var = i22Var.b;
                if ((o62Var.b != n62.c && o62Var.a == 0 && o62Var.j == 0 && o62Var.f0 == null) || i22Var.D() || (o62Var.H.g && i22Var.c == null)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                k77[] k77VarArr6 = ChatsListSearchScreen.N0;
                return jueVar;
            case 25:
                nrc nrcVar = (nrc) obj;
                return nrcVar.getItemId() + "/" + m4b.k(nrcVar.a);
            case 26:
                return ((pi2) obj).G0;
            case 27:
                return Boolean.valueOf(((i22) obj).K());
            case 28:
                k77[] k77VarArr7 = ChatsTabWidget.F0;
                zu2.c.P1().b(":start-conversation", null);
                return jueVar;
            default:
                ((Integer) obj).getClass();
                return Boolean.TRUE;
        }
    }
}
