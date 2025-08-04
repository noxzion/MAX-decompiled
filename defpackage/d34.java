package defpackage;

import android.os.Bundle;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import one.me.deeplink.InvalidDeeplinkNamingException;

/* loaded from: classes.dex */
public final class d34 {
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public boolean g;
    public final String a = d34.class.getName();
    public final ArrayList f = new ArrayList();

    public d34(t97 t97Var, r7e r7eVar, t97 t97Var2, t97 t97Var3) {
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var;
        this.e = r7eVar;
    }

    public final v24 a() {
        return (v24) this.c.getValue();
    }

    public final boolean b(String str, Bundle bundle) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("try to open new screen from background thread".toString());
        }
        if (h0e.s0(str, ':')) {
            return c(am7.d(str, "max", null), bundle);
        }
        udd.s(this.a, "Trying to open invalid app route=".concat(str), null);
        throw new InvalidDeeplinkNamingException(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(android.net.Uri r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d34.c(android.net.Uri, android.os.Bundle):boolean");
    }

    public final boolean d() {
        vgc vgcVar;
        if (a().b() <= 1) {
            return false;
        }
        y3a y3aVar = (y3a) a();
        if (y3aVar.b) {
            LinkedList linkedList = y3aVar.c;
            if (!linkedList.isEmpty()) {
                linkedList.removeLast();
            }
            return true;
        }
        if (y3aVar.b() <= 1 || (vgcVar = (vgc) o23.f0(y3aVar.f().C().e())) == null || vgcVar.a == null) {
            return false;
        }
        return y3aVar.f().C().C();
    }

    public final void e(s16 s16Var) {
        Object kccVar;
        this.g = true;
        ArrayList arrayList = this.f;
        arrayList.clear();
        try {
            s16Var.invoke();
            this.g = false;
            v24 v24VarA = a();
            List listS0 = o23.s0(arrayList);
            y3a y3aVar = (y3a) v24VarA;
            y3aVar.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listS0.iterator();
            while (it.hasNext()) {
                try {
                    kccVar = y3aVar.d((j34) it.next(), true);
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                if (kccVar instanceof kcc) {
                    kccVar = null;
                }
                vgc vgcVar = (vgc) kccVar;
                if (vgcVar != null) {
                    arrayList2.add(vgcVar);
                }
            }
            y3aVar.f().C().P(arrayList2, y3aVar.e());
            arrayList.clear();
        } catch (Throwable th2) {
            this.g = false;
            throw th2;
        }
    }
}
