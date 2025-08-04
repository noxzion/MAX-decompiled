package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.contactlist.ContactListWidget;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.messages.settings.MessagesSettingsScreen;
import one.me.notifications.settings.NotificationsSettingsScreen;
import one.me.notifications.settings.screens.chat.ChatNotificationsSettingsScreen;
import one.me.notifications.settings.screens.dialog.DialogNotificationsSettingsScreen;
import one.me.notifications.settings.screens.other.OtherNotificationsSettingsScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class mb1 implements j26, ny4, f7d, dk3, zhd, g73, oaa, wx7 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ mb1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void j() {
    }

    @Override // defpackage.oaa
    public void I(CharSequence charSequence) {
        k77[] k77VarArr = ContactListWidget.S0;
        ContactListWidget contactListWidget = (ContactListWidget) this.b;
        contactListWidget.getClass();
        k77[] k77VarArr2 = ContactListWidget.S0;
        k77 k77Var = k77VarArr2[7];
        contactListWidget.P0.b(contactListWidget, Boolean.TRUE);
        k77 k77Var2 = k77VarArr2[5];
        contactListWidget.N0.b(contactListWidget, charSequence);
        if (contactListWidget.p0()) {
            kl3 kl3VarO0 = contactListWidget.o0();
            String string = charSequence != null ? charSequence.toString() : null;
            if (string == null) {
                string = "";
            }
            ((mc9) kl3VarO0.C0.g.getValue()).setValue(string);
        }
    }

    @Override // defpackage.oaa
    public void T() {
        ((ul3) ((ContactListWidget) this.b).B0.getValue()).f(false);
    }

    @Override // defpackage.f7d
    public void W(long j, boolean z) {
        Object obj = this.b;
        switch (this.a) {
            case 2:
                k77[] k77VarArr = ChatNotificationsSettingsScreen.Y;
                ((lj2) ((ChatNotificationsSettingsScreen) obj).b.getValue()).s(j);
                break;
            case 8:
                k77[] k77VarArr2 = DialogNotificationsSettingsScreen.Y;
                ((ng4) ((DialogNotificationsSettingsScreen) obj).b.getValue()).r(j);
                break;
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr3 = MessagesSettingsScreen.Y;
                o29 o29Var = (o29) ((MessagesSettingsScreen) obj).c.getValue();
                if (j != Long.MAX_VALUE) {
                    o29Var.getClass();
                    break;
                } else {
                    ((kp) o29Var.b).i("app.messages.send.by.enter", z);
                    break;
                }
            case 18:
                k77[] k77VarArr4 = NotificationsSettingsScreen.z0;
                ((NotificationsSettingsScreen) obj).l0().s(j);
                break;
            default:
                k77[] k77VarArr5 = OtherNotificationsSettingsScreen.Y;
                ((uga) ((OtherNotificationsSettingsScreen) obj).b.getValue()).r(j);
                break;
        }
    }

    @Override // defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 4:
                ((g73) this.b).b();
                break;
            default:
                ((wx7) ((bx7) this.b).b).a(obj);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        l10 l10Var;
        switch (this.a) {
            case 0:
                return new y63(2, new uh((kb1) obj, 3, (String) this.b));
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            case LangUtils.HASH_SEED /* 17 */:
            case 18:
            case 19:
            default:
                return ((d4b) this.b).o((yrd) obj);
            case 7:
                xs8 xs8VarA = ((ys8) ((l7c) this.b).a).a();
                String str = ((z2f) obj).d;
                xs8VarA.c = lp.x(str);
                xs8VarA.b = str;
                return xs8VarA.a();
            case 9:
                nm4 nm4Var = (nm4) obj;
                fm4 fm4Var = (fm4) this.b;
                yl4 yl4Var = fm4Var.a;
                zl4 zl4Var = new zl4(yl4Var.a, yl4Var.b);
                f3f f3fVar = fm4Var.e;
                if (f3fVar == null) {
                    l10Var = null;
                } else {
                    l10 l10Var2 = new l10();
                    l10Var2.c = f3fVar.c;
                    l10Var2.b = f3fVar.b;
                    l10Var2.a = f3fVar.a;
                    l10Var2.d = f3fVar.d;
                    l10Var = l10Var2;
                }
                return new y63(2, new uh(nm4Var, 5, new hm4(zl4Var, fm4Var.b, fm4Var.c, fm4Var.d, l10Var)));
            case 10:
                yl4 yl4Var2 = (yl4) this.b;
                return new y63(2, new lm4((nm4) obj, yl4Var2.a, yl4Var2.b, 0));
            case 11:
                Object[] objArr = (Object[]) obj;
                if (objArr.length == 2) {
                    return ((mk0) this.b).apply(objArr[0], objArr[1]);
                }
                throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Object[] objArr2 = (Object[]) obj;
                if (objArr2.length == 3) {
                    return ((l26) this.b).apply(objArr2[0], objArr2[1], objArr2[2]);
                }
                throw new IllegalArgumentException("Array of size 3 expected but got " + objArr2.length);
            case 13:
                return ((Class) this.b).cast(obj);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                List list = (List) obj;
                Collections.sort(list, (Comparator) this.b);
                return list;
            case 20:
                List<f2c> list2 = (List) obj;
                ArrayList arrayList = new ArrayList();
                for (f2c f2cVar : list2) {
                    utd utdVar = f2cVar instanceof utd ? (utd) f2cVar : null;
                    Long lValueOf = utdVar != null ? Long.valueOf(utdVar.c) : null;
                    if (lValueOf != null) {
                        arrayList.add(lValueOf);
                    }
                }
                if (arrayList.isEmpty()) {
                    return c73.a;
                }
                v2c v2cVar = (v2c) this.b;
                return new w63(v2cVar.b().c(list2), 0, new y63(1, new s2c(v2cVar, arrayList, 1)));
            case 21:
                Object objMo45apply = ((j26) ((o73) this.b).c).mo45apply(new Object[]{obj});
                Objects.requireNonNull(objMo45apply, "The zipper returned a null value");
                return objMo45apply;
            case 22:
                return kd8.l((kd8) this.b, (dh2) obj, "@");
            case 23:
                return ((mtf) this.b).h();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                ((Number) obj).longValue();
                pf8 pf8Var = (pf8) this.b;
                pf8Var.getClass();
                return new mv9(1, new sic(11, pf8Var)).m(de.a());
        }
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        switch (this.a) {
            case 5:
                kuf kufVar = (kuf) this.b;
                ((n83) kufVar.c).f();
                ((g73) kufVar.o).b();
                break;
            default:
                ((wx7) ((bx7) this.b).b).b();
                break;
        }
    }

    @Override // defpackage.ny4
    public boolean c() {
        switch (this.a) {
            case 1:
                return false;
            default:
                k77[] k77VarArr = MessagesListWidget.b1;
                return ((tw8) ((MessagesListWidget) this.b).t0().s1.getValue()).c;
        }
    }

    @Override // defpackage.zhd
    public void d(xi4 xi4Var) {
        switch (this.a) {
            case 4:
                ((g73) this.b).d(xi4Var);
                break;
            case 5:
                ((n83) ((kuf) this.b).c).a(xi4Var);
                break;
            default:
                bj4.e((bx7) this.b, xi4Var);
                break;
        }
    }

    @Override // defpackage.oaa
    public void f() {
        k77[] k77VarArr = ContactListWidget.S0;
        ContactListWidget contactListWidget = (ContactListWidget) this.b;
        contactListWidget.getClass();
        k77 k77Var = ContactListWidget.S0[6];
        Boolean bool = Boolean.TRUE;
        contactListWidget.O0.b(contactListWidget, bool);
        ((xf0) contactListWidget.D0.getValue()).Y.m(null, bool);
        xg9.g((xg9) contactListWidget.b.getValue(), mnc.CONTACTS_SEARCH);
    }

    @Override // defpackage.f7d
    public void h(long j) {
        Object obj = this.b;
        switch (this.a) {
            case 2:
                k77[] k77VarArr = ChatNotificationsSettingsScreen.Y;
                ((lj2) ((ChatNotificationsSettingsScreen) obj).b.getValue()).s(j);
                break;
            case 8:
                k77[] k77VarArr2 = DialogNotificationsSettingsScreen.Y;
                ((ng4) ((DialogNotificationsSettingsScreen) obj).b.getValue()).r(j);
                break;
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr3 = MessagesSettingsScreen.Y;
                o29 o29Var = (o29) ((MessagesSettingsScreen) obj).c.getValue();
                if (j != Long.MAX_VALUE) {
                    o29Var.getClass();
                    if (j == 9223372036854775806L) {
                        l29.c.getClass();
                        taf.o(o29Var.X, new a34(":stickers/settings"));
                        break;
                    }
                } else {
                    ((kp) o29Var.b).i("app.messages.send.by.enter", !r3.g.getBoolean("app.messages.send.by.enter", false));
                    o29Var.q();
                    break;
                }
                break;
            case 18:
                k77[] k77VarArr4 = NotificationsSettingsScreen.z0;
                ((NotificationsSettingsScreen) obj).l0().s(j);
                break;
            default:
                k77[] k77VarArr5 = OtherNotificationsSettingsScreen.Y;
                ((uga) ((OtherNotificationsSettingsScreen) obj).b.getValue()).r(j);
                break;
        }
    }

    @Override // defpackage.ny4
    public void i() {
        switch (this.a) {
            case 1:
                break;
            default:
                k77[] k77VarArr = MessagesListWidget.b1;
                ((fw) ((MessagesListWidget) this.b).t0().o).y();
                break;
        }
    }

    @Override // defpackage.ny4
    public void l() {
        gf2 gf2Var;
        vc2 vc2VarX;
        int i = 1;
        int i2 = 0;
        switch (this.a) {
            case 1:
                if (!(!((le2) ((gf2) this.b).S0.getValue()).a.isEmpty()) || (vc2VarX = (gf2Var = (gf2) this.b).x()) == null || vc2VarX.x0.b > 0) {
                    return;
                }
                i22 i22VarV = gf2Var.v();
                xm8 xm8Var = i22VarV != null ? i22VarV.c : null;
                Long lValueOf = xm8Var != null ? Long.valueOf(xm8Var.getC()) : null;
                if (lValueOf != null) {
                    long jLongValue = lValueOf.longValue();
                    udd.p(vc2VarX.a, "loadPrev: time = %d, loadPrevOperation = %s", Long.valueOf(jLongValue), vc2VarX.x0);
                    synchronized (vc2VarX.x0) {
                        try {
                            synchronized (vc2VarX.x0) {
                            }
                            if (vc2VarX.x0.b == jLongValue) {
                                udd.R(vc2VarX.a, null, "loadPrev: duplicate invocation", Arrays.copyOf(new Object[0], 0));
                            } else {
                                vc2VarX.y0.a();
                                vc2VarX.x0.a();
                                vc2VarX.w0.a();
                                vc2VarX.x0.b = jLongValue;
                                iu iuVar = vc2VarX.x0;
                                w63 w63Var = new w63(new y63(i2, new gu(new du(vc2VarX, jLongValue, i2))).k(vc2VarX.c).h(vc2VarX.o), i, new eu(vc2VarX, i2));
                                pn1 pn1Var = new pn1(new eu(vc2VarX, i), 0, new fu(vc2VarX, i2));
                                w63Var.i(pn1Var);
                                iuVar.o = pn1Var;
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                k77[] k77VarArr = MessagesListWidget.b1;
                ((fw) ((MessagesListWidget) this.b).t0().o).w();
                return;
        }
    }

    @Override // defpackage.ny4
    public boolean m() {
        Object obj = this.b;
        switch (this.a) {
            case 1:
                return ((le2) ((gf2) obj).S0.getValue()).c;
            default:
                k77[] k77VarArr = MessagesListWidget.b1;
                return ((tw8) ((MessagesListWidget) obj).t0().s1.getValue()).b;
        }
    }

    @Override // defpackage.oaa
    public void n() {
        k77[] k77VarArr = ContactListWidget.S0;
        ContactListWidget contactListWidget = (ContactListWidget) this.b;
        ql3 ql3Var = contactListWidget.o0().b;
        ql3Var.getClass();
        ((ul3) contactListWidget.B0.getValue()).f(ql3Var == ql3.a);
    }

    @Override // defpackage.zhd
    public void onError(Throwable th) {
        switch (this.a) {
            case 4:
                ((g73) this.b).onError(th);
                break;
            case 5:
                kuf kufVar = (kuf) this.b;
                ((n83) kufVar.c).f();
                ((g73) kufVar.o).onError(th);
                break;
            default:
                ((wx7) ((bx7) this.b).b).onError(th);
                break;
        }
    }

    @Override // defpackage.oaa
    public void p() {
        k77[] k77VarArr = ContactListWidget.S0;
        ContactListWidget contactListWidget = (ContactListWidget) this.b;
        contactListWidget.getClass();
        k77[] k77VarArr2 = ContactListWidget.S0;
        k77 k77Var = k77VarArr2[6];
        contactListWidget.O0.b(contactListWidget, Boolean.FALSE);
        xf0 xf0Var = (xf0) contactListWidget.D0.getValue();
        Boolean bool = (Boolean) contactListWidget.C0.getValue();
        bool.booleanValue();
        xf0Var.Y.m(null, bool);
        k77 k77Var2 = k77VarArr2[5];
        contactListWidget.N0.b(contactListWidget, null);
        contactListWidget.o0().C0.b();
        xg9.g((xg9) contactListWidget.b.getValue(), mnc.CONTACTS_TAB);
    }

    @Override // defpackage.dk3
    public void v(long j) {
        ChatsListSearchScreen chatsListSearchScreen = (ChatsListSearchScreen) this.b;
        bm3.p(chatsListSearchScreen);
        k77[] k77VarArr = ChatsListSearchScreen.N0;
        chatsListSearchScreen.m0().u(j);
    }
}
