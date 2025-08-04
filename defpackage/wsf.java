package defpackage;

import android.text.TextUtils;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class wsf extends pa2 {
    public static final String A = a24.e0("WorkContinuationImpl");
    public final itf s;
    public final String t;
    public final a35 u;
    public final List v;
    public final ArrayList w;
    public final ArrayList x = new ArrayList();
    public boolean y;
    public otf z;

    public wsf(itf itfVar, String str, a35 a35Var, List list) {
        this.s = itfVar;
        this.t = str;
        this.u = a35Var;
        this.v = list;
        this.w = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            String stringId = ((WorkRequest) list.get(i)).getStringId();
            this.w.add(stringId);
            this.x.add(stringId);
        }
    }

    public static HashSet O(wsf wsfVar) {
        HashSet hashSet = new HashSet();
        wsfVar.getClass();
        return hashSet;
    }

    @Override // defpackage.pa2
    public final aga m() {
        if (this.y) {
            a24.B().k0(A, "Already enqueued work ids (" + TextUtils.join(", ", this.w) + ")");
        } else {
            otf otfVar = new otf(25);
            this.s.d.c(new bz4(this, otfVar));
            this.z = otfVar;
        }
        return this.z;
    }

    @Override // defpackage.pa2
    public final yh7 r() {
        ArrayList<String> arrayList = this.x;
        itf itfVar = this.s;
        buf bufVarY = itfVar.c.y();
        bufVarY.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT id, state, output, run_attempt_count, generation FROM workspec WHERE id IN (");
        int size = arrayList.size();
        a06.e(sb, size);
        sb.append(")");
        pec pecVarA = pec.a(size, sb.toString());
        int i = 1;
        for (String str : arrayList) {
            if (str == null) {
                pecVarA.W(i);
            } else {
                pecVarA.f(i, str);
            }
            i++;
        }
        q07 q07Var = ((aec) bufVarY.a).e;
        auf aufVar = new auf(bufVarY, pecVarA, 0);
        String[] strArrD = q07Var.d(new String[]{"WorkTag", "WorkProgress", "workspec"});
        for (String str2 : strArrD) {
            if (!q07Var.d.containsKey(str2.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2).toString());
            }
        }
        nu7 nu7Var = q07Var.j;
        dfc dfcVar = new dfc((aec) nu7Var.a, nu7Var, aufVar, strArrD);
        sr1 sr1Var = ztf.v;
        bee beeVar = itfVar.d;
        Object obj = new Object();
        vh8 vh8Var = new vh8();
        vh8Var.l(dfcVar, new ci7((duf) beeVar, obj, sr1Var, vh8Var));
        return vh8Var;
    }
}
