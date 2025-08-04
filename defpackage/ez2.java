package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class ez2 implements Provider, g1e {
    public static final zo4 Y = new zo4(17);
    public static final /* synthetic */ int Z = 0;
    public Object X;
    public final Object a;
    public final Object b;
    public final Object c;
    public Object o;

    public ez2(Context context, xwb xwbVar, fje fjeVar) {
        this.a = context;
        this.b = xwbVar;
        this.c = fjeVar;
        this.X = new an(4, this);
    }

    public static void b(int i, int i2, int i3, int[] iArr) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    public static int c(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public void a(hu1 hu1Var, hu1 hu1Var2, o4e o4eVar, o4e o4eVar2, Map.Entry entry) {
        o4e o4eVar3 = (o4e) entry.getValue();
        ya0 ya0Var = new ya0(o4eVar.g.a, ((c90) entry.getKey()).a.d, o4eVar.c ? hu1Var : null, ((c90) entry.getKey()).a.f, ((c90) entry.getKey()).a.g);
        ya0 ya0Var2 = new ya0(o4eVar2.g.a, ((c90) entry.getKey()).b.d, o4eVar2.c ? hu1Var2 : null, ((c90) entry.getKey()).b.f, ((c90) entry.getKey()).b.g);
        int i = ((c90) entry.getKey()).a.c;
        o4eVar3.getClass();
        gt0.i();
        o4eVar3.b();
        e07.p("Consumer can only be linked once.", !o4eVar3.j);
        o4eVar3.j = true;
        n4e n4eVar = o4eVar3.l;
        ct0.a(ct0.N(n4eVar.c(), new m4e(o4eVar3, n4eVar, i, ya0Var, ya0Var2), pa2.A()), new mn(this, 14, o4eVar3), pa2.A());
    }

    public boolean d(float[] fArr) {
        zia[] ziaVarArr = (zia[]) this.o;
        if (ziaVarArr != null && ziaVarArr.length > 0) {
            for (zia ziaVar : ziaVarArr) {
                ziaVar.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new xic((eye) ((Provider) this.a).get(), (eye) ((Provider) this.b).get(), (j90) ((Provider) this.c).get(), (fnc) ((Provider) this.o).get(), (Provider) this.X);
    }

    @Override // defpackage.g1e
    public int h(long j) {
        long[] jArr = (long[]) this.b;
        int iB = mze.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.g1e
    public long k(int i) {
        return ((long[]) this.b)[i];
    }

    @Override // defpackage.g1e
    public List q(long j) {
        tse tseVar = (tse) this.a;
        tseVar.getClass();
        ArrayList arrayList = new ArrayList();
        tseVar.g(j, tseVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        tseVar.i(j, false, tseVar.h, treeMap);
        Map map = (Map) this.c;
        Map map2 = (Map) this.o;
        tseVar.h(j, map, map2, tseVar.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) ((Map) this.X).get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                wse wseVar = (wse) map2.get(pair.first);
                wseVar.getClass();
                arrayList2.add(new tw3(null, null, null, bitmapDecodeByteArray, wseVar.c, 0, wseVar.e, wseVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, wseVar.f, wseVar.g, false, -16777216, wseVar.j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            wse wseVar2 = (wse) map2.get(entry.getKey());
            wseVar2.getClass();
            rw3 rw3Var = (rw3) entry.getValue();
            CharSequence charSequence = rw3Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (he4 he4Var : (he4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), he4.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(he4Var), spannableStringBuilder.getSpanEnd(he4Var), (CharSequence) "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    int i3 = i2;
                    while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                        i3++;
                    }
                    int i4 = i3 - i2;
                    if (i4 > 0) {
                        spannableStringBuilder.delete(i, i4 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == '\n') {
                    int i6 = i5 + 1;
                    if (spannableStringBuilder.charAt(i6) == ' ') {
                        spannableStringBuilder.delete(i6, i5 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == '\n') {
                        spannableStringBuilder.delete(i7, i8);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            rw3Var.e = wseVar2.c;
            rw3Var.f = wseVar2.d;
            rw3Var.g = wseVar2.e;
            rw3Var.h = wseVar2.b;
            rw3Var.l = wseVar2.f;
            rw3Var.k = wseVar2.i;
            rw3Var.j = wseVar2.h;
            rw3Var.p = wseVar2.j;
            arrayList2.add(rw3Var.a());
        }
        return arrayList2;
    }

    @Override // defpackage.g1e
    public int u() {
        return ((long[]) this.b).length;
    }

    public ez2(t97 t97Var, t97 t97Var2, t97 t97Var3, Context context) {
        this.a = context;
        this.b = ez2.class.getName();
        this.c = t97Var;
        this.o = t97Var2;
        this.X = t97Var3;
    }

    public ez2(ou3 ou3Var, ku3 ku3Var, nfc nfcVar, pae paeVar, gz3 gz3Var) {
        this.a = ou3Var;
        this.b = ku3Var;
        this.c = nfcVar;
        this.o = gz3Var;
        udd.q("ez2", "init");
        xs7.E(ou3Var, ((n3a) paeVar).c().plus(ku3Var), null, new ct7(this, null), 2);
    }

    public ez2(jj7 jj7Var, Provider provider) {
        gf6 gf6Var = a06.g;
        ns7 ns7Var = n06.d;
        jk9 jk9Var = hhd.b;
        this.a = gf6Var;
        this.b = ns7Var;
        this.c = jk9Var;
        this.o = jj7Var;
        this.X = provider;
    }

    public ez2(tse tseVar, HashMap map, HashMap map2, HashMap map3) {
        this.a = tseVar;
        this.o = map2;
        this.X = map3;
        this.c = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        tseVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.b = jArr;
    }

    public ez2(int[] iArr, int i, zia[] ziaVarArr) {
        w23 w23Var;
        this.X = new float[3];
        this.o = ziaVarArr;
        int[] iArr2 = new int[32768];
        this.b = iArr2;
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int iC = c(Color.blue(i4), 8, 5) | (c(Color.red(i4), 8, 5) << 10) | (c(Color.green(i4), 8, 5) << 5);
            iArr[i3] = iC;
            iArr2[iC] = iArr2[iC] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int iRgb = Color.rgb(c((i6 >> 10) & 31, 5, 8), c((i6 >> 5) & 31, 5, 8), c(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.X;
                ThreadLocal threadLocal = j33.a;
                j33.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (d(fArr)) {
                    iArr2[i6] = 0;
                }
            }
            if (iArr2[i6] > 0) {
                i5++;
            }
        }
        int[] iArr3 = new int[i5];
        this.a = iArr3;
        int i7 = 0;
        for (int i8 = 0; i8 < 32768; i8++) {
            if (iArr2[i8] > 0) {
                iArr3[i7] = i8;
                i7++;
            }
        }
        if (i5 <= i) {
            this.c = new ArrayList();
            while (i2 < i5) {
                int i9 = iArr3[i2];
                ((ArrayList) this.c).add(new aja(Color.rgb(c((i9 >> 10) & 31, 5, 8), c((i9 >> 5) & 31, 5, 8), c(i9 & 31, 5, 8)), iArr2[i9]));
                i2++;
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, Y);
        priorityQueue.offer(new w23(this, 0, ((int[]) this.a).length - 1));
        while (priorityQueue.size() < i && (w23Var = (w23) priorityQueue.poll()) != null) {
            int i10 = w23Var.b;
            int iMin = w23Var.a;
            if ((i10 + 1) - iMin <= 1) {
                break;
            }
            if ((i10 + 1) - iMin > 1) {
                int i11 = w23Var.e - w23Var.d;
                int i12 = w23Var.g - w23Var.f;
                int i13 = w23Var.i - w23Var.h;
                int i14 = (i11 < i12 || i11 < i13) ? (i12 < i11 || i12 < i13) ? -1 : -2 : -3;
                ez2 ez2Var = w23Var.j;
                int[] iArr4 = (int[]) ez2Var.a;
                b(i14, iMin, i10, iArr4);
                Arrays.sort(iArr4, iMin, w23Var.b + 1);
                b(i14, iMin, w23Var.b, iArr4);
                int i15 = w23Var.c / 2;
                int i16 = i2;
                int i17 = iMin;
                while (true) {
                    int i18 = w23Var.b;
                    if (i17 <= i18) {
                        i16 += ((int[]) ez2Var.b)[iArr4[i17]];
                        if (i16 >= i15) {
                            iMin = Math.min(i18 - 1, i17);
                            break;
                        }
                        i17++;
                    }
                }
                w23 w23Var2 = new w23(ez2Var, iMin + 1, w23Var.b);
                w23Var.b = iMin;
                w23Var.a();
                priorityQueue.offer(w23Var2);
                priorityQueue.offer(w23Var);
                i2 = 0;
            } else {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            w23 w23Var3 = (w23) it.next();
            ez2 ez2Var2 = w23Var3.j;
            int[] iArr5 = (int[]) ez2Var2.a;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            for (int i23 = w23Var3.a; i23 <= w23Var3.b; i23++) {
                int i24 = iArr5[i23];
                int i25 = ((int[]) ez2Var2.b)[i24];
                i20 += i25;
                i19 = (((i24 >> 10) & 31) * i25) + i19;
                i21 = (((i24 >> 5) & 31) * i25) + i21;
                i22 += i25 * (i24 & 31);
            }
            float f = i20;
            aja ajaVar = new aja(Color.rgb(c(Math.round(i19 / f), 5, 8), c(Math.round(i21 / f), 5, 8), c(Math.round(i22 / f), 5, 8)), i20);
            if (!d(ajaVar.b())) {
                arrayList.add(ajaVar);
            }
        }
        this.c = arrayList;
    }

    public ez2(hu1 hu1Var, hu1 hu1Var2, r4e r4eVar) {
        this.b = hu1Var;
        this.c = hu1Var2;
        this.a = r4eVar;
    }
}
