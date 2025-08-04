package defpackage;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.apache.http.HttpHost;

/* loaded from: classes.dex */
public final class u93 {
    public final /* synthetic */ int a;
    public int b;
    public final ArrayList c;
    public ArrayList d;
    public Object e;
    public Object f;
    public Serializable g;
    public Object h;
    public Object i;

    public u93(t93 t93Var, s93 s93Var) {
        this.a = 0;
        this.c = new ArrayList();
        this.g = new IdentityHashMap();
        this.d = new ArrayList();
        this.h = new w();
        this.e = t93Var;
        if (s93Var.a) {
            og0 og0Var = new og0((char) 0, 21);
            og0Var.c = new SparseArray();
            og0Var.b = 0;
            this.f = og0Var;
        } else {
            k2e k2eVar = new k2e();
            k2eVar.a = new SparseArray();
            this.f = k2eVar;
        }
        int i = s93Var.b;
        this.b = i;
        if (i == 1) {
            this.i = new mv4(23);
            return;
        }
        if (i == 2) {
            le4 le4Var = new le4();
            le4Var.a = 0L;
            this.i = le4Var;
        } else {
            if (i != 3) {
                throw new IllegalArgumentException("unknown stable id mode");
            }
            this.i = new ea6(28);
        }
    }

    public boolean a(int i, f6c f6cVar) {
        ArrayList arrayList = this.d;
        if (i < 0 || i > arrayList.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + arrayList.size() + ". Given:" + i);
        }
        if (this.b != 1) {
            e07.j("All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS", f6cVar.b);
        } else {
            boolean z = f6cVar.b;
        }
        int i2 = i(f6cVar);
        if ((i2 == -1 ? null : (zg9) arrayList.get(i2)) != null) {
            return false;
        }
        zg9 zg9Var = new zg9(f6cVar, this, (icf) this.f, ((god) this.i).w());
        arrayList.add(i, zg9Var);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = (RecyclerView) ((WeakReference) it.next()).get();
            if (recyclerView != null) {
                f6cVar.q(recyclerView);
            }
        }
        if (zg9Var.e > 0) {
            ((t93) this.e).p(d(zg9Var), zg9Var.e);
        }
        c();
        return true;
    }

    public sm6 b() {
        ArrayList arrayList;
        String str = (String) this.e;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strL = smc.l(0, (String) this.f, 0, 7, false);
        String strL2 = smc.l(0, (String) this.g, 0, 7, false);
        String str2 = (String) this.h;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iE = e();
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = new ArrayList(q23.H(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(smc.l(0, (String) it.next(), 0, 7, false));
        }
        ArrayList<String> arrayList4 = this.d;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(q23.H(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList5.add(str3 != null ? smc.l(0, str3, 0, 3, true) : null);
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        String str4 = (String) this.i;
        return new sm6(str, strL, strL2, str2, iE, arrayList, str4 != null ? smc.l(0, str4, 0, 7, false) : null, toString());
    }

    public void c() {
        int i;
        Iterator it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = 1;
                break;
            }
            zg9 zg9Var = (zg9) it.next();
            int i2 = zg9Var.c.c;
            i = 3;
            if (i2 == 3 || (i2 == 2 && zg9Var.e == 0)) {
                break;
            }
        }
        t93 t93Var = (t93) this.e;
        if (i != t93Var.c) {
            t93Var.c = i;
            t93Var.a.g();
        }
    }

    public int d(zg9 zg9Var) {
        zg9 zg9Var2;
        Iterator it = this.d.iterator();
        int i = 0;
        while (it.hasNext() && (zg9Var2 = (zg9) it.next()) != zg9Var) {
            i += zg9Var2.e;
        }
        return i;
    }

    public int e() {
        int i;
        int i2 = this.b;
        if (i2 != -1) {
            return i2;
        }
        String str = (String) this.e;
        int iHashCode = str.hashCode();
        if (iHashCode == 3213448) {
            if (str.equals(HttpHost.DEFAULT_SCHEME_NAME)) {
                i = 80;
                return i;
            }
            return -1;
        }
        if (iHashCode == 99617003 && str.equals("https")) {
            i = 443;
            return i;
        }
        return -1;
    }

    public w f(int i) {
        w wVar = (w) this.h;
        if (wVar.b) {
            wVar = new w();
        } else {
            wVar.b = true;
        }
        Iterator it = this.d.iterator();
        int i2 = i;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zg9 zg9Var = (zg9) it.next();
            int i3 = zg9Var.e;
            if (i3 > i2) {
                wVar.c = zg9Var;
                wVar.a = i2;
                break;
            }
            i2 -= i3;
        }
        if (((zg9) wVar.c) != null) {
            return wVar;
        }
        throw new IllegalArgumentException(wn6.h(i, "Cannot find wrapper for "));
    }

    public zg9 g(b7c b7cVar) {
        zg9 zg9Var = (zg9) ((IdentityHashMap) this.g).get(b7cVar);
        if (zg9Var != null) {
            return zg9Var;
        }
        throw new IllegalStateException("Cannot find wrapper for " + b7cVar + ", seems like it is not bound by this adapter: " + this);
    }

    public void h(String str) {
        String strJ = bm3.J(smc.l(0, str, 0, 7, false));
        if (strJ == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        this.h = strJ;
    }

    public int i(f6c f6cVar) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((zg9) arrayList.get(i)).c == f6cVar) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0021  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(defpackage.sm6 r27, java.lang.String r28) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u93.j(sm6, java.lang.String):void");
    }

    public void k(int i) {
        if (1 > i || 65535 < i) {
            throw new IllegalArgumentException(wn6.h(i, "unexpected port: ").toString());
        }
        this.b = i;
    }

    public void l() {
        if (this.d == null) {
            return;
        }
        String strA = smc.a("TAM_TAM_ORIGINAL_HOST", 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, 219);
        dz6 dz6VarQ = gwf.Q(new dz6(this.d.size() - 2, 0, -1), 2);
        int i = dz6VarQ.a;
        int i2 = dz6VarQ.b;
        int i3 = dz6VarQ.c;
        if (i3 >= 0) {
            if (i > i2) {
                return;
            }
        } else if (i < i2) {
            return;
        }
        while (true) {
            if (strA.equals((String) this.d.get(i))) {
                this.d.remove(i + 1);
                this.d.remove(i);
                if (this.d.isEmpty()) {
                    this.d = null;
                    return;
                }
            }
            if (i == i2) {
                return;
            } else {
                i += i3;
            }
        }
    }

    public void m(String str) {
        if (str.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME)) {
            this.e = HttpHost.DEFAULT_SCHEME_NAME;
        } else {
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            this.e = "https";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u93.toString():java.lang.String");
    }

    public u93() {
        this.a = 1;
        this.f = "";
        this.g = "";
        this.b = -1;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add("");
    }
}
