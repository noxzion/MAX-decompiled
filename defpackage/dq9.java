package defpackage;

import android.os.CancellationSignal;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class dq9 implements pp7 {
    public final aec a;
    public final sh b;
    public final yv8 c;

    public dq9(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 13);
        this.c = new yv8(oneMeRoomDatabase, 15);
    }

    @Override // defpackage.pp7
    public final void a() throws Throwable {
        xs7.M(bw4.a, new cq9(this, null));
    }

    public final Object b(List list, Continuation continuation) {
        StringBuilder sbL = hr1.l("SELECT * FROM notifications_read_marks WHERE chat_id IN (");
        int size = list.size();
        a06.e(sbL, size);
        sbL.append(")");
        pec pecVarA = pec.a(size, sbL.toString());
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (l == null) {
                pecVarA.W(i);
            } else {
                pecVarA.j(i, l.longValue());
            }
            i++;
        }
        return r1g.g(this.a, new CancellationSignal(), new uh(this, 16, pecVarA), continuation);
    }
}
