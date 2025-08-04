package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class kk6 extends taf {
    public final t97 X;
    public final SharedPreferences Y;
    public final ArrayList Z;
    public final ez2 b;
    public final t97 c;
    public final t97 o;
    public final grd w0;
    public final l05 x0;

    public kk6() {
        ff4 ff4Var = ff4.a;
        Context context = (Context) ff4Var.getAccessor().c(Context.class);
        r7e r7eVarD = ff4Var.getAccessor().d(zy9.class);
        r7e r7eVarD2 = ff4Var.getAccessor().d(g2b.class);
        r7e r7eVarD3 = ff4Var.getAccessor().d(pae.class);
        this.b = new ez2(ff4Var.getAccessor().d(tt0.class), ff4Var.getAccessor().d(zy9.class), ff4Var.getAccessor().d(b9e.class), (Context) ff4Var.getAccessor().c(Context.class));
        this.c = r7eVarD2;
        this.o = r7eVarD3;
        this.X = r7eVarD;
        this.Y = context.getSharedPreferences("dev_tools", 0);
        List listB = p23.B("api.oneme.ru", "api-test.oneme.ru", "api-tg.oneme.ru", "api-test2.oneme.ru");
        ArrayList arrayList = new ArrayList(listB.size());
        arrayList.addAll(listB);
        u23.M(arrayList, new String[0]);
        this.Z = arrayList;
        this.w0 = hrd.a(r());
        this.x0 = new l05(0);
    }

    public final g2b q() {
        return (g2b) this.c.getValue();
    }

    public final lg7 r() {
        lg7 lg7VarC = hwf.c();
        ArrayList arrayList = this.Z;
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            arrayList2.add(new ck6(str, Boolean.valueOf(hhd.f(str, ((j2b) q()).a.B()))));
        }
        lg7VarC.addAll(arrayList2);
        String strI = "";
        String string = this.Y.getString("Custom", "");
        if (string != null && string.length() != 0) {
            strI = wn6.i(" (", string, ")");
        }
        lg7VarC.add(new ck6(rf0.h("Custom", strI), Boolean.valueOf(hhd.f(string, ((j2b) q()).a.B()))));
        return hwf.a(lg7VarC);
    }

    public final void s(String str) {
        xs7.E(this.a, ((n3a) ((pae) this.o.getValue())).a().plus(sk9.a), null, new jk6(str, this, null), 2);
    }
}
