package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;

/* loaded from: classes2.dex */
public final class kv2 implements s52, u1e {
    public static final byte[] w0 = {0, 7, 8, 15};
    public static final byte[] x0 = {0, 119, -120, -1};
    public static final byte[] y0 = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object X;
    public Object Y;
    public Object Z;
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Comparable a(defpackage.kv2 r4, long r5, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof defpackage.fv2
            if (r0 == 0) goto L16
            r0 = r7
            fv2 r0 = (defpackage.fv2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            fv2 r0 = new fv2
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r7 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r5 = r0.X
            kv2 r4 = r0.o
            defpackage.wx3.H(r7)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            goto L56
        L2e:
            r7 = move-exception
            goto L5a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            defpackage.wx3.H(r7)
            java.lang.Object r7 = r4.c     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            t97 r7 = (defpackage.t97) r7     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            java.lang.Object r7 = r7.getValue()     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            t52 r7 = (defpackage.t52) r7     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            dhd r7 = r7.x(r5)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r0.o = r4     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r0.X = r5     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r0.w0 = r3     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            java.lang.Object r7 = defpackage.e07.d(r7, r0)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            if (r7 != r1) goto L56
            goto L71
        L56:
            i22 r7 = (defpackage.i22) r7     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r1 = r7
            goto L71
        L5a:
            java.lang.Object r4 = r4.a
            java.lang.String r4 = (java.lang.String) r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "failed to fetch chat for chatId="
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            defpackage.udd.s(r4, r5, r7)
            r4 = 0
            r1 = r4
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv2.a(kv2, long, kotlin.coroutines.Continuation):java.lang.Comparable");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Comparable d(defpackage.kv2 r7, long r8, kotlin.coroutines.Continuation r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof defpackage.gv2
            if (r0 == 0) goto L16
            r0 = r10
            gv2 r0 = (defpackage.gv2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            gv2 r0 = new gv2
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r8 = r0.X
            kv2 r7 = r0.o
            defpackage.wx3.H(r10)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            goto L6d
        L2e:
            r10 = move-exception
            goto L71
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            defpackage.wx3.H(r10)
            java.lang.Object r10 = r7.c     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            t97 r10 = (defpackage.t97) r10     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            java.lang.Object r10 = r10.getValue()     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            t52 r10 = (defpackage.t52) r10     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            v63 r2 = r10.f()     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            f52 r4 = new f52     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r5 = 1
            r4.<init>(r10, r8, r5)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            mv9 r5 = new mv9     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r6 = 2
            r5.<init>(r6, r4)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            o73 r4 = new o73     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r4.<init>(r5, r2)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            qmc r10 = r10.y     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            yhd r10 = r4.m(r10)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r0.o = r7     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r0.X = r8     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r0.w0 = r3     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            java.lang.Object r10 = defpackage.e07.d(r10, r0)     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            if (r10 != r1) goto L6d
            goto L88
        L6d:
            i22 r10 = (defpackage.i22) r10     // Catch: ru.ok.tamtam.exception.ChatNotFoundException -> L2e
            r1 = r10
            goto L88
        L71:
            java.lang.Object r7 = r7.a
            java.lang.String r7 = (java.lang.String) r7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "failed to fetch chat for serverId="
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            defpackage.udd.s(r7, r8, r10)
            r7 = 0
            r1 = r7
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv2.d(kv2, long, kotlin.coroutines.Continuation):java.lang.Comparable");
    }

    public static boolean e(ooe ooeVar, vu5 vu5Var) {
        return r1g.c(vu5Var.a, ooeVar.a) && r1g.c(vu5Var.b, ooeVar.b) && r1g.c(vu5Var.c, ooeVar.c) && vu5Var.F0 == ooeVar.o && vu5Var.G0 == ooeVar.X && vu5Var.w0 == ooeVar.Y;
    }

    public static byte[] f(int i, int i2, wx1 wx1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) wx1Var.i(i2);
        }
        return bArr;
    }

