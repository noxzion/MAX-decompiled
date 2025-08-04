package defpackage;

import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class yz implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ yz(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 28;
        int i2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            case 1:
                return ((vu5) obj2).w0 - ((vu5) obj).w0;
            case 2:
                return ((xu5) obj2).i - ((xu5) obj).i;
            case 3:
                gj0 gj0Var = (gj0) obj;
                gj0 gj0Var2 = (gj0) obj2;
                int iCompare = Integer.compare(gj0Var.c, gj0Var2.c);
                return iCompare != 0 ? iCompare : gj0Var.b.compareTo(gj0Var2.b);
            case 4:
                hj0 hj0Var = (hj0) obj;
                hj0 hj0Var2 = (hj0) obj2;
                int iCompare2 = Integer.compare(hj0Var.c, hj0Var2.c);
                return iCompare2 != 0 ? iCompare2 : hj0Var.b.compareTo(hj0Var2.b);
            case 5:
                long j = ((lp1) obj).d.c;
                long j2 = ((lp1) obj2).d.c;
                if (j < j2) {
                    return 1;
                }
                return j == j2 ? 0 : -1;
            case 6:
                return Long.compare(((xm8) obj2).getC(), ((xm8) obj).getC());
            case 7:
                return Integer.compare(((sx1) obj2).b, ((sx1) obj).b);
            case 8:
                return Integer.compare(((tx1) obj2).b, ((tx1) obj).b);
            case 9:
                i22 i22Var = (i22) obj;
                i22 i22Var2 = (i22) obj2;
                int iF = pfa.f(i22Var2.b.a().e, i22Var.b.a().e);
                return iF != 0 ? iF : pfa.f(i22Var2.n(), i22Var.n());
            case 10:
                i22 i22Var3 = (i22) obj;
                i22Var3.getClass();
                return pfa.f(((i22) obj2).n(), i22Var3.n());
            case 11:
                long j3 = ((vo8) obj).b;
                long j4 = ((vo8) obj2).b;
                if (j3 < j4) {
                    return -1;
                }
                return j3 == j4 ? 0 : 1;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                long j5 = ((vo8) obj2).o;
                long j6 = ((vo8) obj).o;
                if (j5 < j6) {
                    return -1;
                }
                return j6 == j5 ? 0 : 1;
            case 13:
                rg6 rg6Var = (rg6) obj;
                rg6 rg6Var2 = (rg6) obj2;
                int iF2 = gp0.f(Long.valueOf(rg6Var2.getC()), Long.valueOf(rg6Var.getC()));
                return iF2 != 0 ? iF2 : gp0.f(Long.valueOf(rg6Var.getA()), Long.valueOf(rg6Var2.getA()));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return hhd.p(((Long) obj2).longValue(), ((Long) obj).longValue());
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return 0;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return Long.compare(((h62) obj).a, ((h62) obj2).a);
            case LangUtils.HASH_SEED /* 17 */:
                return ((vgc) obj2).f - ((vgc) obj).f;
            case 18:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 19:
                Integer num3 = (Integer) obj;
                Integer num4 = (Integer) obj2;
                if (num3.intValue() == -1) {
                    return num4.intValue() == -1 ? 0 : -1;
                }
                if (num4.intValue() == -1) {
                    return 1;
                }
                return num3.intValue() - num4.intValue();
            case 20:
                kga kgaVar = ac4.f;
                return 0;
            case 21:
                return Integer.compare(((ib4) ((List) obj).get(0)).Y, ((ib4) ((List) obj2).get(0)).Y);
            case 22:
                List list = (List) obj;
                List list2 = (List) obj2;
                return e63.g(yb4.c((yb4) Collections.max(list, new yz(i)), (yb4) Collections.max(list2, new yz(i)))).a(list.size(), list2.size()).c((yb4) Collections.max(list, new xb4(i3)), (yb4) Collections.max(list2, new xb4(i3)), new xb4(i3)).f();
            case 23:
                return ((hb4) Collections.max((List) obj)).compareTo((hb4) Collections.max((List) obj2));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return ((gb4) Collections.max((List) obj)).compareTo((gb4) Collections.max((List) obj2));
            case 25:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                return e63.g(zb4.c((zb4) Collections.max(list3, new yqf(i2)), (zb4) Collections.max(list4, new yqf(i2)))).a(list3.size(), list4.size()).c((zb4) Collections.max(list3, new xb4(i2)), (zb4) Collections.max(list4, new xb4(i2)), new xb4(i2)).f();
            case 26:
                return ((rb4) ((List) obj).get(0)).compareTo((rb4) ((List) obj2).get(0));
            case 27:
                return ((sb4) ((List) obj).get(0)).compareTo((sb4) ((List) obj2).get(0));
            default:
                return yb4.c((yb4) obj, (yb4) obj2);
        }
    }
}
