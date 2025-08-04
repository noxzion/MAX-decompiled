package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class dpa {
    public final aec a;
    public final sh b;
    public final f74 c;
    public final yv8 d;
    public final yv8 e;
    public final yv8 f;

    public dpa(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 15);
        this.c = new f74(oneMeRoomDatabase, 3);
        this.d = new yv8(oneMeRoomDatabase, 18);
        this.e = new yv8(oneMeRoomDatabase, 19);
        this.f = new yv8(oneMeRoomDatabase, 20);
    }

    public static void a(dpa dpaVar, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            aec aecVar = dpaVar.a;
            aecVar.b();
            yv8 yv8Var = dpaVar.f;
            yz5 yz5VarF = yv8Var.f();
            yz5VarF.j(1, jLongValue);
            try {
                aecVar.c();
                try {
                    yz5VarF.n();
                    aecVar.r();
                } finally {
                }
            } finally {
                yv8Var.u(yz5VarF);
            }
        }
    }
}
