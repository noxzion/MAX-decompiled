package defpackage;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;

/* loaded from: classes.dex */
public abstract class yx {
    public static final byte[] a;

    static {
        int i = mze.a;
        a = "OpusHead".getBytes(f22.c);
    }

    public static Pair a(int i, yze yzeVar) {
        yzeVar.H(i + 12);
        yzeVar.I(1);
        b(yzeVar);
        yzeVar.I(2);
        int iV = yzeVar.v();
        if ((iV & 128) != 0) {
            yzeVar.I(2);
        }
        if ((iV & 64) != 0) {
            yzeVar.I(yzeVar.A());
        }
        if ((iV & 32) != 0) {
            yzeVar.I(2);
        }
        yzeVar.I(1);
        b(yzeVar);
        String strD = b49.d(yzeVar.v());
        if ("audio/mpeg".equals(strD) || "audio/vnd.dts".equals(strD) || "audio/vnd.dts.hd".equals(strD)) {
            return Pair.create(strD, null);
        }
        yzeVar.I(12);
        yzeVar.I(1);
        int iB = b(yzeVar);
        byte[] bArr = new byte[iB];
        yzeVar.g(0, bArr, iB);
        return Pair.create(strD, bArr);
    }

    public static int b(yze yzeVar) {
        int iV = yzeVar.v();
        int i = iV & 127;
        while ((iV & 128) == 128) {
            iV = yzeVar.v();
            i = (i << 7) | (iV & 127);
        }
        return i;
    }

    public static Pair c(yze yzeVar, int i, int i2) throws ParserException {
        Integer num;
        qoe qoeVar;
        Pair pairCreate;
        int i3;
        int i4;
        byte[] bArr;
        int i5 = yzeVar.b;
        while (i5 - i < i2) {
            yzeVar.H(i5);
            int iH = yzeVar.h();
            swb.f("childAtomSize must be positive", iH > 0);
            if (yzeVar.h() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                String strT = null;
                Integer numValueOf = null;
                while (i6 - i5 < iH) {
                    yzeVar.H(i6);
                    int iH2 = yzeVar.h();
                    int iH3 = yzeVar.h();
                    if (iH3 == 1718775137) {
                        numValueOf = Integer.valueOf(yzeVar.h());
                    } else if (iH3 == 1935894637) {
                        yzeVar.I(4);
                        strT = yzeVar.t(4, f22.c);
                    } else if (iH3 == 1935894633) {
                        i8 = i6;
                        i7 = iH2;
                    }
                    i6 += iH2;
                }
                if ("cenc".equals(strT) || "cbc1".equals(strT) || "cens".equals(strT) || "cbcs".equals(strT)) {
                    swb.f("frma atom is mandatory", numValueOf != null);
                    swb.f("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = numValueOf;
                            qoeVar = null;
                            break;
                        }
                        yzeVar.H(i9);
                        int iH4 = yzeVar.h();
                        if (yzeVar.h() == 1952804451) {
                            int iS = rx.s(yzeVar.h());
                            yzeVar.I(1);
                            if (iS == 0) {
                                yzeVar.I(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int iV = yzeVar.v();
                                int i10 = (iV & 240) >> 4;
                                i3 = iV & 15;
                                i4 = i10;
                            }
                            boolean z = yzeVar.v() == 1;
                            int iV2 = yzeVar.v();
                            byte[] bArr2 = new byte[16];
                            yzeVar.g(0, bArr2, 16);
                            if (z && iV2 == 0) {
                                int iV3 = yzeVar.v();
                                byte[] bArr3 = new byte[iV3];
                                yzeVar.g(0, bArr3, iV3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = numValueOf;
                            qoeVar = new qoe(z, strT, iV2, bArr2, i4, i3, bArr);
                        } else {
                            i9 += iH4;
                        }
                    }
                    swb.f("tenc atom is mandatory", qoeVar != null);
                    int i11 = mze.a;
                    pairCreate = Pair.create(num, qoeVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iH;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x045f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.cpe d(defpackage.moe r41, defpackage.nx r42, defpackage.q66 r43) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 1311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx.d(moe, nx, q66):cpe");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00da, code lost:
    
        r13 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:324:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0cce  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0d40  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0d47  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0d49  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList e(defpackage.nx r70, defpackage.q66 r71, long r72, defpackage.wn4 r74, boolean r75, boolean r76, defpackage.e26 r77) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 3501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx.e(nx, q66, long, wn4, boolean, boolean, e26):java.util.ArrayList");
    }
}
