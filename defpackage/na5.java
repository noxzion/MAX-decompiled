package defpackage;

import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class na5 implements pp7 {
    public final th X;
    public final aec a;
    public final sh b;
    public final th c;
    public final th o;

    public na5(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 9);
        this.c = new th(oneMeRoomDatabase, 20);
        this.o = new th(oneMeRoomDatabase, 21);
        this.X = new th(oneMeRoomDatabase, 22);
    }

    @Override // defpackage.pp7
    public final void a() throws Throwable {
        xs7.M(bw4.a, new ka5(this, null));
    }

    public final Object b(List list, er9 er9Var) {
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qr9 qr9Var = (qr9) it.next();
            arrayList.add(qr9Var.a + "_" + qr9Var.b);
        }
        StringBuilder sbL = hr1.l("SELECT * FROM fcm_notifications_analytics WHERE chat_id||'_'||msg_id IN (");
        int size = arrayList.size();
        a06.e(sbL, size);
        sbL.append(") AND analytics_status = (");
        sbL.append("?");
        sbL.append(")");
        int i = 1;
        int i2 = size + 1;
        pec pecVarA = pec.a(i2, sbL.toString());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str == null) {
                pecVarA.W(i);
            } else {
                pecVarA.f(i, str);
            }
            i++;
        }
        pecVarA.j(i2, hr1.t(2));
        return r1g.g(this.a, new CancellationSignal(), new uh(this, 9, pecVarA), er9Var);
    }
}
