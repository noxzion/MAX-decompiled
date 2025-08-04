package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class mg7 implements vc0 {
    public final ws6 a;
    public final int b;

    public mg7(int i, e8c e8cVar) {
        this.b = i;
        this.a = e8cVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static mg7 b(int i, ija ijaVar) {
        String str;
        vc0 yc0Var;
        int i2;
        int i3 = 4;
        ete.l(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = ijaVar.c;
        int i5 = 0;
        int i6 = -2;
        int i7 = 0;
        while (ijaVar.a() > 8) {
            int i8 = ijaVar.i();
            int i9 = ijaVar.b + ijaVar.i();
            ijaVar.F(i9);
            if (i8 != 1414744396) {
                gzd gzdVar = null;
                switch (i8) {
                    case 1718776947:
                        if (i6 == 2) {
                            ijaVar.H(i3);
                            int i10 = ijaVar.i();
                            int i11 = ijaVar.i();
                            ijaVar.H(i3);
                            int i12 = ijaVar.i();
                            switch (i12) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str == null) {
                                us8.l(i12, "Ignoring track with unsupported compression ");
                            } else {
                                uu5 uu5Var = new uu5();
                                uu5Var.s = i10;
                                uu5Var.t = i11;
                                uu5Var.d(str);
                                gzdVar = new gzd(new xu5(uu5Var));
                            }
                        } else if (i6 == 1) {
                            int iN = ijaVar.n();
                            String str2 = iN != 1 ? iN != 85 ? iN != 255 ? iN != 8192 ? iN != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                            if (str2 == null) {
                                us8.l(iN, "Ignoring track with unsupported format tag ");
                            } else {
                                int iN2 = ijaVar.n();
                                int i13 = ijaVar.i();
                                ijaVar.H(6);
                                int iC = oze.C(ijaVar.n());
                                int iN3 = ijaVar.a() > 0 ? ijaVar.n() : i5;
                                byte[] bArr = new byte[iN3];
                                ijaVar.e(i5, bArr, iN3);
                                uu5 uu5Var2 = new uu5();
                                uu5Var2.m = c49.l(str2);
                                uu5Var2.A = iN2;
                                uu5Var2.B = i13;
                                if ("audio/raw".equals(str2) && iC != 0) {
                                    uu5Var2.C = iC;
                                }
                                if ("audio/mp4a-latm".equals(str2) && iN3 > 0) {
                                    uu5Var2.p = ws6.n(bArr);
                                }
                                gzdVar = new gzd(new xu5(uu5Var2));
                            }
                        } else {
                            ez3.j0("Ignoring strf box for unsupported track type: " + oze.H(i6));
                        }
                        yc0Var = gzdVar;
                        break;
                    case 1751742049:
                        int i14 = ijaVar.i();
                        ijaVar.H(8);
                        int i15 = ijaVar.i();
                        int i16 = ijaVar.i();
                        ijaVar.H(i3);
                        ijaVar.i();
                        ijaVar.H(12);
                        yc0Var = new yc0(i14, i15, i16);
                        break;
                    case 1752331379:
                        int i17 = ijaVar.i();
                        ijaVar.H(12);
                        ijaVar.i();
                        int i18 = ijaVar.i();
                        int i19 = ijaVar.i();
                        ijaVar.H(i3);
                        int i20 = ijaVar.i();
                        int i21 = ijaVar.i();
                        ijaVar.H(8);
                        yc0Var = new zc0(i17, i18, i19, i20, i21);
                        break;
                    case 1852994675:
                        yc0Var = new jzd(ijaVar.s(ijaVar.a(), f22.c));
                        break;
                    default:
                        yc0Var = gzdVar;
                        break;
                }
            } else {
                yc0Var = b(ijaVar.i(), ijaVar);
            }
            if (yc0Var != null) {
                if (yc0Var.getType() == 1752331379) {
                    int i22 = ((zc0) yc0Var).a;
                    if (i22 == 1935960438) {
                        i6 = 2;
                    } else if (i22 != 1935963489) {
                        if (i22 != 1937012852) {
                            ez3.j0("Found unsupported streamType fourCC: " + Integer.toHexString(i22));
                            i2 = -1;
                        } else {
                            i2 = 3;
                        }
                        i6 = i2;
                    } else {
                        i6 = 1;
                    }
                }
                int i23 = i7 + 1;
                if (objArrCopyOf.length < i23) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, ms6.h(objArrCopyOf.length, i23));
                }
                objArrCopyOf[i7] = yc0Var;
                i7 = i23;
            }
            ijaVar.G(i9);
            ijaVar.F(i4);
            i3 = 4;
            i5 = 0;
        }
        return new mg7(i, ws6.h(i7, objArrCopyOf));
    }

    public final vc0 a(Class cls) {
        po5 po5VarListIterator = this.a.listIterator(0);
        while (po5VarListIterator.hasNext()) {
            vc0 vc0Var = (vc0) po5VarListIterator.next();
            if (vc0Var.getClass() == cls) {
                return vc0Var;
            }
        }
        return null;
    }

    @Override // defpackage.vc0
    public final int getType() {
        return this.b;
    }
}
