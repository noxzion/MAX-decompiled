package defpackage;

import android.util.Pair;
import androidx.media3.common.ParserException;

/* loaded from: classes.dex */
public abstract class zx {
    public static final byte[] a;

    static {
        int i = oze.a;
        a = "OpusHead".getBytes(f22.c);
    }

    public static tx a(int i, ija ijaVar) {
        ijaVar.G(i + 12);
        ijaVar.H(1);
        b(ijaVar);
        ijaVar.H(2);
        int iU = ijaVar.u();
        if ((iU & 128) != 0) {
            ijaVar.H(2);
        }
        if ((iU & 64) != 0) {
            ijaVar.H(ijaVar.u());
        }
        if ((iU & 32) != 0) {
            ijaVar.H(2);
        }
        ijaVar.H(1);
        b(ijaVar);
        String strD = c49.d(ijaVar.u());
        if ("audio/mpeg".equals(strD) || "audio/vnd.dts".equals(strD) || "audio/vnd.dts.hd".equals(strD)) {
            return new tx(strD, (byte[]) null, -1L, -1L);
        }
        ijaVar.H(4);
        long jW = ijaVar.w();
        long jW2 = ijaVar.w();
        ijaVar.H(1);
        int iB = b(ijaVar);
        byte[] bArr = new byte[iB];
        ijaVar.e(0, bArr, iB);
        return new tx(strD, bArr, jW2 > 0 ? jW2 : -1L, jW > 0 ? jW : -1L);
    }

    public static int b(ija ijaVar) {
        int iU = ijaVar.u();
        int i = iU & 127;
        while ((iU & 128) == 128) {
            iU = ijaVar.u();
            i = (i << 7) | (iU & 127);
        }
        return i;
    }

    public static v79 c(ija ijaVar) {
        long jO;
        long jO2;
        ijaVar.G(8);
        if (rx.t(ijaVar.g()) == 0) {
            jO = ijaVar.w();
            jO2 = ijaVar.w();
        } else {
            jO = ijaVar.o();
            jO2 = ijaVar.o();
        }
        return new v79(jO, jO2, ijaVar.w());
    }

    public static Pair d(ija ijaVar, int i, int i2) throws ParserException {
        Integer num;
        roe roeVar;
        Pair pairCreate;
        int i3;
        int i4;
        byte[] bArr;
        int i5 = ijaVar.b;
        while (i5 - i < i2) {
            ijaVar.G(i5);
            int iG = ijaVar.g();
            oyb.e("childAtomSize must be positive", iG > 0);
            if (ijaVar.g() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                String strS = null;
                Integer numValueOf = null;
                while (i6 - i5 < iG) {
                    ijaVar.G(i6);
                    int iG2 = ijaVar.g();
                    int iG3 = ijaVar.g();
                    if (iG3 == 1718775137) {
                        numValueOf = Integer.valueOf(ijaVar.g());
                    } else if (iG3 == 1935894637) {
                        ijaVar.H(4);
                        strS = ijaVar.s(4, f22.c);
                    } else if (iG3 == 1935894633) {
                        i8 = i6;
                        i7 = iG2;
                    }
                    i6 += iG2;
                }
                if ("cenc".equals(strS) || "cbc1".equals(strS) || "cens".equals(strS) || "cbcs".equals(strS)) {
                    oyb.e("frma atom is mandatory", numValueOf != null);
                    oyb.e("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = numValueOf;
                            roeVar = null;
                            break;
                        }
                        ijaVar.G(i9);
                        int iG4 = ijaVar.g();
                        if (ijaVar.g() == 1952804451) {
                            int iT = rx.t(ijaVar.g());
                            ijaVar.H(1);
                            if (iT == 0) {
                                ijaVar.H(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int iU = ijaVar.u();
                                int i10 = (iU & 240) >> 4;
                                i3 = iU & 15;
                                i4 = i10;
                            }
                            boolean z = ijaVar.u() == 1;
                            int iU2 = ijaVar.u();
                            byte[] bArr2 = new byte[16];
                            ijaVar.e(0, bArr2, 16);
                            if (z && iU2 == 0) {
                                int iU3 = ijaVar.u();
                                byte[] bArr3 = new byte[iU3];
                                ijaVar.e(0, bArr3, iU3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = numValueOf;
                            roeVar = new roe(z, strS, iU2, bArr2, i4, i3, bArr);
                        } else {
                            i9 += iG4;
                        }
                    }
                    oyb.e("tenc atom is mandatory", roeVar != null);
                    int i11 = oze.a;
                    pairCreate = Pair.create(num, roeVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iG;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0ad7  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0aff  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0c5d  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0c5f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.wx e(defpackage.ija r59, int r60, int r61, java.lang.String r62, defpackage.xn4 r63, boolean r64) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 3892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zx.e(ija, int, int, java.lang.String, xn4, boolean):wx");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dd, code lost:
    
        r6 = -9223372036854775807L;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x089a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0547 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList f(defpackage.ox r45, defpackage.r66 r46, long r47, defpackage.xn4 r49, boolean r50, boolean r51, defpackage.e26 r52) {
        /*
            Method dump skipped, instructions count: 2212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zx.f(ox, r66, long, xn4, boolean, boolean, e26):java.util.ArrayList");
    }
}
