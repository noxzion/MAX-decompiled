package defpackage;

import android.util.Size;
import java.util.Comparator;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class xb4 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ xb4(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        g63 g63VarC = g63.a;
        switch (this.a) {
            case 0:
                yb4 yb4Var = (yb4) obj;
                yb4 yb4Var2 = (yb4) obj2;
                kga kgaVarB = (yb4Var.X && yb4Var.w0) ? ac4.f : ac4.f.b();
                int i = yb4Var.x0;
                return g63VarC.c(Integer.valueOf(i), Integer.valueOf(yb4Var2.x0), yb4Var.Y.K0 ? ac4.f.b() : ac4.g).c(Integer.valueOf(yb4Var.y0), Integer.valueOf(yb4Var2.y0), kgaVarB).c(Integer.valueOf(i), Integer.valueOf(yb4Var2.x0), kgaVarB).f();
            case 1:
                zb4 zb4Var = (zb4) obj;
                zb4 zb4Var2 = (zb4) obj2;
                kga kgaVarB2 = (zb4Var.X && zb4Var.w0) ? bc4.j : bc4.j.b();
                boolean z = zb4Var.Y.y;
                int i2 = zb4Var.y0;
                if (z) {
                    g63VarC = g63VarC.c(Integer.valueOf(i2), Integer.valueOf(zb4Var2.y0), bc4.j.b());
                }
                return g63VarC.c(Integer.valueOf(zb4Var.z0), Integer.valueOf(zb4Var2.z0), kgaVarB2).c(Integer.valueOf(i2), Integer.valueOf(zb4Var2.y0), kgaVarB2).f();
            case 2:
                long j = ((zj4) obj).c;
                long j2 = ((zj4) obj2).c;
                int i3 = oze.a;
                if (j < j2) {
                    return -1;
                }
                return j == j2 ? 0 : 1;
            case 3:
                return pfa.f(((jv0) obj).c, ((jv0) obj2).c);
            case 4:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    byte b = bArr[i4];
                    byte b2 = bArr2[i4];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 5:
                return hhd.p(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 6:
                vv0 vv0Var = (vv0) obj;
                vv0 vv0Var2 = (vv0) obj2;
                long j3 = vv0Var.Y;
                long j4 = vv0Var2.Y;
                if (j3 - j4 == 0) {
                    return vv0Var.compareTo(vv0Var2);
                }
                return j3 < j4 ? -1 : 1;
            case 7:
                wv0 wv0Var = (wv0) obj;
                wv0 wv0Var2 = (wv0) obj2;
                long j5 = wv0Var.Y;
                long j6 = wv0Var2.Y;
                if (j5 - j6 == 0) {
                    return wv0Var.compareTo(wv0Var2);
                }
                return j5 < j6 ? -1 : 1;
            case 8:
                prc prcVar = (prc) obj;
                prc prcVar2 = (prc) obj2;
                if (prcVar2 == null) {
                    prcVar.getClass();
                } else {
                    i22 i22Var = prcVar.o;
                    i22 i22Var2 = prcVar2.o;
                    if (i22Var != null && i22Var2 != null) {
                        return Long.compare(i22Var2.l(), i22Var.l());
                    }
                    if (i22Var != null && i22Var2 == null) {
                        return -1;
                    }
                }
                return 0;
            case 9:
                xr8 xr8Var = (xr8) obj;
                xr8 xr8Var2 = (xr8) obj2;
                int iO = hhd.o(xr8Var2.b, xr8Var.b);
                if (iO == 0) {
                    return xr8Var.a.b.a.toString().compareTo(xr8Var2.a.b.a.toString());
                }
                return iO;
            case 10:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
            case 11:
                return hhd.p(((Long) obj2).longValue(), ((Long) obj).longValue());
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                rg6 rg6Var = (rg6) obj;
                rg6 rg6Var2 = (rg6) obj2;
                int iF = gp0.f(Long.valueOf(rg6Var2.getC()), Long.valueOf(rg6Var.getC()));
                return iF != 0 ? iF : gp0.f(Long.valueOf(rg6Var.getA()), Long.valueOf(rg6Var2.getA()));
            case 13:
                return ((z80) obj).a.compareTo(((z80) obj2).a);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return hhd.o(((rjb) obj).a.ordinal(), ((rjb) obj2).a.ordinal());
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                vyb vybVar = (vyb) obj;
                vyb vybVar2 = (vyb) obj2;
                if (vybVar == null || vybVar2 == null) {
                    return 0;
                }
                return vybVar2.getCount() - vybVar.getCount();
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return pfa.f(((i22) obj2).b.Z, ((i22) obj).b.Z);
            case LangUtils.HASH_SEED /* 17 */:
                p62 p62Var = (p62) obj;
                p62 p62Var2 = (p62) obj2;
                long j7 = p62Var.c.a().e;
                long j8 = p62Var2.c.a().e;
                if (j7 == 0) {
                    j7 = Long.MAX_VALUE;
                }
                if (j8 == 0) {
                    j8 = Long.MAX_VALUE;
                }
                int iP = hhd.p(j8, j7);
                if (iP != 0) {
                    return iP;
                }
                int iP2 = hhd.p(p62Var2.c.k, p62Var.c.k);
                if (iP2 != 0) {
                    return iP2;
                }
                int iP3 = hhd.p(p62Var2.b, p62Var.b);
                return iP3 != 0 ? iP3 : hhd.o(p62Var2.hashCode(), p62Var.hashCode());
            case 18:
                return ((ujd) obj).a - ((ujd) obj2).a;
            case 19:
                return ((vjd) obj).a - ((vjd) obj2).a;
            case 20:
                return Float.compare(((ujd) obj).c, ((ujd) obj2).c);
            case 21:
                return Float.compare(((vjd) obj).c, ((vjd) obj2).c);
            case 22:
                akd akdVar = (akd) obj;
                akd akdVar2 = (akd) obj2;
                return g63VarC.b(akdVar.a, akdVar2.a).b(akdVar.b, akdVar2.b).a(akdVar.c, akdVar2.c).f();
            case 23:
                cmd cmdVar = (cmd) obj;
                cmd cmdVar2 = (cmd) obj2;
                int iCompare = Integer.compare(cmdVar2.b, cmdVar.b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = cmdVar.c.compareTo(cmdVar2.c);
                return iCompareTo != 0 ? iCompareTo : cmdVar.d.compareTo(cmdVar2.d);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                cmd cmdVar3 = (cmd) obj;
                cmd cmdVar4 = (cmd) obj2;
                int iCompare2 = Integer.compare(cmdVar4.a, cmdVar3.a);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo2 = cmdVar4.c.compareTo(cmdVar3.c);
                return iCompareTo2 != 0 ? iCompareTo2 : cmdVar4.d.compareTo(cmdVar3.d);
            case 25:
                return ((ioa) obj2).a().compareTo(((ioa) obj).a());
            case 26:
                return Integer.compare(((ooe) obj).Y, ((ooe) obj2).Y);
            case 27:
                return Integer.compare(((kqf) obj).a.b, ((kqf) obj2).a.b);
            case 28:
                return Integer.compare(((lqf) obj).a.b, ((lqf) obj2).a.b);
            default:
                return Long.compare(((iqf) obj).b, ((iqf) obj2).b);
        }
    }
}
