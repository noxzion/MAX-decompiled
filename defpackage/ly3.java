package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ly3 implements r88, hyc, gy2 {
    public static final Pattern M0 = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern N0 = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final lu7 A0;
    public final xya B0;
    public final af8 D0;
    public final eo4 E0;
    public p88 F0;
    public wwc I0;
    public dy3 J0;
    public int K0;
    public List L0;
    public final lk9 X;
    public final b0d Y;
    public final long Z;
    public final int a;
    public final nfc b;
    public final bqe c;
    public final mo4 o;
    public final kj7 w0;
    public final l34 x0;
    public final voe y0;
    public final jy3[] z0;
    public iy2[] G0 = new iy2[0];
    public y05[] H0 = new y05[0];
    public final IdentityHashMap C0 = new IdentityHashMap();

    public ly3(int i, dy3 dy3Var, b0d b0dVar, int i2, nfc nfcVar, bqe bqeVar, mo4 mo4Var, eo4 eo4Var, lk9 lk9Var, af8 af8Var, long j, kj7 kj7Var, l34 l34Var, lu7 lu7Var, c9 c9Var, bza bzaVar) throws NumberFormatException {
        int i3;
        List list;
        int i4;
        int i5;
        vu5[] vu5VarArr;
        vu5[] vu5VarArrG;
        ze4 ze4VarA;
        this.a = i;
        this.J0 = dy3Var;
        this.Y = b0dVar;
        this.K0 = i2;
        this.b = nfcVar;
        this.c = bqeVar;
        this.o = mo4Var;
        this.E0 = eo4Var;
        this.X = lk9Var;
        this.D0 = af8Var;
        this.Z = j;
        this.w0 = kj7Var;
        this.x0 = l34Var;
        this.A0 = lu7Var;
        this.B0 = new xya(dy3Var, c9Var, l34Var);
        int i6 = 0;
        iy2[] iy2VarArr = this.G0;
        lu7Var.getClass();
        this.I0 = new wwc(9, iy2VarArr);
        vma vmaVarB = dy3Var.b(i2);
        List list2 = vmaVarB.d;
        this.L0 = list2;
        List list3 = vmaVarB.c;
        int size = list3.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i7 = 0; i7 < size; i7++) {
            sparseIntArray.put(((x8) list3.get(i7)).a, i7);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i7));
            arrayList.add(arrayList2);
            sparseArray.put(i7, arrayList2);
        }
        int i8 = 0;
        while (i8 < size) {
            x8 x8Var = (x8) list3.get(i8);
            ze4 ze4VarA2 = a("http://dashif.org/guidelines/trickmode", x8Var.e);
            List list4 = x8Var.f;
            ze4VarA2 = ze4VarA2 == null ? a("http://dashif.org/guidelines/trickmode", list4) : ze4VarA2;
            int iMin = (ze4VarA2 == null || (iMin = sparseIntArray.get(Integer.parseInt(ze4VarA2.b), -1)) == -1) ? i8 : iMin;
            if (iMin == i8 && (ze4VarA = a("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                int i9 = mze.a;
                String[] strArrSplit = ze4VarA.b.split(",", -1);
                int length = strArrSplit.length;
                for (int i10 = i6; i10 < length; i10++) {
                    int i11 = sparseIntArray.get(Integer.parseInt(strArrSplit[i10]), -1);
                    if (i11 != -1) {
                        iMin = Math.min(iMin, i11);
                    }
                }
            }
            if (iMin != i8) {
                List list5 = (List) sparseArray.get(i8);
                List list6 = (List) sparseArray.get(iMin);
                list6.addAll(list5);
                sparseArray.put(i8, list6);
                arrayList.remove(list5);
            }
            i8++;
            i6 = 0;
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArrH = xie.H((Collection) arrayList.get(i12));
            iArr[i12] = iArrH;
            Arrays.sort(iArrH);
        }
        boolean[] zArr = new boolean[size2];
        vu5[][] vu5VarArr2 = new vu5[size2][];
        int i13 = 0;
        int i14 = 0;
        while (i13 < size2) {
            int[] iArr2 = iArr[i13];
            int length2 = iArr2.length;
            int i15 = 0;
            while (true) {
                if (i15 >= length2) {
                    break;
                }
                List list7 = ((x8) list3.get(iArr2[i15])).c;
                for (int i16 = 0; i16 < list7.size(); i16++) {
                    if (!((jac) list7.get(i16)).o.isEmpty()) {
                        zArr[i13] = true;
                        i14++;
                        break;
                    }
                }
                i15++;
            }
            int[] iArr3 = iArr[i13];
            int length3 = iArr3.length;
            int i17 = 0;
            while (i17 < length3) {
                int i18 = iArr3[i17];
                x8 x8Var2 = (x8) list3.get(i18);
                List list8 = ((x8) list3.get(i18)).d;
                int[] iArr4 = iArr3;
                int i19 = 0;
                while (i19 < list8.size()) {
                    ze4 ze4Var = (ze4) list8.get(i19);
                    int i20 = length3;
                    List list9 = list8;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(ze4Var.a)) {
                        tu5 tu5Var = new tu5();
                        tu5Var.k = "application/cea-608";
                        int i21 = x8Var2.a;
                        StringBuilder sb = new StringBuilder(18);
                        sb.append(i21);
                        sb.append(":cea608");
                        tu5Var.a = sb.toString();
                        vu5VarArrG = g(ze4Var, M0, new vu5(tu5Var));
                    } else if ("urn:scte:dash:cc:cea-708:2015".equals(ze4Var.a)) {
                        tu5 tu5Var2 = new tu5();
                        tu5Var2.k = "application/cea-708";
                        int i22 = x8Var2.a;
                        StringBuilder sb2 = new StringBuilder(18);
                        sb2.append(i22);
                        sb2.append(":cea708");
                        tu5Var2.a = sb2.toString();
                        vu5VarArrG = g(ze4Var, N0, new vu5(tu5Var2));
                    } else {
                        i19++;
                        list8 = list9;
                        length3 = i20;
                    }
                    vu5VarArr = vu5VarArrG;
                    i5 = 1;
                }
                i17++;
                iArr3 = iArr4;
            }
            i5 = 1;
            vu5VarArr = new vu5[0];
            vu5VarArr2[i13] = vu5VarArr;
            if (vu5VarArr.length != 0) {
                i14 += i5;
            }
            i13 += i5;
        }
        int size3 = list2.size() + i14 + size2;
        toe[] toeVarArr = new toe[size3];
        jy3[] jy3VarArr = new jy3[size3];
        int i23 = 0;
        int i24 = 0;
        while (i24 < size2) {
            int[] iArr5 = iArr[i24];
            ArrayList arrayList3 = new ArrayList();
            int length4 = iArr5.length;
            int i25 = size2;
            int i26 = 0;
            while (i26 < length4) {
                arrayList3.addAll(((x8) list3.get(iArr5[i26])).c);
                i26++;
                iArr = iArr;
            }
            int[][] iArr6 = iArr;
            int size4 = arrayList3.size();
            vu5[] vu5VarArr3 = new vu5[size4];
            int i27 = 0;
            while (i27 < size4) {
                int i28 = size4;
                vu5 vu5Var = ((jac) arrayList3.get(i27)).a;
                ArrayList arrayList4 = arrayList3;
                int iB = mo4Var.b(vu5Var);
                tu5 tu5VarA = vu5Var.a();
                tu5VarA.D = iB;
                vu5VarArr3[i27] = tu5VarA.a();
                i27++;
                size4 = i28;
                arrayList3 = arrayList4;
            }
            x8 x8Var3 = (x8) list3.get(iArr5[0]);
            int i29 = x8Var3.a;
            String string = i29 != -1 ? Integer.toString(i29) : m4b.h(17, i24, "unset:");
            int i30 = i23 + 1;
            if (zArr[i24]) {
                i3 = i30;
                i30 = i23 + 2;
            } else {
                i3 = -1;
            }
            if (vu5VarArr2[i24].length != 0) {
                i4 = i30;
                i30++;
                list = list3;
            } else {
                list = list3;
                i4 = -1;
            }
            toeVarArr[i23] = new toe(string, vu5VarArr3);
            jy3VarArr[i23] = new jy3(x8Var3.b, 0, iArr5, i23, i3, i4, -1);
            int i31 = i3;
            int i32 = -1;
            if (i31 != -1) {
                String strConcat = String.valueOf(string).concat(":emsg");
                tu5 tu5Var3 = new tu5();
                tu5Var3.a = strConcat;
                tu5Var3.k = "application/x-emsg";
                toeVarArr[i31] = new toe(strConcat, new vu5(tu5Var3));
                jy3VarArr[i31] = new jy3(5, 1, iArr5, i23, -1, -1, -1);
                i32 = -1;
            }
            if (i4 != i32) {
                toeVarArr[i4] = new toe(String.valueOf(string).concat(":cc"), vu5VarArr2[i24]);
                jy3VarArr[i4] = new jy3(3, 1, iArr5, i23, -1, -1, -1);
            }
            i24++;
            size2 = i25;
            iArr = iArr6;
            i23 = i30;
            list3 = list;
        }
        int i33 = 0;
        while (i33 < list2.size()) {
            b15 b15Var = (b15) list2.get(i33);
            tu5 tu5Var4 = new tu5();
            tu5Var4.a = b15Var.a();
            tu5Var4.k = "application/x-emsg";
            vu5 vu5Var2 = new vu5(tu5Var4);
            String strA = b15Var.a();
            StringBuilder sb3 = new StringBuilder(me4.e(12, strA));
            sb3.append(strA);
            sb3.append(":");
            sb3.append(i33);
            toeVarArr[i23] = new toe(sb3.toString(), vu5Var2);
            jy3VarArr[i23] = new jy3(5, 2, new int[0], -1, -1, -1, i33);
            i33++;
            i23++;
        }
        Pair pairCreate = Pair.create(new voe(toeVarArr), jy3VarArr);
        this.y0 = (voe) pairCreate.first;
        this.z0 = (jy3[]) pairCreate.second;
    }

    public static ze4 a(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            ze4 ze4Var = (ze4) list.get(i);
            if (str.equals(ze4Var.a)) {
                return ze4Var;
            }
        }
        return null;
    }

    public static vu5[] g(ze4 ze4Var, Pattern pattern, vu5 vu5Var) throws NumberFormatException {
        String str = ze4Var.b;
        if (str == null) {
            return new vu5[]{vu5Var};
        }
        int i = mze.a;
        String[] strArrSplit = str.split(";", -1);
        vu5[] vu5VarArr = new vu5[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            Matcher matcher = pattern.matcher(strArrSplit[i2]);
            if (!matcher.matches()) {
                return new vu5[]{vu5Var};
            }
            int i3 = Integer.parseInt(matcher.group(1));
            tu5 tu5VarA = vu5Var.a();
            String str2 = vu5Var.a;
            StringBuilder sb = new StringBuilder(me4.e(12, str2));
            sb.append(str2);
            sb.append(":");
            sb.append(i3);
            tu5VarA.a = sb.toString();
            tu5VarA.C = i3;
            tu5VarA.c = matcher.group(2);
            vu5VarArr[i2] = new vu5(tu5VarA);
        }
        return vu5VarArr;
    }

    @Override // defpackage.r88
    public final long D(long j, wtc wtcVar) {
        for (iy2 iy2Var : this.G0) {
            if (iy2Var.a == 2) {
                for (a64 a64Var : iy2Var.X.h) {
                    vy3 vy3Var = (vy3) a64Var.g;
                    if (vy3Var != null) {
                        long j2 = a64Var.b;
                        long jV = vy3Var.v(j, j2);
                        long j3 = a64Var.c;
                        long j4 = jV + j3;
                        long jG = a64Var.g(j4);
                        vy3 vy3Var2 = (vy3) a64Var.g;
                        long jD = vy3Var2.D(j2);
                        return wtcVar.a(j, jG, (jG >= j || (jD != -1 && j4 >= ((vy3Var2.C() + j3) + jD) - 1)) ? jG : a64Var.g(j4 + 1));
                    }
                }
                return j;
            }
        }
        return j;
    }

    @Override // defpackage.jyc
    public final boolean F(long j) {
        return this.I0.F(j);
    }

    @Override // defpackage.r88
    public final void L(p88 p88Var, long j) {
        this.F0 = p88Var;
        p88Var.d(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v20 */
    @Override // defpackage.r88
    public final long M(f55[] f55VarArr, boolean[] zArr, xjc[] xjcVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int i2;
        int[] iArr2;
        xjc[] xjcVarArr2;
        ?? r4;
        toe toeVarA;
        toe toeVarA2;
        int i3;
        boolean z2;
        vya vyaVar;
        boolean z3;
        f55[] f55VarArr2 = f55VarArr;
        xjc[] xjcVarArr3 = xjcVarArr;
        int[] iArr3 = new int[f55VarArr2.length];
        int i4 = 0;
        while (true) {
            i = -1;
            if (i4 >= f55VarArr2.length) {
                break;
            }
            f55 f55Var = f55VarArr2[i4];
            if (f55Var != null) {
                iArr3[i4] = this.y0.b(f55Var.a());
            } else {
                iArr3[i4] = -1;
            }
            i4++;
        }
        for (int i5 = 0; i5 < f55VarArr2.length; i5++) {
            if (f55VarArr2[i5] == null || !zArr[i5]) {
                xjc xjcVar = xjcVarArr3[i5];
                if (xjcVar instanceof iy2) {
                    ((iy2) xjcVar).w(this);
                } else if (xjcVar instanceof ey2) {
                    ey2 ey2Var = (ey2) xjcVar;
                    iy2 iy2Var = ey2Var.X;
                    boolean[] zArr3 = iy2Var.o;
                    int i6 = ey2Var.c;
                    swb.h(zArr3[i6]);
                    iy2Var.o[i6] = false;
                }
                xjcVarArr3[i5] = null;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= f55VarArr2.length) {
                break;
            }
            xjc xjcVar2 = xjcVarArr3[i7];
            if ((xjcVar2 instanceof lw4) || (xjcVar2 instanceof ey2)) {
                int iE = e(i7, iArr3);
                if (iE == -1) {
                    z3 = xjcVarArr3[i7] instanceof lw4;
                } else {
                    xjc xjcVar3 = xjcVarArr3[i7];
                    z3 = (xjcVar3 instanceof ey2) && ((ey2) xjcVar3).a == xjcVarArr3[iE];
                }
                if (!z3) {
                    xjc xjcVar4 = xjcVarArr3[i7];
                    if (xjcVar4 instanceof ey2) {
                        ey2 ey2Var2 = (ey2) xjcVar4;
                        iy2 iy2Var2 = ey2Var2.X;
                        boolean[] zArr4 = iy2Var2.o;
                        int i8 = ey2Var2.c;
                        swb.h(zArr4[i8]);
                        iy2Var2.o[i8] = false;
                    }
                    xjcVarArr3[i7] = null;
                }
            }
            i7++;
        }
        int i9 = 0;
        while (i9 < f55VarArr2.length) {
            f55 f55Var2 = f55VarArr2[i9];
            if (f55Var2 == null) {
                i2 = i9;
                iArr2 = iArr3;
                xjcVarArr2 = xjcVarArr3;
            } else {
                xjc xjcVar5 = xjcVarArr3[i9];
                if (xjcVar5 == null) {
                    zArr2[i9] = z;
                    jy3 jy3Var = this.z0[iArr3[i9]];
                    int i10 = jy3Var.c;
                    if (i10 == 0) {
                        int i11 = jy3Var.f;
                        boolean z4 = i11 != i ? z : false;
                        if (z4) {
                            toeVarA = this.y0.a(i11);
                            r4 = z;
                        } else {
                            r4 = 0;
                            toeVarA = null;
                        }
                        int i12 = jy3Var.g;
                        boolean z5 = i12 != i ? z : false;
                        if (z5) {
                            toeVarA2 = this.y0.a(i12);
                            i3 = r4 + toeVarA2.a;
                        } else {
                            toeVarA2 = null;
                            i3 = r4;
                        }
                        vu5[] vu5VarArr = new vu5[i3];
                        int[] iArr4 = new int[i3];
                        if (z4) {
                            vu5VarArr[0] = toeVarA.c[0];
                            iArr4[0] = 5;
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (z5) {
                            int i13 = 0;
                            ?? r3 = z2;
                            while (i13 < toeVarA2.a) {
                                vu5 vu5Var = toeVarA2.c[i13];
                                vu5VarArr[r3] = vu5Var;
                                iArr4[r3] = 3;
                                arrayList.add(vu5Var);
                                i13++;
                                r3++;
                            }
                        }
                        if (this.J0.d && z4) {
                            xya xyaVar = this.B0;
                            vyaVar = new vya(xyaVar, (l34) xyaVar.Z);
                        } else {
                            vyaVar = null;
                        }
                        nfc nfcVar = this.b;
                        kj7 kj7Var = this.w0;
                        dy3 dy3Var = this.J0;
                        int i14 = i9;
                        b0d b0dVar = this.Y;
                        int[] iArr5 = iArr3;
                        int i15 = this.K0;
                        int[] iArr6 = jy3Var.a;
                        int i16 = jy3Var.b;
                        vya vyaVar2 = vyaVar;
                        long j2 = this.Z;
                        bqe bqeVar = this.c;
                        oz3 oz3VarA = ((mz3) nfcVar.b).a();
                        if (bqeVar != null) {
                            oz3VarA.O(bqeVar);
                        }
                        i2 = i14;
                        iArr2 = iArr5;
                        iy2 iy2Var3 = new iy2(jy3Var.b, iArr4, vu5VarArr, new d64(kj7Var, dy3Var, b0dVar, i15, iArr6, f55Var2, i16, oz3VarA, j2, z4, arrayList, vyaVar2), this, this.x0, j, this.o, this.E0, this.X, this.D0);
                        synchronized (this) {
                            this.C0.put(iy2Var3, vyaVar2);
                        }
                        xjcVarArr2 = xjcVarArr;
                        xjcVarArr2[i2] = iy2Var3;
                    } else {
                        i2 = i9;
                        iArr2 = iArr3;
                        xjcVarArr2 = xjcVarArr3;
                        if (i10 == 2) {
                            xjcVarArr2[i2] = new y05((b15) this.L0.get(jy3Var.d), f55Var2.a().c[0], this.J0.d);
                        }
                    }
                } else {
                    i2 = i9;
                    iArr2 = iArr3;
                    xjcVarArr2 = xjcVarArr3;
                    if (xjcVar5 instanceof iy2) {
                        ((iy2) xjcVar5).X.i = f55Var2;
                    }
                }
            }
            i9 = i2 + 1;
            xjcVarArr3 = xjcVarArr2;
            iArr3 = iArr2;
            z = true;
            i = -1;
            f55VarArr2 = f55VarArr;
        }
        int[] iArr7 = iArr3;
        xjc[] xjcVarArr4 = xjcVarArr3;
        int i17 = 0;
        while (i17 < f55VarArr.length) {
            if (xjcVarArr4[i17] != null || f55VarArr[i17] == null) {
                iArr = iArr7;
            } else {
                iArr = iArr7;
                jy3 jy3Var2 = this.z0[iArr[i17]];
                if (jy3Var2.c == 1) {
                    int iE2 = e(i17, iArr);
                    if (iE2 == -1) {
                        xjcVarArr4[i17] = new lw4();
                    } else {
                        iy2 iy2Var4 = (iy2) xjcVarArr4[iE2];
                        int i18 = jy3Var2.b;
                        int i19 = 0;
                        while (true) {
                            vjc[] vjcVarArr = iy2Var4.C0;
                            if (i19 >= vjcVarArr.length) {
                                throw new IllegalStateException();
                            }
                            if (iy2Var4.b[i19] == i18) {
                                boolean[] zArr5 = iy2Var4.o;
                                swb.h(!zArr5[i19]);
                                zArr5[i19] = true;
                                vjcVarArr[i19].A(j, true);
                                xjcVarArr4[i17] = new ey2(iy2Var4, iy2Var4, vjcVarArr[i19], i19);
                                break;
                            }
                            i19++;
                        }
                    }
                    i17++;
                    iArr7 = iArr;
                }
            }
            i17++;
            iArr7 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (xjc xjcVar6 : xjcVarArr4) {
            if (xjcVar6 instanceof iy2) {
                arrayList2.add((iy2) xjcVar6);
            } else if (xjcVar6 instanceof y05) {
                arrayList3.add((y05) xjcVar6);
            }
        }
        iy2[] iy2VarArr = new iy2[arrayList2.size()];
        this.G0 = iy2VarArr;
        arrayList2.toArray(iy2VarArr);
        y05[] y05VarArr = new y05[arrayList3.size()];
        this.H0 = y05VarArr;
        arrayList3.toArray(y05VarArr);
        lu7 lu7Var = this.A0;
        iy2[] iy2VarArr2 = this.G0;
        lu7Var.getClass();
        this.I0 = new wwc(9, iy2VarArr2);
        return j;
    }

    @Override // defpackage.jyc
    public final boolean b() {
        return this.I0.b();
    }

    @Override // defpackage.hyc
    public final void c(jyc jycVar) {
        this.F0.c(this);
    }

    public final int e(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        jy3[] jy3VarArr = this.z0;
        int i3 = jy3VarArr[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && jy3VarArr[i5].c == 0) {
                return i4;
            }
        }
        return -1;
    }

    @Override // defpackage.jyc
    public final long f() {
        return this.I0.f();
    }

    @Override // defpackage.r88
    public final void i() {
        this.w0.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        r12 = null;
     */
    @Override // defpackage.r88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long k(long r18) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly3.k(long):long");
    }

    @Override // defpackage.r88
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // defpackage.r88
    public final voe p() {
        return this.y0;
    }

    @Override // defpackage.jyc
    public final long r() {
        return this.I0.r();
    }

    @Override // defpackage.r88
    public final void s(long j, boolean z) {
        long j2;
        for (iy2 iy2Var : this.G0) {
            if (!iy2Var.n()) {
                vjc vjcVar = iy2Var.B0;
                int i = vjcVar.q;
                vjcVar.h(j, z, true);
                vjc vjcVar2 = iy2Var.B0;
                int i2 = vjcVar2.q;
                if (i2 > i) {
                    synchronized (vjcVar2) {
                        j2 = vjcVar2.p == 0 ? Long.MIN_VALUE : vjcVar2.n[vjcVar2.r];
                    }
                    int i3 = 0;
                    while (true) {
                        vjc[] vjcVarArr = iy2Var.C0;
                        if (i3 >= vjcVarArr.length) {
                            break;
                        }
                        vjcVarArr[i3].h(j2, z, iy2Var.o[i3]);
                        i3++;
                    }
                }
                int iMin = Math.min(iy2Var.v(i2, 0), iy2Var.J0);
                if (iMin > 0) {
                    mze.I(iy2Var.z0, 0, iMin);
                    iy2Var.J0 -= iMin;
                }
            }
        }
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        this.I0.u(j);
    }
}
