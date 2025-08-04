package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class gc7 {
    public final boolean a;
    public Activity b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public SparseArray g;
    public SparseArray h;
    public ArrayList i;
    public final Map j;

    public gc7(boolean z) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = z;
        this.b = null;
        this.c = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = sparseArray;
        this.h = sparseArray2;
        this.i = arrayList;
        this.j = linkedHashMap;
    }
}
