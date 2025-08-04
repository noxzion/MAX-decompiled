package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class my3 implements s88, iyc, hy2 {
    public static final Pattern M0 = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern N0 = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final s59 A0;
    public final xya B0;
    public final jn D0;
    public final fo4 E0;
    public q88 F0;
    public y83 I0;
    public ey3 J0;
    public int K0;
    public List L0;
    public final mk9 X;
    public final j8e Y;
    public final long Z;
    public final int a;
    public final jn b;
    public final cqe c;
    public final no4 o;
    public final lj7 w0;
    public final l34 x0;
    public final woe y0;
    public final ky3[] z0;
    public jy2[] G0 = new jy2[0];
    public z05[] H0 = new z05[0];
    public final IdentityHashMap C0 = new IdentityHashMap();

    public my3(int i, ey3 ey3Var, j8e j8eVar, int i2, jn jnVar, cqe cqeVar, no4 no4Var, fo4 fo4Var, mk9 mk9Var, jn jnVar2, long j, lj7 lj7Var, l34 l34Var, s59 s59Var, u5g u5gVar, cza czaVar) throws NumberFormatException {
        int i3;
        int i4;
        int i5;
        xu5[] xu5VarArr;
        xu5[] xu5VarArrN;
        af4 af4VarA;
        Integer num;
        no4 no4Var2 = no4Var;
        this.a = i;
        this.J0 = ey3Var;
        this.Y = j8eVar;
        this.K0 = i2;
        this.b = jnVar;
        this.c = cqeVar;
        this.o = no4Var2;
        this.E0 = fo4Var;
        this.X = mk9Var;
        this.D0 = jnVar2;
        this.Z = j;
        this.w0 = lj7Var;
        this.x0 = l34Var;
        this.A0 = s59Var;
        this.B0 = new xya(ey3Var, u5gVar, l34Var);
        int i6 = 0;
        s59Var.getClass();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        this.I0 = new y83(e8cVar, e8cVar);
        wma wmaVarB = ey3Var.b(i2);
        List list = wmaVarB.d;
        this.L0 = list;
        List list2 = wmaVarB.c;
        int size = list2.size();
        HashMap map = new HashMap(ct0.d(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i7 = 0; i7 < size; i7++) {
            map.put(Long.valueOf(((y8) list2.get(i7)).a), Integer.valueOf(i7));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i7));
            arrayList.add(arrayList2);
            sparseArray.put(i7, arrayList2);
        }
        int i8 = 0;
        while (i8 < size) {
            y8 y8Var = (y8) list2.get(i8);
            af4 af4VarA2 = a("http://dashif.org/guidelines/trickmode", y8Var.e);
            List list3 = y8Var.f;
            af4VarA2 = af4VarA2 == null ? a("http://dashif.org/guidelines/trickmode", list3) : af4VarA2;
            int iIntValue = (af4VarA2 == null || (num = (Integer) map.get(Long.valueOf(Long.parseLong(af4VarA2.b)))) == null) ? i8 : num.intValue();
            if (iIntValue == i8 && (af4VarA = a("urn:mpeg:dash:adaptation-set-switching:2016", list3)) != null) {
                int i9 = oze.a;
                String[] strArrSplit = af4VarA.b.split(",", -1);
                int length = strArrSplit.length;
                for (int i10 = i6; i10 < length; i10++) {
                    Integer num2 = (Integer) map.get(Long.valueOf(Long.parseLong(strArrSplit[i10])));
                    if (num2 != null) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i8) {
                List list4 = (List) sparseArray.get(i8);
                List list5 = (List) sparseArray.get(iIntValue);
                list5.addAll(list4);
                sparseArray.put(i8, list5);
                arrayList.remove(list4);
            }
            i8++;
            i6 = 0;
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i11 = 0; i11 < size2; i11++) {
            int[] iArrH = xie.H((Collection) arrayList.get(i11));
            iArr[i11] = iArrH;
            Arrays.sort(iArrH);
        }
        boolean[] zArr = new boolean[size2];
        xu5[][] xu5VarArr2 = new xu5[size2][];
        int i12 = 0;
        int i13 = 0;
        while (i12 < size2) {
            int[] iArr2 = iArr[i12];
            int length2 = iArr2.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length2) {
                    break;
                }
                List list6 = ((y8) list2.get(iArr2[i14])).c;
                int[] iArr3 = iArr2;
                for (int i15 = 0; i15 < list6.size(); i15++) {
                    if (!((kac) list6.get(i15)).o.isEmpty()) {
                        zArr[i12] = true;
                        i13++;
                        break;
                    }
                }
                i14++;
                iArr2 = iArr3;
            }
            int[] iArr4 = iArr[i12];
            int length3 = iArr4.length;
            int i16 = 0;
            while (i16 < length3) {
                int i17 = iArr4[i16];
                y8 y8Var2 = (y8) list2.get(i17);
                List list7 = ((y8) list2.get(i17)).d;
                int[] iArr5 = iArr4;
                int i18 = length3;
                int i19 = 0;
                while (i19 < list7.size()) {
                    af4 af4Var = (af4) list7.get(i19);
                    List list8 = list7;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(af4Var.a)) {
                        uu5 uu5Var = new uu5();
                        uu5Var.m = c49.l("application/cea-608");
                        uu5Var.a = wn6.k(new StringBuilder(), y8Var2.a, ":cea608");
                        xu5VarArrN = n(af4Var, M0, new xu5(uu5Var));
                    } else if ("urn:scte:dash:cc:cea-708:2015".equals(af4Var.a)) {
                        uu5 uu5Var2 = new uu5();
                        uu5Var2.m = c49.l("application/cea-708");
                        uu5Var2.a = wn6.k(new StringBuilder(), y8Var2.a, ":cea708");
                        xu5VarArrN = n(af4Var, N0, new xu5(uu5Var2));
                    } else {
                        i19++;
                        list7 = list8;
                    }
                    xu5VarArr = xu5VarArrN;
                    i5 = 1;
                }
                i16++;
                iArr4 = iArr5;
                length3 = i18;
            }
            i5 = 1;
            xu5VarArr = new xu5[0];
            xu5VarArr2[i12] = xu5VarArr;
            if (xu5VarArr.length != 0) {
                i13 += i5;
            }
            i12 += i5;
        }
        int size3 = list.size() + i13 + size2;
        uoe[] uoeVarArr = new uoe[size3];
        ky3[] ky3VarArr = new ky3[size3];
        int i20 = 0;
        int i21 = 0;
        while (i20 < size2) {
            int[] iArr6 = iArr[i20];
            ArrayList arrayList3 = new ArrayList();
            int length4 = iArr6.length;
            int i22 = size2;
            int i23 = 0;
            while (i23 < length4) {
                arrayList3.addAll(((y8) list2.get(iArr6[i23])).c);
                i23++;
                iArr = iArr;
            }
            int[][] iArr7 = iArr;
            int size4 = arrayList3.size();
            xu5[] xu5VarArr3 = new xu5[size4];
            int i24 = 0;
            while (i24 < size4) {
                int i25 = size4;
                xu5 xu5Var = ((kac) arrayList3.get(i24)).a;
                ArrayList arrayList4 = arrayList3;
                uu5 uu5VarA = xu5Var.a();
                uu5VarA.J = no4Var2.d(xu5Var);
                xu5VarArr3[i24] = new xu5(uu5VarA);
                i24++;
                size4 = i25;
                arrayList3 = arrayList4;
            }
            y8 y8Var3 = (y8) list2.get(iArr6[0]);
            long j2 = y8Var3.a;
            String string = j2 != -1 ? Long.toString(j2) : wn6.h(i20, "unset:");
            int i26 = i21 + 1;
            if (zArr[i20]) {
                i3 = i26;
                i26 = i21 + 2;
            } else {
                i3 = -1;
            }
            if (xu5VarArr2[i20].length != 0) {
                i4 = i26;
                i26++;
            } else {
                i4 = -1;
            }
            e(jnVar, xu5VarArr3);
            List list9 = list2;
            uoeVarArr[i21] = new uoe(string, xu5VarArr3);
            po5 po5Var2 = ws6.b;
            e8c e8cVar2 = e8c.X;
            ky3VarArr[i21] = new ky3(y8Var3.b, 0, iArr6, i21, i3, i4, -1, e8cVar2);
            int i27 = i3;
            int i28 = -1;
            if (i27 != -1) {
                String strG = hr1.g(string, ":emsg");
                uu5 uu5Var3 = new uu5();
                uu5Var3.a = strG;
                uu5Var3.m = c49.l("application/x-emsg");
                uoeVarArr[i27] = new uoe(strG, new xu5(uu5Var3));
                ky3VarArr[i27] = new ky3(5, 1, iArr6, i21, -1, -1, -1, e8cVar2);
                i28 = -1;
            }
            if (i4 != i28) {
                String strG2 = hr1.g(string, ":cc");
                ky3VarArr[i4] = new ky3(3, 1, iArr6, i21, -1, -1, -1, ws6.k(xu5VarArr2[i20]));
                e(jnVar, xu5VarArr2[i20]);
                uoeVarArr[i4] = new uoe(strG2, xu5VarArr2[i20]);
            }
            i20++;
            size2 = i22;
            no4Var2 = no4Var;
            iArr = iArr7;
            i21 = i26;
            list2 = list9;
        }
        int i29 = 0;
        while (i29 < list.size()) {
            c15 c15Var = (c15) list.get(i29);
            uu5 uu5Var4 = new uu5();
            uu5Var4.a = c15Var.a();
            uu5Var4.m = c49.l("application/x-emsg");
            uoeVarArr[i21] = new uoe(c15Var.a() + ":" + i29, new xu5(uu5Var4));
            po5 po5Var3 = ws6.b;
            ky3VarArr[i21] = new ky3(5, 2, new int[0], -1, -1, -1, i29, e8c.X);
            i29++;
            i21++;
        }
        Pair pairCreate = Pair.create(new woe(uoeVarArr), ky3VarArr);
        this.y0 = (woe) pairCreate.first;
        this.z0 = (ky3[]) pairCreate.second;
    }

    public static af4 a(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            af4 af4Var = (af4) list.get(i);
            if (str.equals(af4Var.a)) {
                return af4Var;
            }
        }
        return null;
    }

    public static void e(jn jnVar, xu5[] xu5VarArr) {
        for (int i = 0; i < xu5VarArr.length; i++) {
            xu5 xu5VarA = xu5VarArr[i];
            a84 a84Var = (a84) jnVar.o;
            if (a84Var.c && a84Var.b.b(xu5VarA)) {
                uu5 uu5VarA = xu5VarA.a();
                uu5VarA.m = c49.l("application/x-media3-cues");
                uu5VarA.G = a84Var.b.e(xu5VarA);
                StringBuilder sb = new StringBuilder();
                sb.append(xu5VarA.n);
                String str = xu5VarA.j;
                sb.append(str != null ? " ".concat(str) : "");
                uu5VarA.i = sb.toString();
                uu5VarA.r = Long.MAX_VALUE;
                xu5VarA = uu5VarA.a();
            }
            xu5VarArr[i] = xu5VarA;
        }
    }

    public static xu5[] n(af4 af4Var, Pattern pattern, xu5 xu5Var) throws NumberFormatException {
        String str = af4Var.b;
        if (str == null) {
            return new xu5[]{xu5Var};
        }
        int i = oze.a;
        String[] strArrSplit = str.split(";", -1);
        xu5[] xu5VarArr = new xu5[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            Matcher matcher = pattern.matcher(strArrSplit[i2]);
            if (!matcher.matches()) {
                return new xu5[]{xu5Var};
            }
            int i3 = Integer.parseInt(matcher.group(1));
            uu5 uu5VarA = xu5Var.a();
            uu5VarA.a = xu5Var.a + ":" + i3;
            uu5VarA.F = i3;
            uu5VarA.d = matcher.group(2);
            xu5VarArr[i2] = new xu5(uu5VarA);
        }
        return xu5VarArr;
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.I0.b();
    }

    public final int d(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        ky3[] ky3VarArr = this.z0;
        int i3 = ky3VarArr[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && ky3VarArr[i5].c == 0) {
                return i4;
            }
        }
        return -1;
    }

    @Override // defpackage.kyc
    public final long f() {
        return this.I0.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // defpackage.s88
    public final long g(g55[] g55VarArr, boolean[] zArr, yjc[] yjcVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int i2;
        int[] iArr2;
        yjc[] yjcVarArr2;
        ?? r4;
        uoe uoeVarA;
        boolean z2;
        boolean z3;
        g55[] g55VarArr2 = g55VarArr;
        yjc[] yjcVarArr3 = yjcVarArr;
        int[] iArr3 = new int[g55VarArr2.length];
        int i3 = 0;
        while (true) {
            i = -1;
            if (i3 >= g55VarArr2.length) {
                break;
            }
            g55 g55Var = g55VarArr2[i3];
            if (g55Var != null) {
                iArr3[i3] = this.y0.b(g55Var.a());
            } else {
                iArr3[i3] = -1;
            }
            i3++;
        }
        for (int i4 = 0; i4 < g55VarArr2.length; i4++) {
            if (g55VarArr2[i4] == null || !zArr[i4]) {
                yjc yjcVar = yjcVarArr3[i4];
                if (yjcVar instanceof jy2) {
                    ((jy2) yjcVar).A(this);
                } else if (yjcVar instanceof fy2) {
                    ((fy2) yjcVar).b();
                }
                yjcVarArr3[i4] = null;
            }
        }
        int i5 = 0;
        while (true) {
            if (i5 >= g55VarArr2.length) {
                break;
            }
            yjc yjcVar2 = yjcVarArr3[i5];
            if ((yjcVar2 instanceof mw4) || (yjcVar2 instanceof fy2)) {
                int iD = d(i5, iArr3);
                if (iD == -1) {
                    z3 = yjcVarArr3[i5] instanceof mw4;
                } else {
                    yjc yjcVar3 = yjcVarArr3[i5];
                    z3 = (yjcVar3 instanceof fy2) && ((fy2) yjcVar3).a == yjcVarArr3[iD];
                }
                if (!z3) {
                    yjc yjcVar4 = yjcVarArr3[i5];
                    if (yjcVar4 instanceof fy2) {
                        ((fy2) yjcVar4).b();
                    }
                    yjcVarArr3[i5] = null;
                }
            }
            i5++;
        }
        int i6 = 0;
        while (i6 < g55VarArr2.length) {
            g55 g55Var2 = g55VarArr2[i6];
            if (g55Var2 == null) {
                i2 = i6;
                iArr2 = iArr3;
                yjcVarArr2 = yjcVarArr3;
            } else {
                yjc yjcVar5 = yjcVarArr3[i6];
                if (yjcVar5 == null) {
                    zArr2[i6] = z;
                    ky3 ky3Var = this.z0[iArr3[i6]];
                    int i7 = ky3Var.c;
                    if (i7 == 0) {
                        int i8 = ky3Var.f;
                        boolean z4 = i8 != i ? z : false;
                        if (z4) {
                            uoeVarA = this.y0.a(i8);
                            r4 = z;
                        } else {
                            r4 = 0;
                            uoeVarA = null;
                        }
                        int i9 = ky3Var.g;
                        ws6 ws6VarM = i9 != i ? this.z0[i9].h : ws6.m();
                        int size = ws6VarM.size() + r4;
                        xu5[] xu5VarArr = new xu5[size];
                        int[] iArr4 = new int[size];
                        if (z4) {
                            xu5VarArr[0] = uoeVarA.c();
                            iArr4[0] = 5;
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        ArrayList arrayList = new ArrayList();
                        int i10 = 0;
                        ?? r3 = z2;
                        while (i10 < ws6VarM.size()) {
                            xu5 xu5Var = (xu5) ws6VarM.get(i10);
                            xu5VarArr[r3] = xu5Var;
                            iArr4[r3] = 3;
                            arrayList.add(xu5Var);
                            i10++;
                            r3++;
                        }
                        wya wyaVarA = (this.J0.d && z4) ? this.B0.a() : null;
                        i2 = i6;
                        wya wyaVar = wyaVarA;
                        iArr2 = iArr3;
                        jy2 jy2Var = new jy2(ky3Var.b, iArr4, xu5VarArr, this.b.l(this.w0, this.J0, this.Y, this.K0, ky3Var.a, g55Var2, ky3Var.b, this.Z, z4, arrayList, wyaVarA, this.c), this, this.x0, j, this.o, this.E0, this.X, this.D0);
                        synchronized (this) {
                            this.C0.put(jy2Var, wyaVar);
                        }
                        yjcVarArr2 = yjcVarArr;
                        yjcVarArr2[i2] = jy2Var;
                    } else {
                        i2 = i6;
                        iArr2 = iArr3;
                        yjcVarArr2 = yjcVarArr3;
                        if (i7 == 2) {
                            yjcVarArr2[i2] = new z05((c15) this.L0.get(ky3Var.d), g55Var2.a().c(), this.J0.d);
                        }
                    }
                } else {
                    i2 = i6;
                    iArr2 = iArr3;
                    yjcVarArr2 = yjcVarArr3;
                    if (yjcVar5 instanceof jy2) {
                        ((jy2) yjcVar5).q().c(g55Var2);
                    }
                }
            }
            i6 = i2 + 1;
            g55VarArr2 = g55VarArr;
            yjcVarArr3 = yjcVarArr2;
            iArr3 = iArr2;
            z = true;
            i = -1;
        }
        int[] iArr5 = iArr3;
        yjc[] yjcVarArr4 = yjcVarArr3;
        int i11 = 0;
        while (i11 < g55VarArr.length) {
            if (yjcVarArr4[i11] != null || g55VarArr[i11] == null) {
                iArr = iArr5;
            } else {
                iArr = iArr5;
                ky3 ky3Var2 = this.z0[iArr[i11]];
                if (ky3Var2.c == 1) {
                    int iD2 = d(i11, iArr);
                    if (iD2 == -1) {
                        yjcVarArr4[i11] = new mw4();
                    } else {
                        yjcVarArr4[i11] = ((jy2) yjcVarArr4[iD2]).B(ky3Var2.b, j);
                    }
                    i11++;
                    iArr5 = iArr;
                }
            }
            i11++;
            iArr5 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (yjc yjcVar6 : yjcVarArr4) {
            if (yjcVar6 instanceof jy2) {
                arrayList2.add((jy2) yjcVar6);
            } else if (yjcVar6 instanceof z05) {
                arrayList3.add((z05) yjcVar6);
            }
        }
        jy2[] jy2VarArr = new jy2[arrayList2.size()];
        this.G0 = jy2VarArr;
        arrayList2.toArray(jy2VarArr);
        z05[] z05VarArr = new z05[arrayList3.size()];
        this.H0 = z05VarArr;
        arrayList3.toArray(z05VarArr);
        s59 s59Var = this.A0;
        AbstractList abstractListS = jjd.S(new no3(10), arrayList2);
        s59Var.getClass();
        this.I0 = new y83(arrayList2, abstractListS);
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    @Override // defpackage.s88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long h(long r18, defpackage.xtc r20) {
        /*
            r17 = this;
            r1 = r18
            r0 = r17
            jy2[] r0 = r0.G0
            int r3 = r0.length
            r4 = 0
            r5 = r4
        L9:
            if (r5 >= r3) goto L74
            r6 = r0[r5]
            int r7 = r6.a
            r8 = 2
            if (r7 != r8) goto L71
            e64 r0 = r6.X
            a64[] r0 = r0.i
            int r3 = r0.length
        L17:
            if (r4 >= r3) goto L6f
            r5 = r0[r4]
            java.lang.Object r6 = r5.g
            wy3 r6 = (defpackage.wy3) r6
            if (r6 == 0) goto L6c
            long r6 = r5.e()
            r8 = 0
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 != 0) goto L2c
            goto L6c
        L2c:
            java.lang.Object r0 = r5.g
            wy3 r0 = (defpackage.wy3) r0
            defpackage.oyb.l(r0)
            long r3 = r5.b
            long r3 = r0.v(r1, r3)
            long r8 = r5.c
            long r3 = r3 + r8
            long r10 = r5.g(r3)
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 >= 0) goto L61
            r12 = -1
            int r12 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            r13 = 1
            if (r12 == 0) goto L5a
            defpackage.oyb.l(r0)
            long r15 = r0.C()
            long r15 = r15 + r8
            long r15 = r15 + r6
            long r15 = r15 - r13
            int r0 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r0 >= 0) goto L61
        L5a:
            long r3 = r3 + r13
            long r3 = r5.g(r3)
            r5 = r3
            goto L62
        L61:
            r5 = r10
        L62:
            r0 = r20
            r1 = r18
            r3 = r10
            long r0 = r0.a(r1, r3, r5)
            goto L70
        L6c:
            int r4 = r4 + 1
            goto L17
        L6f:
            r0 = r1
        L70:
            return r0
        L71:
            int r5 = r5 + 1
            goto L9
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my3.h(long, xtc):long");
    }

    @Override // defpackage.s88
    public final void i() {
        this.w0.c();
    }

    @Override // defpackage.iyc
    public final void j(kyc kycVar) {
        this.F0.j(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        r13 = null;
     */
    @Override // defpackage.s88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long k(long r18) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my3.k(long):long");
    }

    @Override // defpackage.s88
    public final void l(q88 q88Var, long j) {
        this.F0 = q88Var;
        q88Var.c(this);
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        return this.I0.m(qj7Var);
    }

    @Override // defpackage.s88
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // defpackage.s88
    public final woe p() {
        return this.y0;
    }

    @Override // defpackage.kyc
    public final long r() {
        return this.I0.r();
    }

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
        long j2;
        for (jy2 jy2Var : this.G0) {
            if (!jy2Var.w()) {
                wjc wjcVar = jy2Var.B0;
                int i = wjcVar.q;
                wjcVar.g(j, z, true);
                wjc wjcVar2 = jy2Var.B0;
                int i2 = wjcVar2.q;
                if (i2 > i) {
                    synchronized (wjcVar2) {
                        j2 = wjcVar2.p == 0 ? Long.MIN_VALUE : wjcVar2.n[wjcVar2.r];
                    }
                    int i3 = 0;
                    while (true) {
                        wjc[] wjcVarArr = jy2Var.C0;
                        if (i3 >= wjcVarArr.length) {
                            break;
                        }
                        wjcVarArr[i3].g(j2, z, jy2Var.o[i3]);
                        i3++;
                    }
                }
                int iMin = Math.min(jy2Var.z(i2, 0), jy2Var.J0);
                if (iMin > 0) {
                    oze.X(jy2Var.z0, 0, iMin);
                    jy2Var.J0 -= iMin;
                }
            }
        }
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        this.I0.u(j);
    }
}
