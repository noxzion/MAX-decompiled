package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import one.me.chats.tab.ChatsTabWidget;
import one.me.chatscreen.ChatScreen;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class gk2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChatScreen b;

    public /* synthetic */ gk2(ChatScreen chatScreen, int i) {
        this.a = i;
        this.b = chatScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        eja ejaVar;
        int i = 3;
        jue jueVar = jue.a;
        Long l = null;
        int i2 = 2;
        int i3 = 1;
        ChatScreen chatScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatScreen.n1;
                return chatScreen.A0();
            case 1:
                k77[] k77VarArr2 = ChatScreen.n1;
                return km4.y0.n(chatScreen.getContext()).g();
            case 2:
                k77[] k77VarArr3 = ChatScreen.n1;
                t0c t0cVar = chatScreen.L0().Z0;
                t97 t97Var = mqc.a;
                gk2 gk2Var = chatScreen.I0;
                nu7 nu7Var = new nu7();
                nu7Var.a = gk2Var;
                nu7Var.b = new SpannableStringBuilder();
                return new e3e(t0cVar, gk2Var, nu7Var);
            case 3:
                k77[] k77VarArr4 = ChatScreen.n1;
                taf.o(chatScreen.D0().w0, dx8.a);
                return jueVar;
            case 4:
                k77[] k77VarArr5 = ChatScreen.n1;
                chatScreen.getClass();
                k77[] k77VarArr6 = ChatScreen.n1;
                k77 k77Var = k77VarArr6[1];
                s62 s62Var = (s62) chatScreen.y0.a(chatScreen);
                k77 k77Var2 = k77VarArr6[0];
                long jLongValue = ((Number) chatScreen.x0.a(chatScreen)).longValue();
                t97 t97Var2 = mqc.a;
                jrc jrcVar = new jrc();
                ki2 ki2Var = new ki2(new zi1(new ik5(chatScreen.L0().Z0, 2), 11), nqc.a.c());
                t97 t97Var3 = rl2.a;
                sl2 sl2Var = sl2.a;
                return new mrc(jrcVar, jLongValue, s62Var, new hi2(ki2Var, sl2Var.getAccessor().d(to8.class), sl2Var.getAccessor().d(t52.class), sl2Var.getAccessor().d(f03.class), sl2Var.getDispatchers(), new qj((g15) sl2Var.getAccessor().c(g15.class))));
            case 5:
                k77[] k77VarArr7 = ChatScreen.n1;
                return chatScreen.C0();
            case 6:
                k77[] k77VarArr8 = ChatScreen.n1;
                nu8.y(chatScreen.B0(), false, true, 1);
                chatScreen.w0();
                return jueVar;
            case 7:
                k77[] k77VarArr9 = ChatScreen.n1;
                return chatScreen.B0().u();
            case 8:
                k77[] k77VarArr10 = ChatScreen.n1;
                return chatScreen.getRouter();
            case 9:
                k77[] k77VarArr11 = ChatScreen.n1;
                chatScreen.getClass();
                k77[] k77VarArr12 = ChatScreen.n1;
                k77 k77Var3 = k77VarArr12[1];
                int iOrdinal = ((s62) chatScreen.y0.a(chatScreen)).ordinal();
                if (iOrdinal == 0) {
                    i2 = 1;
                } else if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                t0c t0cVar2 = chatScreen.L0().Z0;
                k77 k77Var4 = k77VarArr12[0];
                return new rua(t0cVar2, Long.valueOf(((Number) chatScreen.x0.a(chatScreen)).longValue()), i2);
            case 10:
                k77[] k77VarArr13 = ChatScreen.n1;
                if (!chatScreen.J0().b()) {
                    nn2 nn2VarL0 = chatScreen.L0();
                    i22 i22Var = (i22) nn2VarL0.Z0.a.getValue();
                    if (i22Var != null) {
                        taf.n(nn2VarL0, ((n3a) nn2VarL0.u()).c().getImmediate(), null, new pm2(i22Var, nn2VarL0, null), 2);
                    }
                }
                return jueVar;
            case 11:
                k77[] k77VarArr14 = ChatScreen.n1;
                return new we1(new r7e(new gk2(chatScreen, 8)), new jrf(chatScreen, 0));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr15 = ChatScreen.n1;
                if (chatScreen.A0() != mnc.CHAT) {
                    vgc vgcVar = (vgc) o23.f0(chatScreen.getRouter().e());
                    Object obj = vgcVar != null ? vgcVar.a : null;
                    if (obj == null || obj.equals(chatScreen) || !(obj instanceof qg9)) {
                        obj = null;
                    }
                    qg9 qg9Var = obj instanceof qg9 ? (qg9) obj : null;
                    return qg9Var != null ? ((ChatsTabWidget) qg9Var).q0() : eja.e;
                }
                i22 i22Var2 = (i22) chatScreen.L0().Z0.a.getValue();
                if (i22Var2 == null) {
                    return eja.e;
                }
                if (i22Var2.F()) {
                    uld uldVar = uld.o;
                    tf3 tf3VarK = i22Var2.k();
                    ejaVar = new eja(uldVar, tf3VarK != null ? Long.valueOf(tf3VarK.n()) : null, i);
                } else if (i22Var2.J()) {
                    uld uldVar2 = uld.c;
                    tf3 tf3VarK2 = i22Var2.k();
                    ejaVar = new eja(uldVar2, tf3VarK2 != null ? Long.valueOf(tf3VarK2.n()) : null, i);
                } else {
                    ejaVar = new eja(uld.X, Long.valueOf(i22Var2.b.a), i);
                }
                return ejaVar;
            case 13:
                k77[] k77VarArr16 = ChatScreen.n1;
                chatScreen.getClass();
                k77[] k77VarArr17 = ChatScreen.n1;
                k77 k77Var5 = k77VarArr17[1];
                s62 s62Var2 = (s62) chatScreen.y0.a(chatScreen);
                k77 k77Var6 = k77VarArr17[0];
                return new nn2(((Number) chatScreen.x0.a(chatScreen)).longValue(), s62Var2);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr18 = ChatScreen.n1;
                chatScreen.getClass();
                k77[] k77VarArr19 = ChatScreen.n1;
                k77 k77Var7 = k77VarArr19[3];
                long[] jArr = (long[]) chatScreen.A0.a(chatScreen);
                Set setH0 = jArr != null ? cs.h0(jArr) : null;
                k77 k77Var8 = k77VarArr19[4];
                jr jrVar = chatScreen.B0;
                Long l2 = (Long) jrVar.a(chatScreen);
                if (l2 == null || l2.longValue() != 0) {
                    k77 k77Var9 = k77VarArr19[4];
                    l = (Long) jrVar.a(chatScreen);
                }
                Long l3 = l;
                k77 k77Var10 = k77VarArr19[5];
                boolean zBooleanValue = ((Boolean) chatScreen.C0.a(chatScreen)).booleanValue();
                t0c t0cVar3 = chatScreen.L0().Z0;
                t97 t97Var4 = rl2.a;
                sl2 sl2Var2 = sl2.a;
                return new nu8(setH0, l3, zBooleanValue, sl2Var2.getAccessor().d(f03.class), sl2Var2.getAccessor().d(pae.class), sl2Var2.getAccessor().d(ap3.class), sl2Var2.getAccessor().d(b29.class), ez3.O(3, new hk2(i3)), sl2Var2.getAccessor().d(zu5.class), sl2Var2.getAccessor().d(iv5.class), sl2Var2.getAccessor().d(w6a.class), sl2Var2.getAccessor().d(cv5.class), ez3.O(3, new hk2(i2)), sl2Var2.getAccessor().d(eha.class), t0cVar3);
            default:
                k77[] k77VarArr20 = ChatScreen.n1;
                t97 t97Var5 = rl2.a;
                sl2 sl2Var3 = sl2.a;
                return new i08(sl2Var3.getAccessor().d(b29.class), sl2Var3.getAccessor().d(wk7.class), sl2Var3.getAccessor().d(pae.class), sl2Var3.getAccessor().d(xzc.class), new gk2(chatScreen, 7));
        }
    }
}
