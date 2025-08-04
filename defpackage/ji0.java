package defpackage;

import com.facebook.fresco.middleware.HasExtraData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class ji0 implements z4b {
    public static final ht6 B0;
    public static final Object C0;
    public final hr6 A0;
    public final sr6 X;
    public final HashMap Y;
    public boolean Z;
    public final tr6 a;
    public final String b;
    public final c5b c;
    public final Object o;
    public u3b w0;
    public boolean x0;
    public boolean y0;
    public final ArrayList z0;

    static {
        String[] strArr = {"id", HasExtraData.KEY_URI_SOURCE};
        int i = ht6.a;
        HashSet hashSet = new HashSet(2);
        Collections.addAll(hashSet, strArr);
        B0 = new ht6(hashSet);
        C0 = new Object();
    }

    public ji0(tr6 tr6Var, String str, String str2, wz6 wz6Var, Object obj, sr6 sr6Var, boolean z, boolean z2, u3b u3bVar, hr6 hr6Var) {
        this.a = tr6Var;
        this.b = str;
        HashMap map = new HashMap();
        this.Y = map;
        map.put("id", str);
        map.put(HasExtraData.KEY_URI_SOURCE, tr6Var == null ? "null-request" : tr6Var.b);
        this.c = wz6Var;
        this.o = obj == null ? C0 : obj;
        this.X = sr6Var;
        this.Z = z;
        this.w0 = u3bVar;
        this.x0 = z2;
        this.y0 = false;
        this.z0 = new ArrayList();
        this.A0 = hr6Var;
    }

    public static void b(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ki0) it.next()).b();
        }
    }

    public static void c(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ki0) it.next()).c();
        }
    }

    public static void d(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ki0) it.next()).d();
        }
    }

    public final void a(ki0 ki0Var) {
        boolean z;
        synchronized (this) {
            this.z0.add(ki0Var);
            z = this.y0;
        }
        if (z) {
            ki0Var.a();
        }
    }

    public final void e() {
        ArrayList arrayList;
        synchronized (this) {
            if (this.y0) {
                arrayList = null;
            } else {
                this.y0 = true;
                arrayList = new ArrayList(this.z0);
            }
        }
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ki0) it.next()).a();
        }
    }

    public final synchronized boolean f() {
        return this.x0;
    }

    public final synchronized boolean g() {
        return this.Z;
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    public final Object getExtra(String str) {
        return this.Y.get(str);
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    public final Map getExtras() {
        return this.Y;
    }

    public final void h(String str, String str2) {
        HashMap map = this.Y;
        map.put(HasExtraData.KEY_ORIGIN, str);
        map.put(HasExtraData.KEY_ORIGIN_SUBCATEGORY, str2);
    }

    public final synchronized ArrayList i(u3b u3bVar) {
        if (u3bVar == this.w0) {
            return null;
        }
        this.w0 = u3bVar;
        return new ArrayList(this.z0);
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    public final void putExtra(String str, Object obj) {
        if (B0.contains(str)) {
            return;
        }
        this.Y.put(str, obj);
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    public final void putExtras(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            putExtra((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    public final Object getExtra(String str, Object obj) {
        Object obj2 = this.Y.get(str);
        return obj2 == null ? obj : obj2;
    }
}
