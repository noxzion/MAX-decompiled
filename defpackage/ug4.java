package defpackage;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ug4 {
    public final int a;
    public boolean b;
    public int c;
    public final Object d;
    public final Serializable e;
    public Object f;
    public final Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public ug4(hhd hhdVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int[] iArr3;
        int[] iArr4;
        hhd hhdVar2;
        int i;
        tg4 tg4Var;
        int i2;
        this.d = arrayList;
        this.e = iArr;
        this.f = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.g = hhdVar;
        int iC = hhdVar.C();
        this.a = iC;
        int iB = hhdVar.B();
        this.c = iB;
        this.b = true;
        tg4 tg4Var2 = arrayList.isEmpty() ? null : (tg4) arrayList.get(0);
        if (tg4Var2 == null || tg4Var2.a != 0 || tg4Var2.b != 0) {
            arrayList.add(0, new tg4(0, 0, 0));
        }
        arrayList.add(new tg4(iC, iB, 0));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            iArr3 = (int[]) this.f;
            iArr4 = (int[]) this.e;
            hhdVar2 = (hhd) this.g;
            if (!zHasNext) {
                break;
            }
            tg4 tg4Var3 = (tg4) it.next();
            for (int i3 = 0; i3 < tg4Var3.c; i3++) {
                int i4 = tg4Var3.a + i3;
                int i5 = tg4Var3.b + i3;
                int i6 = hhdVar2.e(i4, i5) ? 1 : 2;
                iArr4[i4] = (i5 << 4) | i6;
                iArr3[i5] = (i4 << 4) | i6;
            }
        }
        if (this.b) {
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                tg4 tg4Var4 = (tg4) it2.next();
                while (true) {
                    i = tg4Var4.a;
                    if (i7 < i) {
                        if (iArr4[i7] == 0) {
                            int size = arrayList.size();
                            int i8 = 0;
                            int i9 = 0;
                            while (true) {
                                if (i8 < size) {
                                    tg4Var = (tg4) arrayList.get(i8);
                                    while (true) {
                                        i2 = tg4Var.b;
                                        if (i9 < i2) {
                                            if (iArr3[i9] == 0 && hhdVar2.g(i7, i9)) {
                                                int i10 = hhdVar2.e(i7, i9) ? 8 : 4;
                                                iArr4[i7] = (i9 << 4) | i10;
                                                iArr3[i9] = i10 | (i7 << 4);
                                            } else {
                                                i9++;
                                            }
                                        }
                                    }
                                }
                                i9 = tg4Var.c + i2;
                                i8++;
                            }
                        }
                        i7++;
                    }
                }
                i7 = tg4Var4.c + i;
            }
        }
    }

    public static vg4 b(ArrayDeque arrayDeque, int i, boolean z) {
        vg4 vg4Var;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                vg4Var = null;
                break;
            }
            vg4Var = (vg4) it.next();
            if (vg4Var.a == i && vg4Var.c == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            vg4 vg4Var2 = (vg4) it.next();
            if (z) {
                vg4Var2.b--;
            } else {
                vg4Var2.b++;
            }
        }
        return vg4Var;
    }

    public void a(yg7 yg7Var) {
        int[] iArr;
        hhd hhdVar;
        int i;
        int i2;
        List list;
        int i3;
        ug4 ug4Var = this;
        ck0 ck0Var = yg7Var instanceof ck0 ? (ck0) yg7Var : new ck0(yg7Var);
        ArrayDeque arrayDeque = new ArrayDeque();
        List list2 = (List) ug4Var.d;
        int size = list2.size() - 1;
        int i4 = ug4Var.a;
        int i5 = ug4Var.c;
        int i6 = i4;
        while (size >= 0) {
            tg4 tg4Var = (tg4) list2.get(size);
            int i7 = tg4Var.a;
            int i8 = tg4Var.c;
            int i9 = i7 + i8;
            int i10 = tg4Var.b;
            int i11 = i10 + i8;
            while (true) {
                iArr = (int[]) ug4Var.e;
                hhdVar = (hhd) ug4Var.g;
                i = 0;
                if (i6 <= i9) {
                    break;
                }
                i6--;
                int i12 = iArr[i6];
                if ((i12 & 12) != 0) {
                    list = list2;
                    int i13 = i12 >> 4;
                    vg4 vg4VarB = b(arrayDeque, i13, false);
                    if (vg4VarB != null) {
                        i3 = i5;
                        int i14 = (i4 - vg4VarB.b) - 1;
                        ck0Var.a(i6, i14);
                        if ((i12 & 4) != 0) {
                            ck0Var.f(i14, 1, hhdVar.z(i6, i13));
                        }
                    } else {
                        i3 = i5;
                        arrayDeque.add(new vg4(i6, (i4 - i6) - 1, true));
                    }
                } else {
                    list = list2;
                    i3 = i5;
                    ck0Var.e(i6, 1);
                    i4--;
                }
                list2 = list;
                i5 = i3;
            }
            List list3 = list2;
            while (i5 > i11) {
                i5--;
                int i15 = ((int[]) ug4Var.f)[i5];
                if ((i15 & 12) != 0) {
                    int i16 = i15 >> 4;
                    vg4 vg4VarB2 = b(arrayDeque, i16, true);
                    if (vg4VarB2 == null) {
                        arrayDeque.add(new vg4(i5, i4 - i6, false));
                        i2 = 0;
                    } else {
                        i2 = 0;
                        ck0Var.a((i4 - vg4VarB2.b) - 1, i6);
                        if ((i15 & 4) != 0) {
                            ck0Var.f(i6, 1, hhdVar.z(i16, i5));
                        }
                    }
                } else {
                    i2 = i;
                    ck0Var.d(i6, 1);
                    i4++;
                }
                ug4Var = this;
                i = i2;
            }
            i6 = tg4Var.a;
            int i17 = i6;
            int i18 = i10;
            while (i < i8) {
                if ((iArr[i17] & 15) == 2) {
                    ck0Var.f(i17, 1, hhdVar.z(i17, i18));
                }
                i17++;
                i18++;
                i++;
            }
            size--;
            ug4Var = this;
            i5 = i10;
            list2 = list3;
        }
        ck0Var.b();
    }

    public ug4(y5c y5cVar, y4e y4eVar, kje kjeVar, int i) {
        this.g = y5cVar;
        this.b = false;
        this.c = 0;
        this.f = null;
        this.d = y4eVar;
        this.e = kjeVar;
        this.a = i;
    }
}
