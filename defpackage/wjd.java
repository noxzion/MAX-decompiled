package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class wjd {
    public static final xb4 i = new xb4(18);
    public static final xb4 j = new xb4(20);
    public static final xb4 k = new xb4(19);
    public static final xb4 l = new xb4(21);
    public final /* synthetic */ int a;
    public final int b;
    public final ArrayList c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final Object[] h;

    public wjd(int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                this.b = i2;
                this.h = new vjd[5];
                this.c = new ArrayList();
                this.d = -1;
                break;
            default:
                this.b = i2;
                this.h = new ujd[5];
                this.c = new ArrayList();
                this.d = -1;
                break;
        }
    }

    public final void a(int i2, float f) {
        ujd ujdVar;
        vjd vjdVar;
        switch (this.a) {
            case 0:
                int i3 = this.d;
                ArrayList arrayList = this.c;
                if (i3 != 1) {
                    Collections.sort(arrayList, i);
                    this.d = 1;
                }
                int i4 = this.g;
                ujd[] ujdVarArr = (ujd[]) this.h;
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    this.g = i5;
                    ujdVar = ujdVarArr[i5];
                } else {
                    ujdVar = new ujd();
                }
                int i6 = this.e;
                this.e = i6 + 1;
                ujdVar.a = i6;
                ujdVar.b = i2;
                ujdVar.c = f;
                arrayList.add(ujdVar);
                this.f += i2;
                while (true) {
                    int i7 = this.f;
                    int i8 = this.b;
                    if (i7 <= i8) {
                        break;
                    } else {
                        int i9 = i7 - i8;
                        ujd ujdVar2 = (ujd) arrayList.get(0);
                        int i10 = ujdVar2.b;
                        if (i10 <= i9) {
                            this.f -= i10;
                            arrayList.remove(0);
                            int i11 = this.g;
                            if (i11 < 5) {
                                this.g = i11 + 1;
                                ujdVarArr[i11] = ujdVar2;
                            }
                        } else {
                            ujdVar2.b = i10 - i9;
                            this.f -= i9;
                        }
                    }
                }
            default:
                int i12 = this.d;
                ArrayList arrayList2 = this.c;
                if (i12 != 1) {
                    Collections.sort(arrayList2, k);
                    this.d = 1;
                }
                int i13 = this.g;
                vjd[] vjdVarArr = (vjd[]) this.h;
                if (i13 > 0) {
                    int i14 = i13 - 1;
                    this.g = i14;
                    vjdVar = vjdVarArr[i14];
                } else {
                    vjdVar = new vjd();
                }
                int i15 = this.e;
                this.e = i15 + 1;
                vjdVar.a = i15;
                vjdVar.b = i2;
                vjdVar.c = f;
                arrayList2.add(vjdVar);
                this.f += i2;
                while (true) {
                    int i16 = this.f;
                    int i17 = this.b;
                    if (i16 <= i17) {
                        break;
                    } else {
                        int i18 = i16 - i17;
                        vjd vjdVar2 = (vjd) arrayList2.get(0);
                        int i19 = vjdVar2.b;
                        if (i19 <= i18) {
                            this.f -= i19;
                            arrayList2.remove(0);
                            int i20 = this.g;
                            if (i20 < 5) {
                                this.g = i20 + 1;
                                vjdVarArr[i20] = vjdVar2;
                            }
                        } else {
                            vjdVar2.b = i19 - i18;
                            this.f -= i18;
                        }
                    }
                }
        }
    }

    public final float b() {
        switch (this.a) {
            case 0:
                int i2 = this.d;
                ArrayList arrayList = this.c;
                if (i2 != 0) {
                    Collections.sort(arrayList, j);
                    this.d = 0;
                }
                float f = 0.5f * this.f;
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    ujd ujdVar = (ujd) arrayList.get(i4);
                    i3 += ujdVar.b;
                    if (i3 >= f) {
                        return ujdVar.c;
                    }
                }
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                return ((ujd) rf0.e(arrayList, 1)).c;
            default:
                int i5 = this.d;
                ArrayList arrayList2 = this.c;
                if (i5 != 0) {
                    Collections.sort(arrayList2, l);
                    this.d = 0;
                }
                float f2 = 0.5f * this.f;
                int i6 = 0;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    vjd vjdVar = (vjd) arrayList2.get(i7);
                    i6 += vjdVar.b;
                    if (i6 >= f2) {
                        return vjdVar.c;
                    }
                }
                if (arrayList2.isEmpty()) {
                    return Float.NaN;
                }
                return ((vjd) rf0.e(arrayList2, 1)).c;
        }
    }
}
