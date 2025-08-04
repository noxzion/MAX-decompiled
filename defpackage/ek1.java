package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class ek1 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ ek1(dq9 dq9Var, jp9 jp9Var) {
        this.a = 1;
        this.c = dq9Var;
        this.o = jp9Var;
        this.b = false;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((Boolean) obj).getClass();
                ik1.y(this.b, (ik1) this.c, (List) this.o);
                return jue.a;
            default:
                dq9 dq9Var = (dq9) this.c;
                dq9Var.getClass();
                jp9 jp9Var = (jp9) this.o;
                List<Long> listO = hr1.o(jp9Var.a);
                StringBuilder sbL = hr1.l("SELECT * FROM notifications_read_marks WHERE chat_id IN (");
                int size = listO.size();
                a06.e(sbL, size);
                sbL.append(")");
                pec pecVarA = pec.a(size, sbL.toString());
                int i = 1;
                for (Long l : listO) {
                    if (l == null) {
                        pecVarA.W(i);
                    } else {
                        pecVarA.j(i, l.longValue());
                    }
                    i++;
                }
                aec aecVar = dq9Var.a;
                aecVar.b();
                Cursor cursorO = aecVar.o(pecVarA, null);
                try {
                    int iO = gp0.o(cursorO, "chat_id");
                    int iO2 = gp0.o(cursorO, "mark");
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList.add(new jp9(cursorO.getLong(iO), cursorO.getLong(iO2)));
                    }
                    cursorO.close();
                    pecVarA.m();
                    jp9 jp9Var2 = (jp9) o23.X(arrayList);
                    if (jp9Var2 != null) {
                        long j = jp9Var2.b;
                        long j2 = jp9Var.b;
                        if (j == j2) {
                            return Boolean.FALSE;
                        }
                        if (j > j2 && !this.b) {
                            return Boolean.FALSE;
                        }
                    }
                    List listSingletonList = Collections.singletonList(jp9Var);
                    aecVar.b();
                    aecVar.c();
                    try {
                        dq9Var.b.B(listSingletonList);
                        aecVar.r();
                        aecVar.l();
                        return Boolean.TRUE;
                    } catch (Throwable th) {
                        aecVar.l();
                        throw th;
                    }
                } catch (Throwable th2) {
                    cursorO.close();
                    pecVarA.m();
                    throw th2;
                }
        }
    }

    public /* synthetic */ ek1(boolean z, ik1 ik1Var, List list) {
        this.a = 0;
        this.b = z;
        this.c = ik1Var;
        this.o = list;
    }
}
