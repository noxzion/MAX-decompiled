package defpackage;

import android.database.Cursor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class fg4 {
    public static final String a = a24.e0("DiagnosticsWrkr");

    public static final String a(otf otfVar, duf dufVar, j8e j8eVar, ArrayList arrayList) throws IOException {
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ztf ztfVar = (ztf) it.next();
            i8e i8eVarR = j8eVar.r(vx3.o(ztfVar));
            Integer numValueOf = i8eVarR != null ? Integer.valueOf(i8eVarR.c) : null;
            otfVar.getClass();
            pec pecVarA = pec.a(1, "SELECT name FROM workname WHERE work_spec_id=?");
            String str = ztfVar.a;
            if (str == null) {
                pecVarA.W(1);
            } else {
                pecVarA.f(1, str);
            }
            aec aecVar = (aec) otfVar.a;
            aecVar.b();
            Cursor cursorO = aecVar.o(pecVarA, null);
            try {
                ArrayList arrayList2 = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    arrayList2.add(cursorO.isNull(0) ? null : cursorO.getString(0));
                }
                cursorO.close();
                pecVarA.m();
                String strC0 = o23.c0(arrayList2, ",", null, null, null, 62);
                String strC02 = o23.c0(dufVar.m(str), ",", null, null, null, 62);
                StringBuilder sbM = hr1.m("\n", str, "\t ");
                sbM.append(ztfVar.c);
                sbM.append("\t ");
                sbM.append(numValueOf);
                sbM.append("\t ");
                sbM.append(ztfVar.b.name());
                sbM.append("\t ");
                sbM.append(strC0);
                sbM.append("\t ");
                sbM.append(strC02);
                sbM.append('\t');
                sb.append(sbM.toString());
            } catch (Throwable th) {
                cursorO.close();
                pecVarA.m();
                throw th;
            }
        }
        return sb.toString();
    }
}
