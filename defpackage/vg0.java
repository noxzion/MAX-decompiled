package defpackage;

import android.text.Spanned;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ThreadContextKt;
import one.me.chats.picker.PickerChatsTabWidget;
import one.me.chats.picker.chats.PickerChatsTabWidget2;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class vg0 implements i26 {
    public final /* synthetic */ int a;

    public /* synthetic */ vg0(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tf3 tf3VarK;
        tf3 tf3VarK2;
        int i = 0;
        z = false;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z2 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z3 = false;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                dq2 dq2Var = (dq2) obj;
                dq2 dq2Var2 = (dq2) obj2;
                boolean z5 = dq2Var instanceof cq2;
                cq2 cq2Var = cq2.a;
                if (z5 || (dq2Var2 instanceof cq2)) {
                    return cq2Var;
                }
                if (!(dq2Var instanceof bq2) || !(dq2Var2 instanceof bq2)) {
                    if (dq2Var2 instanceof bq2) {
                        throw new IllegalStateException("Unreachable");
                    }
                    if (dq2Var2.equals(cq2Var)) {
                        throw new IllegalStateException("Unreachable");
                    }
                    throw new NoWhenBranchMatchedException();
                }
                bs bsVar = new bs(0);
                bq2 bq2Var = (bq2) dq2Var;
                bsVar.addAll(bq2Var.a);
                bq2 bq2Var2 = (bq2) dq2Var2;
                bsVar.addAll(bq2Var2.a);
                if (!bq2Var.b && !bq2Var2.b) {
                    z4 = false;
                }
                bs bsVar2 = new bs(0);
                bsVar2.addAll(bq2Var.c);
                bsVar2.addAll(bq2Var2.c);
                return new bq2(bsVar, z4, bsVar2);
            case 1:
                return jue.a;
            case 2:
                zb9 zb9Var = ((kj3) obj).a;
                int i2 = zb9Var.d;
                zb9 zb9Var2 = ((kj3) obj2).a;
                zb9 zb9Var3 = new zb9(i2 + zb9Var2.d);
                zb9Var3.b(zb9Var);
                zb9Var3.b(zb9Var2);
                return new kj3(zb9Var3);
            case 3:
                return Boolean.valueOf(((bka) obj).a.a.r() == ((bka) obj2).a.a.r());
            case 4:
                return Boolean.valueOf(((bka) obj).a.a.r() == ((bka) obj2).a.a.r());
            case 5:
                i22 i22Var = (i22) obj;
                i22 i22Var2 = (i22) obj2;
                tf3 tf3VarK3 = i22Var.k();
                Long lValueOf = tf3VarK3 != null ? Long.valueOf(tf3VarK3.n()) : null;
                tf3 tf3VarK4 = i22Var2.k();
                if (hhd.f(lValueOf, tf3VarK4 != null ? Long.valueOf(tf3VarK4.n()) : null) && i22Var.F() == i22Var2.F() && hhd.f(i22Var.o(), i22Var2.o()) && i22Var.e() == i22Var2.e()) {
                    if ((i22Var.U() || ((tf3VarK2 = i22Var.k()) != null && tf3VarK2.u())) == (i22Var2.U() || ((tf3VarK = i22Var2.k()) != null && tf3VarK.u()))) {
                        i22Var.i0();
                        CharSequence charSequence = i22Var.B0;
                        i22Var2.i0();
                        if (hhd.f(charSequence, i22Var2.B0)) {
                            i22Var.h0();
                            CharSequence charSequence2 = i22Var.y0;
                            i22Var2.h0();
                            if (hhd.f(charSequence2, i22Var2.y0)) {
                                fj0 fj0Var = fj0.b;
                                ej0 ej0Var = ej0.a;
                                if (hhd.f(i22Var.f(fj0Var, ej0Var), i22Var2.f(fj0Var, ej0Var))) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z3);
            case 6:
                udd.q((String) obj, (String) obj2);
                return jue.a;
            case 7:
                zb9 zb9Var4 = ((kj3) obj).a;
                int i3 = zb9Var4.d;
                zb9 zb9Var5 = ((kj3) obj2).a;
                zb9 zb9Var6 = new zb9(i3 + zb9Var5.d);
                zb9Var6.b(zb9Var4);
                zb9Var6.b(zb9Var5);
                return new kj3(zb9Var6);
            case 8:
                return obj;
            case 9:
                return new ca3(obj, obj2);
            case 10:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 11:
                return ((hu3) obj).plus((fu3) obj2);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ((hu3) obj).plus((fu3) obj2);
            case 13:
                return Boolean.valueOf(((ixe) obj2).a <= ((ixe) obj).a);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return Boolean.valueOf(hhd.f(obj, obj2));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return Integer.valueOf(pfa.f(((xm8) obj).a.o, ((xm8) obj2).a.o));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                wh8 wh8Var = (wh8) obj2;
                boolean z6 = ((wh8) obj) instanceof wh8;
                wh8 wh8Var2 = wh8.a;
                if (z6 || (wh8Var instanceof wh8)) {
                    return wh8Var2;
                }
                if (wh8Var.equals(wh8Var2)) {
                    throw new IllegalStateException("Unreachable");
                }
                throw new NoWhenBranchMatchedException();
            case LangUtils.HASH_SEED /* 17 */:
                return new az6(az6.a(((Integer) obj).intValue(), ((uv6) obj2).a));
            case 18:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() == list2.size()) {
                    Iterator it = list.iterator();
                    int i4 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                p23.G();
                                throw null;
                            }
                            pi2 pi2Var = (pi2) next;
                            pi2 pi2Var2 = (pi2) list2.get(i4);
                            if (pi2Var.a == pi2Var2.a && hhd.f(pi2Var.c, pi2Var2.c)) {
                                CharSequence charSequence3 = pi2Var.X;
                                int i6 = charSequence3 instanceof Spanned ? xie.i((Spanned) charSequence3) : charSequence3.hashCode();
                                CharSequence charSequence4 = pi2Var2.X;
                                if (i6 == (charSequence4 instanceof Spanned ? xie.i((Spanned) charSequence4) : charSequence4.hashCode()) && hhd.f(pi2Var.Y, pi2Var2.Y) && hhd.f(pi2Var.w0, pi2Var2.w0) && pi2Var.z0 == pi2Var2.z0 && pi2Var.A0 == pi2Var2.A0 && pi2Var.B0 == pi2Var2.B0 && pi2Var.C0 == pi2Var2.C0 && pi2Var.D0 == pi2Var2.D0 && pi2Var.E0 == pi2Var2.E0 && pi2Var.F0 == pi2Var2.F0 && hhd.f(pi2Var.G0, pi2Var2.G0) && hhd.f(pi2Var.b, pi2Var2.b) && pi2Var.H0 == pi2Var2.H0) {
                                    i4 = i5;
                                }
                            }
                        } else {
                            z2 = true;
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 19:
                zb9 zb9Var7 = ((kj3) obj).a;
                int i7 = zb9Var7.d;
                zb9 zb9Var8 = ((kj3) obj2).a;
                zb9 zb9Var9 = new zb9(i7 + zb9Var8.d);
                zb9Var9.b(zb9Var7);
                zb9Var9.b(zb9Var8);
                return new kj3(zb9Var9);
            case 20:
                k77[] k77VarArr = PickerChatsTabWidget.z0;
                return jue.a;
            case 21:
                k77[] k77VarArr2 = PickerChatsTabWidget2.C0;
                return jue.a;
            case 22:
                i22 i22Var3 = (i22) obj;
                i22 i22Var4 = (i22) obj2;
                if (hhd.f(i22Var3.X, i22Var4.X) && i22Var3.u() == i22Var4.u()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 23:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return jue.a;
            case 25:
                return jue.a;
            case 26:
                long j = ((t1d) obj).a;
                long j2 = ((t1d) obj2).a;
                if (j > j2) {
                    i = -1;
                } else if (j != j2) {
                    i = 1;
                }
                return Integer.valueOf(i);
            case 27:
                return Boolean.valueOf(((wve) obj2).e <= ((wve) obj).e);
            case 28:
                return ThreadContextKt.countAll$lambda$0(obj, (fu3) obj2);
            default:
                return ThreadContextKt.findOne$lambda$1((zhe) obj, (fu3) obj2);
        }
    }
}
