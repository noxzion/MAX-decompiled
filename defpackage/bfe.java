package defpackage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class bfe implements sm0 {
    public static final char[] m = new char[0];
    public final /* synthetic */ int a = 0;
    public boolean b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;

    public bfe(String str, za6 za6Var, te teVar, cz5 cz5Var, boolean z) {
        this.h = za6Var;
        this.i = teVar;
        this.j = cz5Var;
        this.b = z;
        this.c = str == null ? String.valueOf(hashCode()) : str;
        this.d = za6Var.V();
        this.e = za6Var.R();
        int iH = (int) gwf.h(TimeUnit.SECONDS.toMillis(1L) / (((ue) za6Var.a).a / za6Var.c()), 1L);
        this.f = iH;
        this.g = iH;
        this.l = new dz5(this);
    }

    public char[] a(int i) {
        hs0 hs0Var = (hs0) this.h;
        return hs0Var != null ? hs0Var.a(2, i) : new char[Math.max(i, 500)];
    }

    public ms b(int i, int i2) {
        boolean z = this.b;
        int i3 = this.e;
        int i4 = this.d;
        if (!z) {
            return new ms(i4, i3, 2);
        }
        if (i < i4 || i2 < i3) {
            double d = i4 / i3;
            if (i2 > i) {
                if (i2 > i3) {
                    i2 = i3;
                }
                i4 = (int) (i2 * d);
                i3 = i2;
            } else {
                if (i > i4) {
                    i = i4;
                }
                i3 = (int) (i / d);
                i4 = i;
            }
        }
        return new ms(i4, i3, 2);
    }

    public void c() {
        this.b = false;
        ((ArrayList) this.l).clear();
        this.f = 0;
        this.g = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public char[] d() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.k
            char[] r0 = (char[]) r0
            if (r0 != 0) goto L67
            java.lang.String r0 = r7.c
            if (r0 == 0) goto Lf
            char[] r0 = r0.toCharArray()
            goto L65
        Lf:
            int r0 = r7.d
            char[] r1 = defpackage.bfe.m
            r2 = 1
            if (r0 < 0) goto L31
            int r3 = r7.e
            if (r3 >= r2) goto L1c
        L1a:
            r0 = r1
            goto L65
        L1c:
            if (r0 != 0) goto L27
            java.lang.Object r0 = r7.i
            char[] r0 = (char[]) r0
            char[] r0 = java.util.Arrays.copyOf(r0, r3)
            goto L65
        L27:
            java.lang.Object r1 = r7.i
            char[] r1 = (char[]) r1
            int r3 = r3 + r0
            char[] r0 = java.util.Arrays.copyOfRange(r1, r0, r3)
            goto L65
        L31:
            int r0 = r7.t()
            if (r0 >= r2) goto L38
            goto L1a
        L38:
            char[] r0 = new char[r0]
            java.lang.Object r1 = r7.l
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r2 = 0
            if (r1 == 0) goto L5b
            int r1 = r1.size()
            r3 = r2
            r4 = r3
        L47:
            if (r3 >= r1) goto L5c
            java.lang.Object r5 = r7.l
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r5 = r5.get(r3)
            char[] r5 = (char[]) r5
            int r6 = r5.length
            java.lang.System.arraycopy(r5, r2, r0, r4, r6)
            int r4 = r4 + r6
            int r3 = r3 + 1
            goto L47
        L5b:
            r4 = r2
        L5c:
            java.lang.Object r1 = r7.j
            char[] r1 = (char[]) r1
            int r3 = r7.g
            java.lang.System.arraycopy(r1, r2, r0, r4, r3)
        L65:
            r7.k = r0
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bfe.d():char[]");
    }

    public BigDecimal e() {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = (char[]) this.k;
        if (cArr3 != null) {
            return yr9.a(cArr3, 0, cArr3.length);
        }
        int i = this.d;
        if (i >= 0 && (cArr2 = (char[]) this.i) != null) {
            return yr9.a(cArr2, i, this.e);
        }
        if (this.f == 0 && (cArr = (char[]) this.j) != null) {
            return yr9.a(cArr, 0, this.g);
        }
        char[] cArrD = d();
        String str = yr9.a;
        return yr9.a(cArrD, 0, cArrD.length);
    }

    public int f(boolean z) {
        char[] cArr;
        int i = this.d;
        return (i < 0 || (cArr = (char[]) this.i) == null) ? z ? -yr9.b((char[]) this.j, 1, this.g - 1) : yr9.b((char[]) this.j, 0, this.g) : z ? -yr9.b(cArr, i + 1, this.e - 1) : yr9.b(cArr, i, this.e);
    }

    public String g() {
        if (this.c == null) {
            char[] cArr = (char[]) this.k;
            if (cArr != null) {
                this.c = new String(cArr);
            } else {
                int i = this.d;
                if (i >= 0) {
                    int i2 = this.e;
                    if (i2 < 1) {
                        this.c = "";
                        return "";
                    }
                    this.c = new String((char[]) this.i, i, i2);
                } else {
                    int i3 = this.f;
                    int i4 = this.g;
                    if (i3 == 0) {
                        this.c = i4 != 0 ? new String((char[]) this.j, 0, i4) : "";
                    } else {
                        StringBuilder sb = new StringBuilder(i3 + i4);
                        ArrayList arrayList = (ArrayList) this.l;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                char[] cArr2 = (char[]) ((ArrayList) this.l).get(i5);
                                sb.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb.append((char[]) this.j, 0, this.g);
                        this.c = sb.toString();
                    }
                }
            }
        }
        return this.c;
    }

    public char[] h() {
        this.d = -1;
        this.g = 0;
        this.e = 0;
        this.i = null;
        this.c = null;
        this.k = null;
        if (this.b) {
            c();
        }
        char[] cArr = (char[]) this.j;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrA = a(0);
        this.j = cArrA;
        return cArrA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c A[PHI: r1
  0x002c: PHI (r1v9 int) = (r1v7 int), (r1v8 int) binds: [B:6:0x002a, B:9:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto Ld
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.l = r0
        Ld:
            java.lang.Object r0 = r3.j
            char[] r0 = (char[]) r0
            r1 = 1
            r3.b = r1
            java.lang.Object r1 = r3.l
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            int r1 = r3.f
            int r2 = r0.length
            int r1 = r1 + r2
            r3.f = r1
            r1 = 0
            r3.g = r1
            int r0 = r0.length
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r1) goto L2e
        L2c:
            r0 = r1
            goto L33
        L2e:
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r0 <= r1) goto L33
            goto L2c
        L33:
            char[] r0 = new char[r0]
            r3.j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bfe.i():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002f A[PHI: r1
  0x002f: PHI (r1v8 int) = (r1v6 int), (r1v7 int) binds: [B:6:0x002d, B:9:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public char[] j() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto Ld
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.l = r0
        Ld:
            r0 = 1
            r2.b = r0
            java.lang.Object r0 = r2.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r2.j
            char[] r1 = (char[]) r1
            r0.add(r1)
            java.lang.Object r0 = r2.j
            char[] r0 = (char[]) r0
            int r0 = r0.length
            int r1 = r2.f
            int r1 = r1 + r0
            r2.f = r1
            r1 = 0
            r2.g = r1
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r1) goto L31
        L2f:
            r0 = r1
            goto L36
        L31:
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r0 <= r1) goto L36
            goto L2f
        L36:
            char[] r0 = new char[r0]
            r2.j = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bfe.j():char[]");
    }

    public char[] k() {
        if (this.d >= 0) {
            u(1);
        } else {
            char[] cArr = (char[]) this.j;
            if (cArr == null) {
                this.j = a(0);
            } else if (this.g >= cArr.length) {
                i();
            }
        }
        return (char[]) this.j;
    }

    public cs0 l() {
        cs0 cs0Var;
        if (((cs0) this.k) == null) {
            cz5 cz5Var = (cz5) this.j;
            String str = this.c;
            te teVar = (te) this.i;
            gg ggVar = (gg) this.h;
            cz5Var.getClass();
            ConcurrentHashMap concurrentHashMap = cz5.d;
            synchronized (concurrentHashMap) {
                dve dveVar = (dve) concurrentHashMap.get(str);
                if (dveVar != null) {
                    concurrentHashMap.remove(str);
                    cs0Var = dveVar.a;
                } else {
                    cs0Var = new cs0(cz5Var.a, teVar, new ii5(cz5Var.b, 6), ggVar, cz5Var.c);
                }
            }
            this.k = cs0Var;
        }
        return (cs0) this.k;
    }

    public char[] m() {
        if (this.d >= 0) {
            return (char[]) this.i;
        }
        char[] cArr = (char[]) this.k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.c;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.k = charArray;
            return charArray;
        }
        if (this.b) {
            return d();
        }
        char[] cArr2 = (char[]) this.j;
        return cArr2 == null ? m : cArr2;
    }

    @Override // defpackage.sm0
    public void n() {
        l();
        q();
    }

    @Override // defpackage.sm0
    public void o(j54 j54Var, rm0 rm0Var, vf vfVar, int i, s16 s16Var) {
    }

    @Override // defpackage.sm0
    public e13 p(int i, int i2, int i3) {
        gz5 gz5VarC;
        ms msVarB = b(i2, i3);
        cs0 cs0VarL = l();
        if (cs0VarL != null) {
            int i4 = msVarB.b;
            int i5 = msVarB.c;
            Integer num = (Integer) cs0VarL.k.get(Integer.valueOf(i));
            if (num != null) {
                int iIntValue = num.intValue();
                cs0VarL.j = iIntValue;
                bs0 bs0Var = (bs0) cs0VarL.f.get(num);
                if (bs0Var == null || bs0Var.b || !bs0Var.a.m0()) {
                    bs0Var = null;
                }
                if (bs0Var != null) {
                    ii5 ii5Var = cs0VarL.i;
                    int i6 = cs0VarL.g;
                    int iA = ii5Var.a(cs0VarL.e + i6);
                    if (i6 >= iA ? !((i6 > iIntValue || iIntValue > ii5Var.b) && (iIntValue < 0 || iIntValue > iA)) : !(i6 > iIntValue || iIntValue > iA)) {
                        cs0VarL.e(i4, i5);
                    }
                    gz5VarC = new gz5(1, bs0Var.a.clone());
                } else {
                    cs0VarL.e(i4, i5);
                    gz5VarC = cs0VarL.c(iIntValue);
                }
            } else {
                gz5VarC = cs0VarL.c(i);
            }
        } else {
            gz5VarC = null;
        }
        if (gz5VarC != null) {
            AtomicInteger atomicInteger = yf.a;
            dz5 dz5Var = (dz5) this.l;
            ConcurrentHashMap concurrentHashMap = yf.d;
            if (!concurrentHashMap.contains(dz5Var)) {
                concurrentHashMap.put(dz5Var, Integer.valueOf((int) (dz5Var.a * 0.2f)));
            }
            int iT = hr1.t(gz5VarC.a);
            if (iT == 0) {
                yf.a.incrementAndGet();
            } else if (iT == 1) {
                yf.b.incrementAndGet();
            } else {
                if (iT != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                yf.c.incrementAndGet();
            }
        }
        if (gz5VarC != null) {
            return gz5VarC.b;
        }
        return null;
    }

    @Override // defpackage.sm0
    public void q() {
        cs0 cs0VarL = l();
        if (cs0VarL != null) {
            ConcurrentHashMap concurrentHashMap = cz5.d;
            cz5.d.put(this.c, new dve(cs0VarL, new Date()));
        }
        this.k = null;
    }

    @Override // defpackage.sm0
    public void r(int i, int i2) {
        if (i <= 0 || i2 <= 0 || this.d <= 0 || this.e <= 0) {
            return;
        }
        ms msVarB = b(i, i2);
        cs0 cs0VarL = l();
        if (cs0VarL != null) {
            int i3 = msVarB.b;
            cs0VarL.e(i3, i3);
        }
    }

    public void s(char[] cArr, int i, int i2) {
        this.c = null;
        this.k = null;
        this.i = cArr;
        this.d = i;
        this.e = i2;
        if (this.b) {
            c();
        }
    }

    public int t() {
        if (this.d >= 0) {
            return this.e;
        }
        char[] cArr = (char[]) this.k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.c;
        return str != null ? str.length() : this.f + this.g;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return g();
            default:
                return super.toString();
        }
    }

    public void u(int i) {
        int i2 = this.e;
        this.e = 0;
        char[] cArr = (char[]) this.i;
        this.i = null;
        int i3 = this.d;
        this.d = -1;
        int i4 = i + i2;
        char[] cArr2 = (char[]) this.j;
        if (cArr2 == null || i4 > cArr2.length) {
            this.j = a(i4);
        }
        if (i2 > 0) {
            System.arraycopy(cArr, i3, (char[]) this.j, 0, i2);
        }
        this.f = 0;
        this.g = i2;
    }

    public bfe(hs0 hs0Var) {
        this.h = hs0Var;
    }
}