    public static int[] g() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = i(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = i(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] h() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = i(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = i(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = i(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = i(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = i(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int i(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022b A[LOOP:3: B:87:0x017a->B:116:0x022b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void n(byte[] r23, int[] r24, int r25, int r26, int r27, android.graphics.Paint r28, android.graphics.Canvas r29) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv2.n(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static hq4 o(wx1 wx1Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 8;
        int i8 = wx1Var.i(8);
        wx1Var.t(8);
        int i9 = 2;
        int i10 = i - 2;
        int i11 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] iArrG = g();
        int[] iArrH = h();
        while (i10 > 0) {
            int i12 = wx1Var.i(i7);
            int i13 = wx1Var.i(i7);
            int[] iArr2 = (i13 & 128) != 0 ? iArr : (i13 & 64) != 0 ? iArrG : iArrH;
            if ((i13 & 1) != 0) {
                i5 = wx1Var.i(i7);
                i6 = wx1Var.i(i7);
                i2 = wx1Var.i(i7);
                i4 = wx1Var.i(i7);
                i3 = i10 - 6;
            } else {
                int i14 = wx1Var.i(6) << i9;
                int i15 = wx1Var.i(4) << 4;
                i2 = wx1Var.i(4) << 4;
                i3 = i10 - 4;
                i4 = wx1Var.i(i9) << 6;
                i5 = i14;
                i6 = i15;
            }
            if (i5 == 0) {
                i6 = i11;
                i2 = i6;
                i4 = 255;
            }
            double d = i5;
            double d2 = i6 - 128;
            double d3 = i2 - 128;
            iArr2[i12] = i((byte) (255 - (i4 & 255)), oze.j((int) ((1.402d * d2) + d), 0, 255), oze.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), oze.j((int) ((d3 * 1.772d) + d), 0, 255));
            i10 = i3;
            i11 = 0;
            i8 = i8;
            iArrH = iArrH;
            i7 = 8;
            i9 = 2;
        }
        return new hq4(i8, iArr, iArrG, iArrH);
    }

    public static kq4 p(wx1 wx1Var) {
        byte[] bArr;
        int i = wx1Var.i(16);
        wx1Var.t(4);
        int i2 = wx1Var.i(2);
        boolean zH = wx1Var.h();
        wx1Var.t(1);
        byte[] bArr2 = oze.f;
        if (i2 != 1) {
            if (i2 == 0) {
                int i3 = wx1Var.i(16);
                int i4 = wx1Var.i(16);
                if (i3 > 0) {
                    bArr2 = new byte[i3];
                    wx1Var.l(i3, bArr2);
                }
                if (i4 > 0) {
                    bArr = new byte[i4];
                    wx1Var.l(i4, bArr);
                }
            }
            return new kq4(i, zH, bArr2, bArr);
        }
        wx1Var.t(wx1Var.i(8) * 16);
        bArr = bArr2;
        return new kq4(i, zH, bArr2, bArr);
    }

    @Override // defpackage.u1e
    public void Q(byte[] bArr, int i, int i2, t1e t1eVar, nf3 nf3Var) {
        sq4 sq4Var;
        xw3 xw3Var;
        int i3;
        char c;
        char c2;
        int i4;
        iq4 iq4Var;
        ArrayList arrayList;
        int i5;
        sq4 sq4Var2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        pq4 pq4Var;
        pq4 pq4Var2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 8;
        int i16 = 0;
        wx1 wx1Var = new wx1(bArr, i + i2, 2, (byte) 0);
        wx1Var.q(i);
        while (true) {
            int iB = wx1Var.b();
            sq4Var = (sq4) this.Y;
            if (iB >= 48 && wx1Var.i(i15) == 15) {
                int i17 = wx1Var.i(i15);
                int i18 = 16;
                int i19 = wx1Var.i(16);
                int i20 = wx1Var.i(16);
                int iF = wx1Var.f() + i20;
                if (i20 * 8 > wx1Var.b()) {
                    ez3.j0("Data field length exceeds limit");
                    wx1Var.t(wx1Var.b());
                } else {
                    switch (i17) {
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            if (i19 == sq4Var.a) {
                                lq4 lq4Var = (lq4) sq4Var.i;
                                wx1Var.i(i15);
                                int i21 = wx1Var.i(4);
                                int i22 = wx1Var.i(2);
                                wx1Var.t(2);
                                int i23 = i20 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i23 > 0) {
                                    int i24 = wx1Var.i(i15);
                                    wx1Var.t(i15);
                                    i23 -= 6;
                                    sparseArray.put(i24, new nq4(wx1Var.i(16), wx1Var.i(16)));
                                    i15 = 8;
                                }
                                lq4 lq4Var2 = new lq4(i21, i22, sparseArray);
                                if (i22 == 0) {
                                    if (lq4Var != null && lq4Var.a != i21) {
                                        sq4Var.i = lq4Var2;
                                        break;
                                    }
                                } else {
                                    sq4Var.i = lq4Var2;
                                    sq4Var.c.clear();
                                    sq4Var.d.clear();
                                    sq4Var.e.clear();
                                    break;
                                }
                            }
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            lq4 lq4Var3 = (lq4) sq4Var.i;
                            if (i19 == sq4Var.a && lq4Var3 != null) {
                                int i25 = wx1Var.i(i15);
                                wx1Var.t(4);
                                boolean zH = wx1Var.h();
                                wx1Var.t(3);
                                int i26 = wx1Var.i(16);
                                int i27 = wx1Var.i(16);
                                wx1Var.i(3);
                                int i28 = wx1Var.i(3);
                                wx1Var.t(2);
                                int i29 = wx1Var.i(i15);
                                int i30 = wx1Var.i(i15);
                                int i31 = wx1Var.i(4);
                                int i32 = wx1Var.i(2);
                                wx1Var.t(2);
                                int i33 = i20 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i33 > 0) {
                                    int i34 = wx1Var.i(i18);
                                    int i35 = wx1Var.i(2);
                                    wx1Var.i(2);
                                    int i36 = wx1Var.i(12);
                                    wx1Var.t(4);
                                    int i37 = wx1Var.i(12);
                                    int i38 = i33 - 6;
                                    if (i35 == 1 || i35 == 2) {
                                        wx1Var.i(i15);
                                        wx1Var.i(i15);
                                        i33 -= 8;
                                    } else {
                                        i33 = i38;
                                    }
                                    sparseArray2.put(i34, new rq4(i36, i37));
                                    i18 = 16;
                                }
                                pq4 pq4Var3 = new pq4(i25, zH, i26, i27, i28, i29, i30, i31, i32, sparseArray2);
                                SparseArray sparseArray3 = sq4Var.c;
                                if (lq4Var3.b == 0 && (pq4Var2 = (pq4) sparseArray3.get(i25)) != null) {
                                    int i39 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = pq4Var2.j;
                                        if (i39 < sparseArray4.size()) {
                                            pq4Var3.j.put(sparseArray4.keyAt(i39), (rq4) sparseArray4.valueAt(i39));
                                            i39++;
                                        }
                                    }
                                }
                                sparseArray3.put(pq4Var3.a, pq4Var3);
                                break;
                            }
                            break;
                        case 18:
                            if (i19 != sq4Var.a) {
                                if (i19 == sq4Var.b) {
                                    hq4 hq4VarO = o(wx1Var, i20);
                                    sq4Var.f.put(hq4VarO.a, hq4VarO);
                                    break;
                                }
                            } else {
                                hq4 hq4VarO2 = o(wx1Var, i20);
                                sq4Var.d.put(hq4VarO2.a, hq4VarO2);
                                break;
                            }
                            break;
                        case 19:
                            if (i19 != sq4Var.a) {
                                if (i19 == sq4Var.b) {
                                    kq4 kq4VarP = p(wx1Var);
                                    sq4Var.g.put(kq4VarP.a, kq4VarP);
                                    break;
                                }
                            } else {
                                kq4 kq4VarP2 = p(wx1Var);
                                sq4Var.e.put(kq4VarP2.a, kq4VarP2);
                                break;
                            }
                            break;
                        case 20:
                            if (i19 == sq4Var.a) {
                                wx1Var.t(4);
                                boolean zH2 = wx1Var.h();
                                wx1Var.t(3);
                                int i40 = wx1Var.i(16);
                                int i41 = wx1Var.i(16);
                                if (zH2) {
                                    int i42 = wx1Var.i(16);
                                    int i43 = wx1Var.i(16);
                                    int i44 = wx1Var.i(16);
                                    i11 = i42;
                                    i14 = wx1Var.i(16);
                                    i13 = i43;
                                    i12 = i44;
                                } else {
                                    i11 = i16;
                                    i12 = i11;
                                    i13 = i40;
                                    i14 = i41;
                                }
                                sq4Var.h = new iq4(i40, i41, i11, i13, i12, i14);
                                break;
                            }
                            break;
                    }
                    wx1Var.u(iF - wx1Var.f());
                }
                i15 = 8;
                i16 = 0;
            }
        }
        lq4 lq4Var4 = (lq4) sq4Var.i;
        if (lq4Var4 == null) {
            po5 po5Var = ws6.b;
            xw3Var = new xw3(-9223372036854775807L, -9223372036854775807L, e8c.X);
        } else {
            iq4 iq4Var2 = (iq4) sq4Var.h;
            if (iq4Var2 == null) {
                iq4Var2 = (iq4) this.o;
            }
            Bitmap bitmap = (Bitmap) this.Z;
            Canvas canvas = (Canvas) this.c;
            if (bitmap == null || iq4Var2.a + 1 != bitmap.getWidth() || iq4Var2.b + 1 != ((Bitmap) this.Z).getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iq4Var2.a + 1, iq4Var2.b + 1, Bitmap.Config.ARGB_8888);
                this.Z = bitmapCreateBitmap;
                canvas.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            int i45 = 0;
            while (true) {
                SparseArray sparseArray5 = lq4Var4.c;
                if (i45 < sparseArray5.size()) {
                    canvas.save();
                    nq4 nq4Var = (nq4) sparseArray5.valueAt(i45);
                    pq4 pq4Var4 = (pq4) sq4Var.c.get(sparseArray5.keyAt(i45));
                    int i46 = nq4Var.a + iq4Var2.c;
                    int i47 = nq4Var.b + iq4Var2.e;
                    int iMin = Math.min(pq4Var4.c + i46, iq4Var2.d);
                    int i48 = pq4Var4.d;
                    int i49 = i47 + i48;
                    canvas.clipRect(i46, i47, iMin, Math.min(i49, iq4Var2.f));
                    SparseArray sparseArray6 = sq4Var.d;
                    int i50 = pq4Var4.f;
                    hq4 hq4Var = (hq4) sparseArray6.get(i50);
                    if (hq4Var == null && (hq4Var = (hq4) sq4Var.f.get(i50)) == null) {
                        hq4Var = (hq4) this.X;
                    }
                    int i51 = 0;
                    while (true) {
                        SparseArray sparseArray7 = pq4Var4.j;
                        if (i51 < sparseArray7.size()) {
                            int iKeyAt = sparseArray7.keyAt(i51);
                            rq4 rq4Var = (rq4) sparseArray7.valueAt(i51);
                            lq4 lq4Var5 = lq4Var4;
                            kq4 kq4Var = (kq4) sq4Var.e.get(iKeyAt);
                            if (kq4Var == null) {
                                kq4Var = (kq4) sq4Var.g.get(iKeyAt);
                            }
                            if (kq4Var != null) {
                                Paint paint = kq4Var.b ? null : (Paint) this.a;
                                sq4Var2 = sq4Var;
                                int i52 = rq4Var.a + i46;
                                int i53 = rq4Var.b + i47;
                                i5 = i45;
                                int i54 = pq4Var4.e;
                                int i55 = i51;
                                int[] iArr = i54 == 3 ? hq4Var.d : i54 == 2 ? hq4Var.c : hq4Var.b;
                                i6 = i55;
                                arrayList = arrayList2;
                                iq4Var = iq4Var2;
                                i8 = i48;
                                i7 = i49;
                                i10 = i46;
                                i9 = i47;
                                pq4Var = pq4Var4;
                                Paint paint2 = paint;
                                n(kq4Var.c, iArr, i54, i52, i53, paint2, canvas);
                                n(kq4Var.d, iArr, i54, i52, i53 + 1, paint2, canvas);
                            } else {
                                iq4Var = iq4Var2;
                                arrayList = arrayList2;
                                i5 = i45;
                                sq4Var2 = sq4Var;
                                i6 = i51;
                                i7 = i49;
                                i8 = i48;
                                i9 = i47;
                                i10 = i46;
                                pq4Var = pq4Var4;
                            }
                            i51 = i6 + 1;
                            lq4Var4 = lq4Var5;
                            pq4Var4 = pq4Var;
                            i46 = i10;
                            sq4Var = sq4Var2;
                            i45 = i5;
                            arrayList2 = arrayList;
                            iq4Var2 = iq4Var;
                            i48 = i8;
                            i49 = i7;
                            i47 = i9;
                        } else {
                            lq4 lq4Var6 = lq4Var4;
                            iq4 iq4Var3 = iq4Var2;
                            ArrayList arrayList3 = arrayList2;
                            int i56 = i45;
                            sq4 sq4Var3 = sq4Var;
                            int i57 = i49;
                            int i58 = i48;
                            int i59 = i47;
                            int i60 = i46;
                            pq4 pq4Var5 = pq4Var4;
                            boolean z = pq4Var5.b;
                            int i61 = pq4Var5.c;
                            if (z) {
                                int i62 = pq4Var5.e;
                                c = 3;
                                if (i62 == 3) {
                                    i4 = hq4Var.d[pq4Var5.g];
                                    c2 = 2;
                                } else {
                                    c2 = 2;
                                    i4 = i62 == 2 ? hq4Var.c[pq4Var5.h] : hq4Var.b[pq4Var5.i];
                                }
                                Paint paint3 = (Paint) this.b;
                                paint3.setColor(i4);
                                i3 = i59;
                                canvas.drawRect(i60, i3, i60 + i61, i57, paint3);
                            } else {
                                i3 = i59;
                                c = 3;
                                c2 = 2;
                            }
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) this.Z, i60, i3, i61, i58);
                            float f = iq4Var3.a;
                            float f2 = iq4Var3.b;
                            arrayList3.add(new uw3(null, null, null, bitmapCreateBitmap2, i3 / f2, 0, 0, i60 / f, 0, Integer.MIN_VALUE, -3.4028235E38f, i61 / f, i58 / f2, false, -16777216, Integer.MIN_VALUE, 0.0f));
                            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas.restore();
                            sq4Var = sq4Var3;
                            lq4Var4 = lq4Var6;
                            arrayList2 = arrayList3;
                            iq4Var2 = iq4Var3;
                            i45 = i56 + 1;
                        }
                    }
                } else {
                    xw3Var = new xw3(-9223372036854775807L, -9223372036854775807L, arrayList2);
                }
            }
        }
        nf3Var.accept(xw3Var);
    }

    @Override // defpackage.u1e
    public int R() {
        return 2;
    }

    @Override // defpackage.s52
    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mc9 mc9Var = (mc9) ((ConcurrentHashMap) this.Y).remove(Long.valueOf(((Number) it.next()).longValue()));
            if (mc9Var != null) {
                i22 i22Var = (i22) mc9Var.getValue();
                mc9Var.setValue(null);
                if (i22Var != null) {
                    o62 o62Var = i22Var.b;
                    if (o62Var.a == 0 && !o62Var.f(((aqc) ((t97) this.o).getValue()).a())) {
                        return;
                    }
                    mc9 mc9Var2 = (mc9) ((ConcurrentHashMap) this.Z).remove(Long.valueOf(o62Var.a));
                    if (mc9Var2 != null) {
                        mc9Var2.setValue(null);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // defpackage.s52
    public void c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final i22 i22Var = (i22) it.next();
            final int i = 1;
            ((mc9) ((ConcurrentHashMap) this.Y).computeIfAbsent(Long.valueOf(i22Var.a), new di(2, new u16() { // from class: cv2
                @Override // defpackage.u16
                public final Object invoke(Object obj) {
                    switch (i) {
                    }
                    return hrd.a(i22Var);
                }
            }))).setValue(i22Var);
            o62 o62Var = i22Var.b;
            if (o62Var.a == 0 && !o62Var.f(((aqc) ((t97) this.o).getValue()).a())) {
                return;
            }
            final int i2 = 0;
            ((mc9) ((ConcurrentHashMap) this.Z).computeIfAbsent(Long.valueOf(o62Var.a), new di(3, new u16() { // from class: cv2
                @Override // defpackage.u16
                public final Object invoke(Object obj) {
                    switch (i2) {
                    }
                    return hrd.a(i22Var);
                }
            }))).setValue(i22Var);
        }
    }

    public poe j() {
        ac4 ac4Var = (ac4) this.a;
        bu7 bu7Var = ac4Var.c;
        if (bu7Var == null) {
            return poe.c;
        }
        int iIntValue = ((Integer) k(bu7Var).first).intValue();
        pb4 pb4VarA = ((mb4) ac4Var.e.get()).a(iIntValue, bu7Var.c[iIntValue]);
        if (pb4VarA == null) {
            return poe.c;
        }
        for (poe poeVar : (List) this.o) {
            ooe ooeVar = poeVar.a;
            if (ooeVar.Z == iIntValue && ooeVar.w0 == pb4VarA.a) {
                if (ooeVar.x0 == pb4VarA.b[0]) {
                    return poeVar;
                }
            }
        }
        return poe.c;
    }

    public Pair k(bu7 bu7Var) {
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < bu7Var.a; i3++) {
            if (bu7Var.c[i3].a != 0) {
                tgd tgdVar = (tgd) this.b;
                tgdVar.Z1();
                m45 m45Var = tgdVar.c;
                m45Var.s2();
                int i4 = m45Var.w0[i3].a;
                if (i4 == 1) {
                    i2 = i3;
                } else if (i4 == 2) {
                    i = i3;
                }
            }
        }
        return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public boolean l() {
        int i;
        int i2;
        bu7 bu7Var;
        int iIntValue;
        List listEmptyList;
        if (((u2f) this.c) == null) {
            return false;
        }
        ac4 ac4Var = (ac4) this.a;
        bu7 bu7Var2 = ac4Var.c;
        ArrayList arrayList = null;
        if (bu7Var2 != null) {
            Pair pairK = k(bu7Var2);
            int iIntValue2 = ((Integer) pairK.first).intValue();
            int iIntValue3 = ((Integer) pairK.second).intValue();
            if (iIntValue2 >= 0) {
                voe[] voeVarArr = bu7Var2.c;
                ArrayList arrayListM = m(iIntValue2, voeVarArr[iIntValue2]);
                ArrayList<ooe> arrayListM2 = iIntValue3 > 0 ? m(iIntValue3, voeVarArr[iIntValue3]) : null;
                ArrayList arrayList2 = new ArrayList(arrayListM.size());
                for (int i3 = 0; i3 < arrayListM.size(); i3++) {
                    ooe ooeVar = (ooe) arrayListM.get(i3);
                    int i4 = ooeVar.x0;
                    if (arrayListM2 == null) {
                        listEmptyList = Collections.emptyList();
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (ooe ooeVar2 : arrayListM2) {
                            if (ooeVar2.x0 == i4) {
                                arrayList3.add(ooeVar2);
                            }
                        }
                        listEmptyList = arrayList3;
                    }
                    arrayList2.add(new poe(ooeVar, listEmptyList));
                    if ((((u2f) this.c) instanceof uj6) && ooeVar.X == 0) {
                        oa7 oa7Var = (oa7) this.Y;
                        if (oa7Var.get() != null) {
                            ((bd) oa7Var.get()).f("HLS_WITHOUT_HEIGHT");
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList = arrayList2;
                }
            }
        }
        if (arrayList == null) {
            this.o = Collections.emptyList();
            return false;
        }
        this.o = arrayList;
        int i5 = ((i03) this.X).g.getInt("app.video.play.quality", -1);
        if (i5 > 0) {
            q(i5);
        }
        u2f u2fVar = (u2f) this.c;
        if (u2fVar == null) {
            return true;
        }
        jj0 jj0Var = (jj0) u2fVar;
        if (jj0Var.b <= 0 || (i = jj0Var.h) == -1 || (i2 = jj0Var.i) == -1 || (bu7Var = ac4Var.c) == null || (iIntValue = ((Integer) k(bu7Var).second).intValue()) < 0) {
            return true;
        }
        pb4 pb4Var = new pb4(i2, 0, new int[]{i});
        voe voeVar = bu7Var.c[iIntValue];
        ob4 ob4VarB = ac4Var.b();
        ob4VarB.e(iIntValue, voeVar, pb4Var);
        ac4Var.h(ob4VarB);
        return true;
    }

    public ArrayList m(int i, voe voeVar) {
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < voeVar.a; i3++) {
            toe toeVarA = voeVar.a(i3);
            int i4 = 0;
            while (i4 < toeVarA.a) {
                vu5 vu5Var = toeVarA.c[i4];
                hbe hbeVar = (hbe) this.Z;
                hbeVar.getClass();
                if (b49.g(vu5Var.A0) == 1) {
                    List list = hbeVar.c;
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof l28) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    if (b49.g(vu5Var.A0) == 2) {
                        List list2 = hbeVar.d;
                        arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (obj2 instanceof j38) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    i2 = i4;
                    arrayList2.add(new ooe(vu5Var.a, vu5Var.b, vu5Var.c, vu5Var.F0, vu5Var.G0, vu5Var.w0, i, i3, i4));
                    break;
                    i4 = i2 + 1;
                }
                if (arrayList.isEmpty()) {
                    i2 = i4;
                    arrayList2.add(new ooe(vu5Var.a, vu5Var.b, vu5Var.c, vu5Var.F0, vu5Var.G0, vu5Var.w0, i, i3, i4));
                    break;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if ((((w28) it.next()).A(vu5Var) & 7) == 4) {
                        i2 = i4;
                        arrayList2.add(new ooe(vu5Var.a, vu5Var.b, vu5Var.c, vu5Var.F0, vu5Var.G0, vu5Var.w0, i, i3, i4));
                        break;
                        break;
                    }
                }
                udd.p("kv2", "mapTracks: Skip format %s", vu5Var);
                i2 = i4;
                i4 = i2 + 1;
            }
        }
        Collections.sort(arrayList2, new xb4(26));
        return arrayList2;
    }

    public void q(int i) {
        ac4 ac4Var = (ac4) this.a;
        bu7 bu7Var = ac4Var.c;
        if (bu7Var == null) {
            return;
        }
        poe poeVar = null;
        for (poe poeVar2 : (List) this.o) {
            if (poeVar == null || Math.abs(poeVar2.a.X - i) < Math.abs(poeVar.a.X - i)) {
                poeVar = poeVar2;
            }
        }
        if (poeVar == null) {
            return;
        }
        udd.p("kv2", "selectTrackWithHeight %s", poeVar);
        ooe ooeVar = poeVar.a;
        int i2 = ooeVar.w0;
        int i3 = ooeVar.x0;
        pb4 pb4Var = new pb4(i2, 0, new int[]{i3});
        voe[] voeVarArr = bu7Var.c;
        int i4 = ooeVar.Z;
        voe voeVar = voeVarArr[i4];
        ob4 ob4VarB = ac4Var.b();
        ob4VarB.e(i4, voeVar, pb4Var);
        ac4Var.h(ob4VarB);
        List<ooe> list = poeVar.b;
        if (!list.isEmpty()) {
            for (ooe ooeVar2 : list) {
                int i5 = ooeVar2.x0;
                if (i5 == i3) {
                    int i6 = ooeVar.w0;
                    int i7 = ooeVar2.w0;
                    if (i7 == i6) {
                        pb4 pb4Var2 = new pb4(i7, 0, new int[]{i5});
                        int i8 = ooeVar2.Z;
                        voe voeVar2 = voeVarArr[i8];
                        ob4 ob4VarB2 = ac4Var.b();
                        ob4VarB2.e(i8, voeVar2, pb4Var2);
                        ac4Var.h(ob4VarB2);
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.u1e
    public void reset() {
        sq4 sq4Var = (sq4) this.Y;
        sq4Var.c.clear();
        sq4Var.d.clear();
        sq4Var.e.clear();
        sq4Var.f.clear();
        sq4Var.g.clear();
        sq4Var.h = null;
        sq4Var.i = null;
    }
}
