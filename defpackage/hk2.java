package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.util.Iterator;
import java.util.Map;
import one.me.chats.list.ChatsListWidget;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.chats.tab.ChatsTabWidget;
import one.me.chatscreen.ChatScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.complaintbottomsheet.ComplaintBottomSheet;
import one.me.login.confirm.ConfirmPhoneScreen;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class hk2 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ hk2(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        boolean zTest;
        Object kccVar;
        boolean z = false;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatScreen.n1;
                return new u68((f87) sl2.a.getAccessor().c(f87.class), 7);
            case 1:
                k77[] k77VarArr2 = ChatScreen.n1;
                return sl2.a.c();
            case 2:
                k77[] k77VarArr3 = ChatScreen.n1;
                sl2 sl2Var = sl2.a;
                r7e r7eVarD = sl2Var.getAccessor().d(ip.class);
                r7e r7eVarD2 = sl2Var.getAccessor().d(dhe.class);
                r7e r7eVarD3 = sl2Var.getAccessor().d(f03.class);
                r7e r7eVarD4 = sl2Var.getAccessor().d(pae.class);
                r7e r7eVarD5 = sl2Var.getAccessor().d(Context.class);
                r7e r7eVarD6 = sl2Var.getAccessor().d(rp8.class);
                sl2Var.getAccessor().d(bv2.class);
                return new ny(r7eVarD, r7eVarD2, r7eVarD3, r7eVarD4, r7eVarD5, r7eVarD6, sl2Var.getAccessor().d(zf3.class), sl2Var.getAccessor().d(w6a.class));
            case 3:
                k77[] k77VarArr4 = ChatScreen.n1;
                return new h3c();
            case 4:
                k77[] k77VarArr5 = ChatScreen.n1;
                return (tt6) sl2.a.getAccessor().e();
            case 5:
                sl2 sl2Var2 = sl2.a;
                return new qxc(sl2Var2.getAccessor().d(pae.class), sl2Var2.getAccessor().d(luf.class), sl2Var2.getAccessor().d(th8.class), sl2Var2.getAccessor().d(g86.class), sl2Var2.getAccessor().d(gw8.class), sl2Var2.getAccessor().d(m86.class));
            case 6:
                k77[] k77VarArr6 = ChatTitleIconScreen.D0;
                return ipd.a.b();
            case 7:
                k77[] k77VarArr7 = ChatsListSearchScreen.N0;
                return new bt2();
            case 8:
                k77[] k77VarArr8 = ChatsListSearchScreen.N0;
                return new xf0(zf0.a.getAccessor().d(kp3.class), true, null, 46);
            case 9:
                k77[] k77VarArr9 = ChatsListWidget.O0;
                t52 t52VarL = ((aw2) ((bv2) tp2.a.getAccessor().c(bv2.class))).l();
                t52VarL.e();
                Iterator it = t52VarL.f.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        i22 i22Var = (i22) ((Map.Entry) it.next()).getValue();
                        try {
                            zTest = t52.N.test(i22Var);
                        } catch (Exception unused) {
                            zTest = true;
                        }
                        if (zTest && t52.m(i22Var, t52.L, false, ((j2b) t52VarL.n).e)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 10:
                k77[] k77VarArr10 = ChatsListWidget.O0;
                ql3 ql3Var = ql3.b;
                co3 co3Var = co3.a;
                r7e r7eVarD7 = co3Var.getAccessor().d(Context.class);
                ok3.a.getClass();
                return new kl3(ql3Var, r7eVarD7, nk3.b, co3Var.getAccessor().d(vs7.class), (pae) co3Var.getAccessor().c(pae.class), co3Var.getAccessor().d(gsc.class), co3Var.getAccessor().d(wf3.class), co3Var.getAccessor().d(ap3.class), co3Var.getAccessor().d(bv2.class), co3Var.getAccessor().d(ch3.class), co3Var.getAccessor().d(mn3.class), co3Var.getAccessor().d(xf3.class), co3Var.getAccessor().d(cn3.class), co3Var.getAccessor().d(g5e.class), co3Var.getAccessor().d(xzc.class));
            case 11:
                k77[] k77VarArr11 = ChatsListWidget.O0;
                return new ak3(tp2.a.getAccessor().d(xzc.class));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new hs2();
            case 13:
                return new hs2();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr12 = ChatsTabWidget.F0;
                return new qt5();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new xbb(l8a.D, null, 6);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr13 = ComplaintBottomSheet.X;
                return new kc3(c4a.a, new hge(d4a.d), 2, false);
            case LangUtils.HASH_SEED /* 17 */:
                return new bhd(false);
            case 18:
                return new bhd(true);
            case 19:
                try {
                    Resources system = Resources.getSystem();
                    int identifier = system.getIdentifier("db_connection_pool_size", "integer", "android");
                    int integer = identifier != 0 ? system.getInteger(identifier) : -1;
                    if (integer <= 0) {
                        integer = 4;
                    }
                    kccVar = Integer.valueOf(integer);
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                boolean z2 = kccVar instanceof kcc;
                Object obj = kccVar;
                if (z2) {
                    obj = 4;
                }
                return Integer.valueOf(((Number) obj).intValue());
            case 20:
                return nqc.a.i();
            case 21:
                return new q15("io", ((Number) y93.b.getValue()).intValue(), 1000L, true, false, 0, 96);
            case 22:
                return new q15("net", 2, 60000L, true, false, 0, 64);
            case 23:
                int i = zp4.o;
                eq4 eq4Var = eq4.SECONDS;
                zb8 zb8Var = new zb8(true, mt0.P(1, eq4Var), mt0.P(3, eq4Var), new t13(1), new t13(2));
                boolean z3 = hhd.a;
                he heVar = he.a;
                q15 q15Var = y93.a;
                return new x4a(zb8Var, new x93(false ? 1 : 0), z3 ? q15Var : (q15) y93.c.getValue(), z3 ? q15Var : (q15) y93.d.getValue(), z3 ? q15Var : y93.e);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new nbe(y93.f, new r7e(new hk2(27)));
            case 25:
                return new qj(new r7e(new hk2(20)));
            case 26:
                return new n3a(y93.f);
            case 27:
                return de.a();
            case 28:
                k77[] k77VarArr14 = ConfirmPhoneScreen.G0;
                int i2 = e87.a;
                return Boolean.valueOf(e87.b(e87.c));
            default:
                k77[] k77VarArr15 = ConfirmPhoneScreen.G0;
                return mnc.AUTH_OTP;
        }
    }
}
