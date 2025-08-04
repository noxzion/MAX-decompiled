package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class l83 implements f83 {
    public static final j83 h = new j83(0);
    public static final byte[] i = {0, 7, 8, 15};
    public static final byte[] j = {0, 119, -120, -1};
    public static final byte[] k = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b = new dd9(22);
    public Object c = new dd9(23);
    public Object d = hl.a;
    public Object e;
    public Object f;
    public Object g;

    public static final void g(l83 l83Var) {
        SparseArray sparseArray = (SparseArray) l83Var.e;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            sparseArray.keyAt(i2);
            myd mydVar = (myd) sparseArray.valueAt(i2);
            SparseArray sparseArray2 = (SparseArray) l83Var.f;
            mydVar.getClass();
            List arrayList = (List) sparseArray2.get(0);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray2.put(0, arrayList);
            }
            arrayList.add(mydVar);
        }
        sparseArray.clear();
        ((SparseArray) l83Var.d).clear();
    }

    public static byte[] i(int i2, int i3, wx1 wx1Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) wx1Var.i(i3);
        }
        return bArr;
    }

    public static int[] k() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = m(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = m(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] l() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = m(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & 136;
                if (i3 == 0) {
                    iArr[i2] = m(255, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = m(127, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = m(255, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = m(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int m(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0226 A[LOOP:3: B:89:0x0174->B:118:0x0226, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void p(byte[] r23, int[] r24, int r25, int r26, int r27, android.graphics.Paint r28, android.graphics.Canvas r29) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l83.p(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static gq4 q(wx1 wx1Var, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 8;
        int i9 = wx1Var.i(8);
        wx1Var.t(8);
        int i10 = 2;
        int i11 = i2 - 2;
        int i12 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] iArrK = k();
        int[] iArrL = l();
        while (i11 > 0) {
            int i13 = wx1Var.i(i8);
            int i14 = wx1Var.i(i8);
            int[] iArr2 = (i14 & 128) != 0 ? iArr : (i14 & 64) != 0 ? iArrK : iArrL;
            if ((i14 & 1) != 0) {
                i6 = wx1Var.i(i8);
                i7 = wx1Var.i(i8);
                i3 = wx1Var.i(i8);
                i5 = wx1Var.i(i8);
                i4 = i11 - 6;
            } else {
                int i15 = wx1Var.i(6) << i10;
                int i16 = wx1Var.i(4) << 4;
                i3 = wx1Var.i(4) << 4;
                i4 = i11 - 4;
                i5 = wx1Var.i(i10) << 6;
                i6 = i15;
                i7 = i16;
            }
            if (i6 == 0) {
                i7 = i12;
                i3 = i7;
                i5 = 255;
            }
            double d = i6;
            double d2 = i7 - 128;
            double d3 = i3 - 128;
            iArr2[i13] = m((byte) (255 - (i5 & 255)), mze.j((int) ((1.402d * d2) + d), 0, 255), mze.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), mze.j((int) ((d3 * 1.772d) + d), 0, 255));
            i11 = i4;
            i12 = 0;
            i9 = i9;
            iArrL = iArrL;
            i8 = 8;
            i10 = 2;
        }
        return new gq4(i9, iArr, iArrK, iArrL);
    }

    public static jq4 r(wx1 wx1Var) {
        byte[] bArr;
        int i2 = wx1Var.i(16);
        wx1Var.t(4);
        int i3 = wx1Var.i(2);
        boolean zH = wx1Var.h();
        wx1Var.t(1);
        byte[] bArr2 = mze.f;
        if (i3 != 1) {
            if (i3 == 0) {
                int i4 = wx1Var.i(16);
                int i5 = wx1Var.i(16);
                if (i4 > 0) {
                    bArr2 = new byte[i4];
                    wx1Var.l(i4, bArr2);
                }
                if (i5 > 0) {
                    bArr = new byte[i5];
                    wx1Var.l(i5, bArr);
                }
            }
            return new jq4(i2, zH, bArr2, bArr);
        }
        wx1Var.t(wx1Var.i(8) * 16);
        bArr = bArr2;
        return new jq4(i2, zH, bArr2, bArr);
    }

    @Override // defpackage.f83
    public synchronized jib d(pjb pjbVar) {
        z97 z97Var = (z97) ((HashMap) this.c).get(pjbVar);
        if (z97Var != null) {
            return z97Var;
        }
        return h;
    }

    @Override // defpackage.f83
    public synchronized jib e(pjb pjbVar) {
        n06.j(pjbVar, "Null interface requested.");
        return (jib) ((HashMap) this.b).get(pjbVar);
    }

    public mw9 h() {
        ya3 ya3Var = (ya3) this.a;
        mle mleVar = (mle) this.b;
        nl nlVar = (nl) this.g;
        rl rlVar = (rl) this.f;
        jj7 jj7Var = (jj7) this.e;
        if (nlVar != null && rlVar != null && jj7Var != null) {
            return new v94(this, nlVar, rlVar, jj7Var);
        }
        if (ya3Var == null || mleVar == null) {
            throw new IllegalArgumentException("You must either provide configurationStore and tokenProvider, either sessionStore, tokenInfoProvider and appKeyProvider");
        }
        return new v94(this, ya3Var, mleVar);
    }

    public void j(Map map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            t73 t73Var = (t73) entry.getKey();
            jib jibVar = (jib) entry.getValue();
            int i2 = t73Var.d;
            if (i2 == 1 || (i2 == 2 && z)) {
                jibVar.get();
            }
        }
        k05 k05Var = (k05) this.e;
        synchronized (k05Var) {
            arrayDeque = k05Var.b;
            if (arrayDeque != null) {
                k05Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                hr1.r(it.next());
                throw null;
            }
        }
    }

    public Object n(int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        if (sparseArray.indexOfKey(i2) >= 0) {
            return sparseArray.get(i2);
        }
        Object objA = ((syd) this.c).a(i2);
        sparseArray.put(i2, objA);
        return objA;
    }

    public myd o(int i2) {
        SparseArray sparseArray = (SparseArray) this.e;
        myd mydVarB = (myd) sparseArray.get(i2);
        if (mydVarB == null) {
            SparseArray sparseArray2 = (SparseArray) this.f;
            syd sydVar = (syd) this.c;
            sydVar.getClass();
            List list = (List) sparseArray2.get(0);
            RecyclerView recyclerView = (RecyclerView) this.a;
            mydVarB = (list == null || list.isEmpty()) ? sydVar.b(recyclerView) : (myd) list.remove(0);
            sparseArray.put(i2, mydVarB);
            sydVar.c(mydVarB, i2);
            View view = mydVarB.a;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(marginLayoutParams.width == -1 ? View.MeasureSpec.makeMeasureSpec((recyclerView.getMeasuredWidth() - marginLayoutParams.rightMargin) - recyclerView.getScrollBarSize(), 1073741824) : ViewGroup.getChildMeasureSpec(recyclerView.getMeasuredWidth(), 0, view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(recyclerView.getMeasuredHeight(), 0, view.getLayoutParams().height));
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (xy6.w(view)) {
                view.layout(recyclerView.getMeasuredWidth() - measuredWidth, 0, recyclerView.getMeasuredWidth(), measuredHeight);
            } else {
                view.layout(0, 0, measuredWidth, measuredHeight);
            }
            mydVarB.b = marginLayoutParams.getMarginStart();
            mydVarB.c = marginLayoutParams.topMargin;
        }
        return mydVarB;
    }

    public void s() {
        for (t73 t73Var : ((HashMap) this.a).keySet()) {
            for (oe4 oe4Var : t73Var.c) {
                if (oe4Var.b == 2 && !((HashMap) this.c).containsKey(oe4Var.a)) {
                    HashMap map = (HashMap) this.c;
                    pjb pjbVar = oe4Var.a;
                    Set setEmptySet = Collections.emptySet();
                    z97 z97Var = new z97();
                    z97Var.b = null;
                    z97Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    z97Var.a.addAll(setEmptySet);
                    map.put(pjbVar, z97Var);
                } else if (((HashMap) this.b).containsKey(oe4Var.a)) {
                    continue;
                } else {
                    int i2 = oe4Var.b;
                    if (i2 == 1) {
                        throw new MissingDependencyException("Unsatisfied dependency for component " + t73Var + ": " + oe4Var.a);
                    }
                    if (i2 != 2) {
                        HashMap map2 = (HashMap) this.b;
                        pjb pjbVar2 = oe4Var.a;
                        hs1 hs1Var = fga.c;
                        j83 j83Var = fga.d;
                        fga fgaVar = new fga();
                        fgaVar.a = hs1Var;
                        fgaVar.b = j83Var;
                        map2.put(pjbVar2, fgaVar);
                    }
                }
            }
        }
    }

    public ArrayList t(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t73 t73Var = (t73) it.next();
            if (t73Var.e == 0) {
                jib jibVar = (jib) ((HashMap) this.a).get(t73Var);
                for (pjb pjbVar : t73Var.b) {
                    HashMap map = (HashMap) this.b;
                    if (map.containsKey(pjbVar)) {
                        arrayList2.add(new dr1((fga) ((jib) map.get(pjbVar)), 9, jibVar));
                    } else {
                        map.put(pjbVar, jibVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public ArrayList u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            t73 t73Var = (t73) entry.getKey();
            if (t73Var.e != 0) {
                jib jibVar = (jib) entry.getValue();
                for (pjb pjbVar : t73Var.b) {
                    if (!map.containsKey(pjbVar)) {
                        map.put(pjbVar, new HashSet());
                    }
                    ((Set) map.get(pjbVar)).add(jibVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = (HashMap) this.c;
            if (map2.containsKey(key)) {
                z97 z97Var = (z97) map2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new dr1(z97Var, 10, (jib) it.next()));
                }
            } else {
                pjb pjbVar2 = (pjb) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                z97 z97Var2 = new z97();
                z97Var2.b = null;
                z97Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                z97Var2.a.addAll(set);
                map2.put(pjbVar2, z97Var2);
            }
        }
        return arrayList;
    }
}
