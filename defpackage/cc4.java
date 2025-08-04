package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class cc4 {
    public final /* synthetic */ int a;
    public int b;
    public final List c;

    public /* synthetic */ cc4(List list, int i, int i2) {
        this.a = i2;
        this.b = i;
        this.c = list;
    }

    public qse a(int i, jj7 jj7Var) {
        if (i != 2) {
            String str = (String) jj7Var.a;
            if (i == 3 || i == 4) {
                return new xna(new a89(str));
            }
            if (i == 21) {
                return new xna(new uq4(2));
            }
            if (i == 27) {
                if (f(4)) {
                    return null;
                }
                return new xna(new nd6(new d4b(c(jj7Var)), f(1), f(8)));
            }
            if (i == 36) {
                return new xna(new pd6(new d4b(c(jj7Var))));
            }
            if (i == 89) {
                return new xna(new uq4(0, (List) jj7Var.b));
            }
            if (i != 138) {
                if (i == 172) {
                    return new xna(new t3(str, 1));
                }
                if (i == 257) {
                    return new ltc(new it4("application/vnd.dvb.ait"));
                }
                if (i == 134) {
                    if (f(16)) {
                        return null;
                    }
                    return new ltc(new it4("application/x-scte35"));
                }
                if (i != 135) {
                    switch (i) {
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            if (!f(2)) {
                                break;
                            }
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            if (!f(2)) {
                                break;
                            }
                            break;
                        default:
                            switch (i) {
                                case 130:
                                    if (!f(64)) {
                                    }
                                    break;
                            }
                    }
                    return null;
                }
                return new xna(new t3(str, 0));
            }
            return new xna(new lp4(str));
        }
        return new xna(new fd6(new v2b(c(jj7Var))));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.rse b(int r6, defpackage.di9 r7) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc4.b(int, di9):rse");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    public List c(jj7 jj7Var) {
        String str;
        int i;
        boolean zF = f(32);
        List list = this.c;
        if (zF) {
            return list;
        }
        yze yzeVar = new yze((byte[]) jj7Var.c);
        ArrayList arrayList = list;
        while (yzeVar.c() > 0) {
            int iV = yzeVar.v();
            int iV2 = yzeVar.b + yzeVar.v();
            if (iV == 134) {
                arrayList = new ArrayList();
                int iV3 = yzeVar.v() & 31;
                for (int i2 = 0; i2 < iV3; i2++) {
                    String strT = yzeVar.t(3, f22.c);
                    int iV4 = yzeVar.v();
                    boolean z = (iV4 & 128) != 0;
                    if (z) {
                        i = iV4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bV = (byte) yzeVar.v();
                    yzeVar.I(1);
                    List listSingletonList = z ? Collections.singletonList((bV & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    tu5 tu5Var = new tu5();
                    tu5Var.k = str;
                    tu5Var.c = strT;
                    tu5Var.C = i;
                    tu5Var.m = listSingletonList;
                    arrayList.add(new vu5(tu5Var));
                }
            }
            yzeVar.H(iV2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    public List d(di9 di9Var) {
        String str;
        int i;
        boolean zF = f(32);
        List list = this.c;
        if (zF) {
            return list;
        }
        ija ijaVar = new ija((byte[]) di9Var.d);
        ArrayList arrayList = list;
        while (ijaVar.a() > 0) {
            int iU = ijaVar.u();
            int iU2 = ijaVar.b + ijaVar.u();
            if (iU == 134) {
                arrayList = new ArrayList();
                int iU3 = ijaVar.u() & 31;
                for (int i2 = 0; i2 < iU3; i2++) {
                    String strS = ijaVar.s(3, f22.c);
                    int iU4 = ijaVar.u();
                    boolean z = (iU4 & 128) != 0;
                    if (z) {
                        i = iU4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bU = (byte) ijaVar.u();
                    ijaVar.H(1);
                    List listSingletonList = z ? Collections.singletonList((bU & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    uu5 uu5Var = new uu5();
                    uu5Var.m = c49.l(str);
                    uu5Var.d = strS;
                    uu5Var.F = i;
                    uu5Var.p = listSingletonList;
                    arrayList.add(new xu5(uu5Var));
                }
            }
            ijaVar.G(iU2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    public boolean e() {
        return this.b < this.c.size();
    }

    public boolean f(int i) {
        switch (this.a) {
            case 0:
                if ((this.b & i) != 0) {
                }
                break;
            default:
                if ((this.b & i) != 0) {
                }
                break;
        }
        return false;
    }

    public cc4(ArrayList arrayList) {
        this.a = 2;
        this.c = arrayList;
    }
}
