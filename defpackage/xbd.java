package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class xbd implements Runnable {
    public final /* synthetic */ List X;
    public final /* synthetic */ ccd Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ List c;
    public final /* synthetic */ View o;

    public xbd(ccd ccdVar, View view, View view2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.Y = ccdVar;
        this.b = view;
        this.o = view2;
        this.c = arrayList;
        this.X = arrayList2;
        this.Z = arrayList3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yr yrVar;
        Rect rect;
        Object obj = this.Z;
        List list = this.X;
        View view = this.o;
        List list2 = this.c;
        View view2 = this.b;
        ccd ccdVar = this.Y;
        switch (this.a) {
            case 0:
                cre creVar = ccdVar.z0;
                if (creVar != null) {
                    creVar.F(view2);
                    cre creVar2 = ccdVar.z0;
                    ArrayList arrayList = (ArrayList) list2;
                    ArrayList arrayList2 = new ArrayList();
                    if (view != null) {
                        ccd.n(arrayList2, view);
                    }
                    arrayList2.removeAll(arrayList);
                    if (!arrayList2.isEmpty()) {
                        arrayList2.add(view2);
                        swb.b(creVar2, arrayList2);
                    }
                    list.addAll(arrayList2);
                }
                List list3 = (List) obj;
                if (list3 != null) {
                    if (ccdVar.y0 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(view2);
                        swb.K(ccdVar.y0, list3, arrayList3);
                    }
                    list3.clear();
                    list3.add(view2);
                    break;
                }
                break;
            default:
                yr yrVar2 = ccdVar.Z;
                View view3 = null;
                if (yrVar2.isEmpty() || ccdVar.A0 == null || view2 == null) {
                    yrVar2.clear();
                    yrVar = null;
                } else {
                    yrVar = new yr(0);
                    swb.q(yrVar, view2);
                    Iterator it = ccdVar.x0.iterator();
                    while (it.hasNext()) {
                        bcd bcdVar = (bcd) it.next();
                        View view4 = bcdVar.a;
                        WeakHashMap weakHashMap = eaf.a;
                        yrVar.put(t9f.k(view4), bcdVar.a);
                    }
                    yrVar.l(new ArrayList(yrVar2.values()));
                    for (int i = yrVar2.c - 1; i >= 0; i--) {
                        if (!yrVar.containsKey((String) yrVar2.i(i))) {
                            yrVar2.g(i);
                        }
                    }
                }
                if (yrVar != null) {
                    list2.addAll(yrVar.values());
                    list2.add(view);
                }
                cre creVar3 = ccdVar.A0;
                if (creVar3 != null) {
                    creVar3.Y.clear();
                    ccdVar.A0.Y.addAll(list2);
                    swb.K(ccdVar.A0, list, (ArrayList) list2);
                    if (ccdVar.z0 != null) {
                        yr yrVar3 = ccdVar.Z;
                        if (yrVar3.c > 0 && yrVar != null) {
                            view3 = (View) yrVar.get(yrVar3.i(0));
                        }
                    }
                    if (view3 != null && (rect = (Rect) obj) != null) {
                        int[] iArr = new int[2];
                        view3.getLocationOnScreen(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], view3.getWidth() + i2, view3.getHeight() + iArr[1]);
                        break;
                    }
                }
                break;
        }
    }

    public xbd(ccd ccdVar, View view, boolean z, ArrayList arrayList, View view2, ArrayList arrayList2, Rect rect) {
        this.Y = ccdVar;
        this.b = view;
        this.c = arrayList;
        this.o = view2;
        this.X = arrayList2;
        this.Z = rect;
    }
}
