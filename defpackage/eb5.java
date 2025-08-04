package defpackage;

import android.os.CancellationSignal;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class eb5 implements pp7 {
    public final aec a;
    public final sh b;
    public final th c;

    public eb5(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 10);
        this.c = new th(oneMeRoomDatabase, 23);
    }

    @Override // defpackage.pp7
    public final void a() throws Throwable {
        xs7.M(bw4.a, new db5(this, null));
    }

    public final Object b(List list, Continuation continuation) {
        StringBuilder sbL = hr1.l("SELECT * FROM fcm_notifications_history WHERE chat_id IN (");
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
        return r1g.g(this.a, new CancellationSignal(), new uh(this, 11, pecVarA), continuation);
    }
}
